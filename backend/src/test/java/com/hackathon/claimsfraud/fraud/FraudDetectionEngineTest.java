package com.hackathon.claimsfraud.fraud;

import com.hackathon.claimsfraud.dto.ClaimSubmissionRequest;
import com.hackathon.claimsfraud.entity.*;
import com.hackathon.claimsfraud.service.PoliceReportVerificationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FraudDetectionEngineTest {

    private FraudDetectionEngine fraudEngine;

    @BeforeEach
    void setUp() {
        List<FraudRuleConfig> ruleConfigs = Arrays.asList(
                new FraudRuleConfig("FD001", "Duplicate Claims", "HIGH", 0.9, "Manual review", "Description", true),
                new FraudRuleConfig("FD002", "Stolen Vehicle Recently Insured", "MEDIUM", 0.7, "Investigation", "Description", true),
                new FraudRuleConfig("FD003", "Unusual Claim Time", "LOW", 0.4, "Review", "Description", true),
                new FraudRuleConfig("FD004", "Frequent Claims", "MEDIUM", 0.6, "Pattern analysis", "Description", true),
                new FraudRuleConfig("FD005", "Delayed Claim Filing", "MEDIUM", 0.65, "Delay investigation", "Description", true),
                new FraudRuleConfig("FD006", "Invalid Police Report", "HIGH", 0.95, "Flag for fraud", "Description", true),
                new FraudRuleConfig("FD007", "High Claim Amount vs Policy Sum Insured", "HIGH", 0.88, "Financial review", "Description", true),
                new FraudRuleConfig("FD008", "Inconsistent Claimant Information", "MEDIUM", 0.7, "Identity verification", "Description", true)
        );

        FraudRuleLoader loader = new FraudRuleLoader(null, null) {
            @Override
            public List<FraudRuleConfig> getLoadedRules() {
                return ruleConfigs;
            }
        };

        PoliceReportVerificationService verificationService = new PoliceReportVerificationService();

        List<FraudRuleEvaluator> evaluators = Arrays.asList(
                new FD001DuplicateClaimsEvaluator(),
                new FD002StolenVehicleRecentlyInsuredEvaluator(),
                new FD003UnusualClaimTimeEvaluator(),
                new FD004FrequentClaimsEvaluator(),
                new FD005DelayedClaimFilingEvaluator(),
                new FD006InvalidPoliceReportEvaluator(verificationService),
                new FD007HighClaimAmountEvaluator(),
                new FD008InconsistentClaimantEvaluator()
        );

        fraudEngine = new FraudDetectionEngine(loader, evaluators);
    }

    @Test
    @DisplayName("Low risk claim scenario should produce score < 50 and RiskLevel.LOW")
    void testLowRiskClaimScenario() {
        Policy policy = Policy.builder()
                .policyNumber("POL-HOME-3003")
                .policyType(PolicyType.HOME)
                .policyHolderName("Robert Johnson")
                .startDate(LocalDate.now().minusYears(2))
                .endDate(LocalDate.now().plusYears(1))
                .sumInsured(new BigDecimal("250000.00"))
                .status("ACTIVE")
                .build();

        ClaimSubmissionRequest request = ClaimSubmissionRequest.builder()
                .policyNumber("POL-HOME-3003")
                .policyType(PolicyType.HOME)
                .claimType(ClaimType.PROPERTY_DAMAGE)
                .incidentDate(LocalDate.now().minusDays(5))
                .incidentTime("14:30")
                .incidentLocation("Home Address")
                .incidentDescription("Water leakage from roof after rainfall")
                .thirdPartyInvolved(false)
                .policeReportFiled(false)
                .injuriesOrDeaths(false)
                .claimantIsPolicyHolder(true)
                .claimantName("Robert Johnson")
                .relationship(RelationshipType.SELF)
                .contactPhone("9988776655")
                .contactEmail("robert@example.com")
                .claimAmount(new BigDecimal("5000.00"))
                .declarationAccepted(true)
                .consentAccepted(true)
                .build();

        FraudAnalysis analysis = fraudEngine.analyzeClaim(request, policy, new ArrayList<>());

        assertNotNull(analysis);
        assertTrue(analysis.getFraudScore() < 50, "Low risk claim score should be < 50");
        assertEquals(RiskLevel.LOW, analysis.getRiskLevel());
    }

    @Test
    @DisplayName("High risk demo scenario triggering multiple rules should cap score at 100 and produce RiskLevel.HIGH")
    void testHighRiskClaimScenario() {
        Policy policy = Policy.builder()
                .policyNumber("POL-AUTO-1001")
                .policyType(PolicyType.AUTO)
                .policyHolderName("Johnathan Doe")
                .startDate(LocalDate.now().minusDays(15)) // Recent policy < 30 days
                .endDate(LocalDate.now().plusYears(1))
                .sumInsured(new BigDecimal("50000.00"))
                .status("ACTIVE")
                .build();

        ClaimSubmissionRequest request = ClaimSubmissionRequest.builder()
                .policyNumber("POL-AUTO-1001")
                .policyType(PolicyType.AUTO)
                .claimType(ClaimType.VEHICLE_THEFT) // Triggers FD002
                .incidentDate(LocalDate.now().minusDays(2))
                .incidentTime("02:30") // Triggers FD003
                .incidentLocation("Downtown Garage")
                .incidentDescription("Vehicle stolen during late night hours")
                .thirdPartyInvolved(true)
                .thirdPartyName("Unknown")
                .thirdPartyContact("N/A")
                .policeReportFiled(true)
                .policeReportNumber("UNVERIFIED-123") // Triggers FD006
                .policeStationName("City Precinct")
                .injuriesOrDeaths(false)
                .claimantIsPolicyHolder(false) // Triggers FD008
                .claimantName("Mark Doe")
                .relationship(RelationshipType.OTHER)
                .contactPhone("9876543211")
                .contactEmail("mark@example.com")
                .claimAmount(new BigDecimal("48000.00")) // > 90% sum insured -> Triggers FD007
                .driverLicense("DL12345")
                .vehicleRegistration("REG12345")
                .declarationAccepted(true)
                .consentAccepted(true)
                .build();

        FraudAnalysis analysis = fraudEngine.analyzeClaim(request, policy, new ArrayList<>());

        assertNotNull(analysis);
        assertEquals(100, analysis.getFraudScore(), "High risk combined score should be capped at 100");
        assertEquals(RiskLevel.HIGH, analysis.getRiskLevel());
        assertTrue(analysis.getRuleResults().stream().filter(FraudRuleResult::getTriggered).count() >= 4);
    }
}
