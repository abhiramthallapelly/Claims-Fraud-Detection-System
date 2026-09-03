package com.hackathon.claimsfraud.fraud;

import com.hackathon.claimsfraud.dto.ClaimSubmissionRequest;
import com.hackathon.claimsfraud.entity.Claim;
import com.hackathon.claimsfraud.entity.FraudRuleResult;
import com.hackathon.claimsfraud.entity.Policy;
import org.springframework.stereotype.Component;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
public class FD001DuplicateClaimsEvaluator implements FraudRuleEvaluator {

    @Override
    public String getRuleCode() {
        return "FD001";
    }

    @Override
    public FraudRuleResult evaluate(ClaimSubmissionRequest request, Policy policy, List<Claim> historicalClaims, FraudRuleConfig ruleConfig) {
        boolean triggered = false;
        String reason = null;

        if (historicalClaims != null && request.getIncidentDate() != null) {
            for (Claim existing : historicalClaims) {
                if (existing.getClaimType() == request.getClaimType() && existing.getIncidentDate() != null) {
                    long daysDiff = Math.abs(ChronoUnit.DAYS.between(existing.getIncidentDate(), request.getIncidentDate()));
                    if (daysDiff <= 15) {
                        triggered = true;
                        reason = String.format("Duplicate claim detected: Policy %s has a prior claim (%s) for %s within %d days of incident date.",
                                request.getPolicyNumber(), existing.getClaimReferenceNumber(), request.getClaimType(), daysDiff);
                        break;
                    }
                }
            }
        }

        return FraudRuleResult.builder()
                .ruleCode(getRuleCode())
                .ruleName(ruleConfig.getName())
                .severity(ruleConfig.getSeverity())
                .weight(ruleConfig.getWeight())
                .triggered(triggered)
                .reason(triggered ? reason : "No duplicate claims detected within 15 days.")
                .recommendedAction(ruleConfig.getAction())
                .build();
    }
}
