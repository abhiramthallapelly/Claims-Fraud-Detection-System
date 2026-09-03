package com.hackathon.claimsfraud.fraud;

import com.hackathon.claimsfraud.dto.ClaimSubmissionRequest;
import com.hackathon.claimsfraud.entity.Claim;
import com.hackathon.claimsfraud.entity.FraudRuleResult;
import com.hackathon.claimsfraud.entity.Policy;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FD008InconsistentClaimantEvaluator implements FraudRuleEvaluator {

    @Override
    public String getRuleCode() {
        return "FD008";
    }

    @Override
    public FraudRuleResult evaluate(ClaimSubmissionRequest request, Policy policy, List<Claim> historicalClaims, FraudRuleConfig ruleConfig) {
        boolean triggered = false;
        String reason = null;

        if (Boolean.FALSE.equals(request.getClaimantIsPolicyHolder()) && policy != null) {
            String claimantName = request.getClaimantName() != null ? request.getClaimantName().trim().toLowerCase() : "";
            String policyHolderName = policy.getPolicyHolderName() != null ? policy.getPolicyHolderName().trim().toLowerCase() : "";

            if (!claimantName.equals(policyHolderName)) {
                // Claimant is different person
                triggered = true;
                reason = String.format("Claimant '%s' (Relationship: %s) is not the primary policyholder '%s'. Identity verification required.",
                        request.getClaimantName(), request.getRelationship(), policy.getPolicyHolderName());
            }
        }

        return FraudRuleResult.builder()
                .ruleCode(getRuleCode())
                .ruleName(ruleConfig.getName())
                .severity(ruleConfig.getSeverity())
                .weight(ruleConfig.getWeight())
                .triggered(triggered)
                .reason(triggered ? reason : "Claimant is primary policyholder or details match policy record.")
                .recommendedAction(ruleConfig.getAction())
                .build();
    }
}
