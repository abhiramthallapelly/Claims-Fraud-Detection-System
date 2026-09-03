package com.hackathon.claimsfraud.fraud;

import com.hackathon.claimsfraud.dto.ClaimSubmissionRequest;
import com.hackathon.claimsfraud.entity.Claim;
import com.hackathon.claimsfraud.entity.FraudRuleResult;
import com.hackathon.claimsfraud.entity.Policy;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
public class FD003UnusualClaimTimeEvaluator implements FraudRuleEvaluator {

    @Override
    public String getRuleCode() {
        return "FD003";
    }

    @Override
    public FraudRuleResult evaluate(ClaimSubmissionRequest request, Policy policy, List<Claim> historicalClaims, FraudRuleConfig ruleConfig) {
        boolean triggered = false;
        String reason = null;

        if (request.getIncidentTime() != null && !request.getIncidentTime().trim().isEmpty()) {
            try {
                String timeStr = request.getIncidentTime().trim();
                LocalTime time;
                if (timeStr.length() == 5) {
                    time = LocalTime.parse(timeStr, DateTimeFormatter.ofPattern("HH:mm"));
                } else {
                    time = LocalTime.parse(timeStr);
                }

                int hour = time.getHour();
                if (hour >= 0 && hour < 4) {
                    triggered = true;
                    reason = String.format("Incident reported during suspicious late-night/early-morning window (Reported time: %s).", timeStr);
                }
            } catch (Exception e) {
                // If parsing fails, do not trigger
            }
        }

        return FraudRuleResult.builder()
                .ruleCode(getRuleCode())
                .ruleName(ruleConfig.getName())
                .severity(ruleConfig.getSeverity())
                .weight(ruleConfig.getWeight())
                .triggered(triggered)
                .reason(triggered ? reason : "Incident time is outside suspicious early morning hours (00:00 - 04:00).")
                .recommendedAction(ruleConfig.getAction())
                .build();
    }
}
