package com.hackathon.claimsfraud.fraud;

import com.hackathon.claimsfraud.dto.ClaimSubmissionRequest;
import com.hackathon.claimsfraud.entity.Claim;
import com.hackathon.claimsfraud.entity.FraudRuleResult;
import com.hackathon.claimsfraud.entity.Policy;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
public class FD005DelayedClaimFilingEvaluator implements FraudRuleEvaluator {

    @Override
    public String getRuleCode() {
        return "FD005";
    }

    @Override
    public FraudRuleResult evaluate(ClaimSubmissionRequest request, Policy policy, List<Claim> historicalClaims, FraudRuleConfig ruleConfig) {
        boolean triggered = false;
        String reason = null;

        if (request.getIncidentDate() != null) {
            long daysElapsed = ChronoUnit.DAYS.between(request.getIncidentDate(), LocalDate.now());
            if (daysElapsed > 60) {
                triggered = true;
                reason = String.format("Claim filing delayed by %d days after incident date (Threshold: > 60 days).", daysElapsed);
            }
        }

        return FraudRuleResult.builder()
                .ruleCode(getRuleCode())
                .ruleName(ruleConfig.getName())
                .severity(ruleConfig.getSeverity())
                .weight(ruleConfig.getWeight())
                .triggered(triggered)
                .reason(triggered ? reason : "Claim filed within acceptable time frame after incident.")
                .recommendedAction(ruleConfig.getAction())
                .build();
    }
}
