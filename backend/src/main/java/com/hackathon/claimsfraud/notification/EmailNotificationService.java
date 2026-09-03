package com.hackathon.claimsfraud.notification;

import com.hackathon.claimsfraud.entity.Claim;
import com.hackathon.claimsfraud.entity.FraudAlert;
import com.hackathon.claimsfraud.entity.FraudAnalysis;
import com.hackathon.claimsfraud.entity.FraudRuleResult;
import com.hackathon.claimsfraud.repository.FraudAlertRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmailNotificationService implements NotificationService {

    private static final Logger log = LoggerFactory.getLogger(EmailNotificationService.class);

    private final JavaMailSender mailSender;
    private final FraudAlertRepository fraudAlertRepository;

    @Value("${app.mail.mode:MOCK}")
    private String mailMode;

    @Value("${app.mail.investigator-email:investigations@insurance-claims.com}")
    private String recipientEmail;

    public EmailNotificationService(JavaMailSender mailSender, FraudAlertRepository fraudAlertRepository) {
        this.mailSender = mailSender;
        this.fraudAlertRepository = fraudAlertRepository;
    }

    @Override
    public void sendHighRiskAlert(Claim claim, FraudAnalysis analysis) {
        if (analysis.getFraudScore() == null || analysis.getFraudScore() <= 75) {
            log.info("Claim {} fraud score {} is <= 75. Skipping investigator notification alert.",
                    claim.getClaimReferenceNumber(), analysis.getFraudScore());
            return;
        }

        String subject = String.format("HIGH RISK CLAIM ALERT - %s", claim.getClaimReferenceNumber());

        List<FraudRuleResult> triggeredRules = analysis.getRuleResults().stream()
                .filter(r -> Boolean.TRUE.equals(r.getTriggered()))
                .collect(Collectors.toList());

        StringBuilder body = new StringBuilder();
        body.append("=== HIGH RISK INSURANCE CLAIM DETECTED ===\n\n")
                .append("Claim Reference: ").append(claim.getClaimReferenceNumber()).append("\n")
                .append("Policy Number:   ").append(claim.getPolicyNumber()).append("\n")
                .append("Claim Type:      ").append(claim.getClaimType()).append("\n")
                .append("Claim Amount:    $").append(claim.getClaimAmount()).append("\n")
                .append("Fraud Score:     ").append(analysis.getFraudScore()).append(" / 100\n")
                .append("Risk Level:      ").append(analysis.getRiskLevel()).append("\n\n")
                .append("--- Triggered Fraud Rules ---\n");

        for (FraudRuleResult r : triggeredRules) {
            body.append(String.format("- [%s] %s (Weight: %.2f, Severity: %s)\n  Reason: %s\n  Recommended Action: %s\n",
                    r.getRuleCode(), r.getRuleName(), r.getWeight(), r.getSeverity(), r.getReason(), r.getRecommendedAction()));
        }

        body.append("\nOverall Action Required: ").append(analysis.getRecommendedAction()).append("\n")
                .append("\nPlease review this claim immediately in the Investigator Dashboard.\n");

        String messageContent = body.toString();

        log.info("Preparing investigator email alert for Claim Reference {}", claim.getClaimReferenceNumber());

        boolean sentSuccessfully = false;

        if ("SMTP".equalsIgnoreCase(mailMode)) {
            try {
                SimpleMailMessage mailMessage = new SimpleMailMessage();
                mailMessage.setTo(recipientEmail);
                mailMessage.setSubject(subject);
                mailMessage.setText(messageContent);
                mailSender.send(mailMessage);
                sentSuccessfully = true;
                log.info("Successfully sent SMTP email alert for claim {}", claim.getClaimReferenceNumber());
            } catch (Exception e) {
                log.error("Failed to send SMTP email for claim {}. Falling back to log record.", claim.getClaimReferenceNumber(), e);
            }
        } else {
            // MOCK MODE logging
            log.info("\n=======================================================\n" +
                            "[MOCK EMAIL NOTIFICATION SENT]\n" +
                            "To: {}\n" +
                            "Subject: {}\n" +
                            "Body:\n{}\n" +
                            "=======================================================",
                    recipientEmail, subject, messageContent);
            sentSuccessfully = true;
        }

        // Persist Alert Record
        FraudAlert alert = FraudAlert.builder()
                .claimId(claim.getId())
                .fraudScore(analysis.getFraudScore())
                .recipientEmail(recipientEmail)
                .subject(subject)
                .message(messageContent)
                .status(sentSuccessfully ? "SENT" : "FAILED")
                .build();

        fraudAlertRepository.save(alert);
    }
}
