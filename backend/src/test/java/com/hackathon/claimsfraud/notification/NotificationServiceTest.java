package com.hackathon.claimsfraud.notification;

import com.hackathon.claimsfraud.entity.*;
import com.hackathon.claimsfraud.repository.FraudAlertRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @Mock
    private FraudAlertRepository fraudAlertRepository;

    @InjectMocks
    private EmailNotificationService notificationService;

    private Claim testClaim;
    private FraudAnalysis highRiskAnalysis;
    private FraudAnalysis lowRiskAnalysis;

    @BeforeEach
    void setUp() {
        testClaim = Claim.builder()
                .id(1L)
                .claimReferenceNumber("CLM-20260902-TEST01")
                .policyNumber("POL-AUTO-1001")
                .policyType(PolicyType.AUTO)
                .claimType(ClaimType.VEHICLE_THEFT)
                .claimAmount(new BigDecimal("45000.00"))
                .incidentDate(LocalDate.now().minusDays(2))
                .build();

        highRiskAnalysis = FraudAnalysis.builder()
                .id(10L)
                .fraudScore(88)
                .riskLevel(RiskLevel.HIGH)
                .analysisStatus("COMPLETED")
                .recommendedAction("Manual Review")
                .ruleResults(new ArrayList<>())
                .build();

        lowRiskAnalysis = FraudAnalysis.builder()
                .id(11L)
                .fraudScore(25)
                .riskLevel(RiskLevel.LOW)
                .analysisStatus("COMPLETED")
                .ruleResults(new ArrayList<>())
                .build();
    }

    @Test
    @DisplayName("High risk analysis (>75) should save fraud alert log")
    void testSendHighRiskAlertHighScore() {
        notificationService.sendHighRiskAlert(testClaim, highRiskAnalysis);

        verify(fraudAlertRepository, times(1)).save(any(FraudAlert.class));
    }

    @Test
    @DisplayName("Low risk analysis (<=75) should NOT send alert or save fraud alert")
    void testSendHighRiskAlertLowScore() {
        notificationService.sendHighRiskAlert(testClaim, lowRiskAnalysis);

        verify(fraudAlertRepository, never()).save(any(FraudAlert.class));
    }
}
