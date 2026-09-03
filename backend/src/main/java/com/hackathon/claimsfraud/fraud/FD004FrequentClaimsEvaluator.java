package com.hackathon.claimsfraud.fraud;

import com.hackathon.claimsfraud.dto.ClaimSubmissionRequest;
import com.hackathon.claimsfraud.entity.Claim;
import com.hackathon.claimsfraud.entity.FraudRuleResult;
import com.hackathon.claimsfraud.entity.Policy;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FD004FrequentClaimsEvaluator implements FraudRuleEvaluator {

    @Override
    public String getRuleCode() {
        return "FD004";
    }

    @Override
    public FraudRuleResult evaluate(ClaimSubmissionRequest request, Policy policy, List<Claim> historicalClaims, FraudRuleConfig ruleConfig) {
        boolean triggered = false;
        String reason = null;

        int claimCount = historicalClaims != null ? historicalClaims.size() : 0;
        if (claimCount > 3) {
            triggered = true;
            reason = String.format("Policy %s has %d claims submitted in the past 12 months (Threshold: > 3).",
                    request.getPolicyNumber(), claimCount);
        }

        return FraudRuleResult.builder()
                .ruleCode(getRuleCode())
                .ruleName(ruleConfig.getName())
                .severity(ruleConfig.getSeverity())
                .weight(ruleConfig.getWeight())
                .triggered(triggered)
                .reason(triggered ? reason : String.format("Claim frequency normal (%d claims in past 12 months).", claimCount))
                .recommendedAction(ruleConfig.getAction())
                .build();
    }
}
