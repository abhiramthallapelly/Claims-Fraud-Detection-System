package com.hackathon.claimsfraud.fraud;

import com.hackathon.claimsfraud.dto.ClaimSubmissionRequest;
import com.hackathon.claimsfraud.entity.Claim;
import com.hackathon.claimsfraud.entity.ClaimType;
import com.hackathon.claimsfraud.entity.FraudRuleResult;
import com.hackathon.claimsfraud.entity.Policy;
import org.springframework.stereotype.Component;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
public class FD002StolenVehicleRecentlyInsuredEvaluator implements FraudRuleEvaluator {

    @Override
    public String getRuleCode() {
        return "FD002";
    }

    @Override
    public FraudRuleResult evaluate(ClaimSubmissionRequest request, Policy policy, List<Claim> historicalClaims, FraudRuleConfig ruleConfig) {
        boolean triggered = false;
        String reason = null;

        if (request.getClaimType() == ClaimType.VEHICLE_THEFT && policy != null && policy.getStartDate() != null && request.getIncidentDate() != null) {
            long daysFromStart = ChronoUnit.DAYS.between(policy.getStartDate(), request.getIncidentDate());
            if (daysFromStart >= 0 && daysFromStart <= 30) {
                triggered = true;
                reason = String.format("Vehicle theft claim filed within %d days of policy activation (Policy start date: %s).",
                        daysFromStart, policy.getStartDate());
            }
        }

        return FraudRuleResult.builder()
                .ruleCode(getRuleCode())
                .ruleName(ruleConfig.getName())
                .severity(ruleConfig.getSeverity())
                .weight(ruleConfig.getWeight())
                .triggered(triggered)
                .reason(triggered ? reason : "Vehicle theft claim is not within 30 days of policy creation.")
                .recommendedAction(ruleConfig.getAction())
                .build();
    }
}
