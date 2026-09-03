package com.hackathon.claimsfraud.fraud;

import com.hackathon.claimsfraud.dto.ClaimSubmissionRequest;
import com.hackathon.claimsfraud.entity.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class FraudDetectionEngine {

    private static final Logger log = LoggerFactory.getLogger(FraudDetectionEngine.class);

    private final FraudRuleLoader ruleLoader;
    private final Map<String, FraudRuleEvaluator> evaluatorMap;

    public FraudDetectionEngine(FraudRuleLoader ruleLoader, List<FraudRuleEvaluator> evaluators) {
        this.ruleLoader = ruleLoader;
        this.evaluatorMap = evaluators.stream()
                .collect(Collectors.toMap(FraudRuleEvaluator::getRuleCode, Function.identity()));
        log.info("Initialized FraudDetectionEngine with {} evaluators", evaluatorMap.size());
    }

    public FraudAnalysis analyzeClaim(ClaimSubmissionRequest request, Policy policy, List<Claim> historicalClaims) {
        List<FraudRuleConfig> ruleConfigs = ruleLoader.getLoadedRules();
        List<FraudRuleResult> ruleResults = new ArrayList<>();

        double rawScore = 0.0;
        List<String> triggeredReasons = new ArrayList<>();
        List<String> recommendedActions = new ArrayList<>();

        for (FraudRuleConfig config : ruleConfigs) {
            if (Boolean.FALSE.equals(config.getEnabled())) {
                continue;
            }

            FraudRuleEvaluator evaluator = evaluatorMap.get(config.getCode());
            if (evaluator != null) {
                FraudRuleResult result = evaluator.evaluate(request, policy, historicalClaims, config);
                ruleResults.add(result);

                if (Boolean.TRUE.equals(result.getTriggered())) {
                    double contribution = result.getWeight() * 100.0;
                    rawScore += contribution;
                    triggeredReasons.add(String.format("[%s - %s]: %s", result.getRuleCode(), result.getRuleName(), result.getReason()));
                    if (result.getRecommendedAction() != null && !recommendedActions.contains(result.getRecommendedAction())) {
                        recommendedActions.add(result.getRecommendedAction());
                    }
                }
            } else {
                log.warn("No evaluator bean found for configured rule code '{}'", config.getCode());
            }
        }

        // Fraud Score Formula: sum of (weight * 100) capped at 100
        int finalScore = Math.min(100, (int) Math.round(rawScore));

        // Risk Level Classification: 0-49 LOW, 50-74 MEDIUM, 75-100 HIGH
        RiskLevel riskLevel;
        if (finalScore >= 75) {
            riskLevel = RiskLevel.HIGH;
        } else if (finalScore >= 50) {
            riskLevel = RiskLevel.MEDIUM;
        } else {
            riskLevel = RiskLevel.LOW;
        }

        String overallReason = triggeredReasons.isEmpty()
                ? "All automated fraud rule checks passed cleanly."
                : String.join("; ", triggeredReasons);

        String overallAction = recommendedActions.isEmpty()
                ? "Standard claims processing"
                : String.join("; ", recommendedActions);

        log.info("Fraud analysis completed for Policy {}: Score={}, RiskLevel={}, Triggered Rules={}/{}",
                request.getPolicyNumber(), finalScore, riskLevel, triggeredReasons.size(), ruleResults.size());

        FraudAnalysis analysis = FraudAnalysis.builder()
                .fraudScore(finalScore)
                .riskLevel(riskLevel)
                .analysisStatus("COMPLETED")
                .overallReason(overallReason)
                .recommendedAction(overallAction)
                .analyzedAt(LocalDateTime.now())
                .build();

        for (FraudRuleResult rr : ruleResults) {
            analysis.addRuleResult(rr);
        }

        return analysis;
    }

    public List<FraudRuleConfig> getRuleConfigurations() {
        return ruleLoader.getLoadedRules();
    }
}
