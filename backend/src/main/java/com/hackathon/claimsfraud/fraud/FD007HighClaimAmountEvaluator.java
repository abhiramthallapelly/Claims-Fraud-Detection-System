package com.hackathon.claimsfraud.fraud;

import com.hackathon.claimsfraud.dto.ClaimSubmissionRequest;
import com.hackathon.claimsfraud.entity.Claim;
import com.hackathon.claimsfraud.entity.FraudRuleResult;
import com.hackathon.claimsfraud.entity.Policy;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
public class FD007HighClaimAmountEvaluator implements FraudRuleEvaluator {

    @Override
    public String getRuleCode() {
        return "FD007";
    }

    @Override
    public FraudRuleResult evaluate(ClaimSubmissionRequest request, Policy policy, List<Claim> historicalClaims, FraudRuleConfig ruleConfig) {
        boolean triggered = false;
        String reason = null;

        if (policy != null && policy.getSumInsured() != null && request.getClaimAmount() != null && policy.getStartDate() != null) {
            BigDecimal sumInsured = policy.getSumInsured();
            BigDecimal thresholdAmount = sumInsured.multiply(new BigDecimal("0.90"));

            long policyAgeDays = ChronoUnit.DAYS.between(policy.getStartDate(), LocalDate.now());

            if (request.getClaimAmount().compareTo(thresholdAmount) > 0 && policyAgeDays < 90) {
                triggered = true;
                double percentage = request.getClaimAmount().divide(sumInsured, 4, RoundingMode.HALF_UP).doubleValue() * 100;
                reason = String.format("Claim amount ($%s) is %.1f%% of policy sum insured ($%s) while policy is only %d days old (Threshold: > 90%% sum insured under 90 days).",
                        request.getClaimAmount(), percentage, sumInsured, policyAgeDays);
            }
        }

        return FraudRuleResult.builder()
                .ruleCode(getRuleCode())
                .ruleName(ruleConfig.getName())
                .severity(ruleConfig.getSeverity())
                .weight(ruleConfig.getWeight())
                .triggered(triggered)
                .reason(triggered ? reason : "Claim amount ratio and policy age are within normal bounds.")
                .recommendedAction(ruleConfig.getAction())
                .build();
    }
}
