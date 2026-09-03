package com.hackathon.claimsfraud.fraud;

import com.hackathon.claimsfraud.dto.ClaimSubmissionRequest;
import com.hackathon.claimsfraud.entity.Claim;
import com.hackathon.claimsfraud.entity.FraudRuleResult;
import com.hackathon.claimsfraud.entity.Policy;
import com.hackathon.claimsfraud.service.PoliceReportVerificationService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FD006InvalidPoliceReportEvaluator implements FraudRuleEvaluator {

    private final PoliceReportVerificationService verificationService;

    public FD006InvalidPoliceReportEvaluator(PoliceReportVerificationService verificationService) {
        this.verificationService = verificationService;
    }

    @Override
    public String getRuleCode() {
        return "FD006";
    }

    @Override
    public FraudRuleResult evaluate(ClaimSubmissionRequest request, Policy policy, List<Claim> historicalClaims, FraudRuleConfig ruleConfig) {
        boolean triggered = false;
        String reason = null;

        if (Boolean.TRUE.equals(request.getPoliceReportFiled())) {
            boolean isValid = verificationService.isPoliceReportValid(
                    request.getPoliceReportNumber(),
                    request.getPoliceStationName()
            );

            if (!isValid) {
                triggered = true;
                reason = String.format("Police report number '%s' (Station: '%s') could not be verified in the law enforcement database.",
                        request.getPoliceReportNumber(), request.getPoliceStationName());
            }
        }

        return FraudRuleResult.builder()
                .ruleCode(getRuleCode())
                .ruleName(ruleConfig.getName())
                .severity(ruleConfig.getSeverity())
                .weight(ruleConfig.getWeight())
                .triggered(triggered)
                .reason(triggered ? reason : "Police report verified successfully or not required.")
                .recommendedAction(ruleConfig.getAction())
                .build();
    }
}
