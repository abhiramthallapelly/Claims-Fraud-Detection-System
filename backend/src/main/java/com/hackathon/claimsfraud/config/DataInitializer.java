package com.hackathon.claimsfraud.config;

import com.hackathon.claimsfraud.entity.*;
import com.hackathon.claimsfraud.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

@Configuration
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final PolicyRepository policyRepository;
    private final InvestigatorRepository investigatorRepository;
    private final ClaimRepository claimRepository;
    private final FraudAnalysisRepository fraudAnalysisRepository;

    public DataInitializer(PolicyRepository policyRepository,
                           InvestigatorRepository investigatorRepository,
                           ClaimRepository claimRepository,
                           FraudAnalysisRepository fraudAnalysisRepository) {
        this.policyRepository = policyRepository;
        this.investigatorRepository = investigatorRepository;
        this.claimRepository = claimRepository;
        this.fraudAnalysisRepository = fraudAnalysisRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (policyRepository.count() > 0) {
            log.info("Database already contains seed data. Skipping initialization.");
            return;
        }

        log.info("Seeding initial policies, investigators, and demo claims into database...");

        // 1. Seed Investigators
        Investigator inv1 = Investigator.builder().username("inv_lead").email("lead.investigator@insurance.com").active(true).build();
        Investigator inv2 = Investigator.builder().username("sarah_fraud").email("sarah.smith@insurance.com").active(true).build();
        Investigator inv3 = Investigator.builder().username("mark_audit").email("mark.davis@insurance.com").active(true).build();
        investigatorRepository.saveAll(Arrays.asList(inv1, inv2, inv3));

        // 2. Seed Policies (10 Policies: AUTO, HEALTH, HOME)
        LocalDate today = LocalDate.now();

        // High Risk Demo Policy 1: Recently created AUTO policy (15 days old)
        Policy p1 = Policy.builder()
                .policyNumber("POL-AUTO-1001")
                .policyType(PolicyType.AUTO)
                .policyHolderName("Johnathan Doe")
                .policyHolderPhone("9876543210")
                .policyHolderEmail("john.doe@example.com")
                .startDate(today.minusDays(15))
                .endDate(today.plusYears(1))
                .sumInsured(new BigDecimal("50000.00"))
                .status("ACTIVE")
                .vehicleRegistrationNumber("KA-01-AB-1234")
                .driverLicenseNumber("DL-987654321")
                .build();

        // High Risk Demo Policy 2: HEALTH policy for duplicate/frequent claims
        Policy p2 = Policy.builder()
                .policyNumber("POL-HLTH-2002")
                .policyType(PolicyType.HEALTH)
                .policyHolderName("Alice Smith")
                .policyHolderPhone("9812345678")
                .policyHolderEmail("alice.smith@example.com")
                .startDate(today.minusYears(2))
                .endDate(today.plusMonths(6))
                .sumInsured(new BigDecimal("100000.00"))
                .status("ACTIVE")
                .build();

        // Low Risk Demo Policy 3: Established HOME policy
        Policy p3 = Policy.builder()
                .policyNumber("POL-HOME-3003")
                .policyType(PolicyType.HOME)
                .policyHolderName("Robert Johnson")
                .policyHolderPhone("9988776655")
                .policyHolderEmail("robert.j@example.com")
                .startDate(today.minusYears(3))
                .endDate(today.plusMonths(8))
                .sumInsured(new BigDecimal("250000.00"))
                .status("ACTIVE")
                .build();

        Policy p4 = Policy.builder()
                .policyNumber("POL-AUTO-1004")
                .policyType(PolicyType.AUTO)
                .policyHolderName("Michael Brown")
                .policyHolderPhone("9765432109")
                .policyHolderEmail("mbrown@example.com")
                .startDate(today.minusMonths(8))
                .endDate(today.plusMonths(4))
                .sumInsured(new BigDecimal("75000.00"))
                .status("ACTIVE")
                .vehicleRegistrationNumber("MH-12-CD-5678")
                .driverLicenseNumber("DL-123456789")
                .build();

        Policy p5 = Policy.builder()
                .policyNumber("POL-HLTH-2005")
                .policyType(PolicyType.HEALTH)
                .policyHolderName("Emily Davis")
                .policyHolderPhone("9654321098")
                .policyHolderEmail("emily.davis@example.com")
                .startDate(today.minusMonths(18))
                .endDate(today.plusMonths(6))
                .sumInsured(new BigDecimal("150000.00"))
                .status("ACTIVE")
                .build();

        Policy p6 = Policy.builder()
                .policyNumber("POL-HOME-3006")
                .policyType(PolicyType.HOME)
                .policyHolderName("David Wilson")
                .policyHolderPhone("9543210987")
                .policyHolderEmail("dwilson@example.com")
                .startDate(today.minusYears(1))
                .endDate(today.plusYears(1))
                .sumInsured(new BigDecimal("500000.00"))
                .status("ACTIVE")
                .build();

        Policy p7 = Policy.builder()
                .policyNumber("POL-AUTO-1007")
                .policyType(PolicyType.AUTO)
                .policyHolderName("Jessica Taylor")
                .policyHolderPhone("9432109876")
                .policyHolderEmail("jtaylor@example.com")
                .startDate(today.minusDays(10)) // Very new policy
                .endDate(today.plusYears(1))
                .sumInsured(new BigDecimal("60000.00"))
                .status("ACTIVE")
                .vehicleRegistrationNumber("DL-03-EF-9012")
                .driverLicenseNumber("DL-554433221")
                .build();

        Policy p8 = Policy.builder()
                .policyNumber("POL-HLTH-2008")
                .policyType(PolicyType.HEALTH)
                .policyHolderName("Christopher Martinez")
                .policyHolderPhone("9321098765")
                .policyHolderEmail("cmartinez@example.com")
                .startDate(today.minusMonths(14))
                .endDate(today.plusMonths(10))
                .sumInsured(new BigDecimal("200000.00"))
                .status("ACTIVE")
                .build();

        Policy p9 = Policy.builder()
                .policyNumber("POL-HOME-3009")
                .policyType(PolicyType.HOME)
                .policyHolderName("Amanda White")
                .policyHolderPhone("9210987654")
                .policyHolderEmail("awhite@example.com")
                .startDate(today.minusYears(4))
                .endDate(today.plusMonths(2))
                .sumInsured(new BigDecimal("300000.00"))
                .status("INACTIVE")
                .build();

        Policy p10 = Policy.builder()
                .policyNumber("POL-AUTO-1010")
                .policyType(PolicyType.AUTO)
                .policyHolderName("Daniel Anderson")
                .policyHolderPhone("9109876543")
                .policyHolderEmail("danderson@example.com")
                .startDate(today.minusMonths(6))
                .endDate(today.plusMonths(6))
                .sumInsured(new BigDecimal("45000.00"))
                .status("ACTIVE")
                .vehicleRegistrationNumber("TN-09-GH-3456")
                .driverLicenseNumber("DL-778899001")
                .build();

        policyRepository.saveAll(Arrays.asList(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10));

        // 3. Seed Historical Claims
        Claim c1 = Claim.builder()
                .claimReferenceNumber("CLM-20260815-A10101")
                .policyNumber("POL-HLTH-2002")
                .policyType(PolicyType.HEALTH)
                .claimType(ClaimType.MEDICAL)
                .incidentDate(today.minusDays(20))
                .incidentTime(LocalTime.of(14, 30))
                .incidentLocation("City Hospital Center")
                .incidentDescription("Emergency hospitalization for acute appendicitis treatment.")
                .thirdPartyInvolved(false)
                .policeReportFiled(false)
                .injuriesOrDeaths(true)
                .injuredPersonName("Alice Smith")
                .injuryDeathType("Surgery")
                .injuredPersonAge(34)
                .claimantIsPolicyHolder(true)
                .claimantName("Alice Smith")
                .relationship(RelationshipType.SELF)
                .contactPhone("9812345678")
                .contactEmail("alice.smith@example.com")
                .claimAmount(new BigDecimal("15000.00"))
                .medicalDocumentsAvailable(true)
                .declarationAccepted(true)
                .consentAccepted(true)
                .status(ClaimStatus.APPROVED)
                .createdAt(LocalDateTime.now().minusDays(18))
                .build();

        Claim c2 = Claim.builder()
                .claimReferenceNumber("CLM-20260820-B20202")
                .policyNumber("POL-HLTH-2002")
                .policyType(PolicyType.HEALTH)
                .claimType(ClaimType.MEDICAL)
                .incidentDate(today.minusDays(15))
                .incidentTime(LocalTime.of(11, 15))
                .incidentLocation("Metro Clinic")
                .incidentDescription("Post-operative diagnostic tests and specialized consultation.")
                .thirdPartyInvolved(false)
                .policeReportFiled(false)
                .injuriesOrDeaths(true)
                .injuredPersonName("Alice Smith")
                .injuryDeathType("Follow-up treatment")
                .injuredPersonAge(34)
                .claimantIsPolicyHolder(true)
                .claimantName("Alice Smith")
                .relationship(RelationshipType.SELF)
                .contactPhone("9812345678")
                .contactEmail("alice.smith@example.com")
                .claimAmount(new BigDecimal("8000.00"))
                .medicalDocumentsAvailable(true)
                .declarationAccepted(true)
                .consentAccepted(true)
                .status(ClaimStatus.APPROVED)
                .createdAt(LocalDateTime.now().minusDays(14))
                .build();

        Claim c3 = Claim.builder()
                .claimReferenceNumber("CLM-20260825-C30303")
                .policyNumber("POL-HLTH-2002")
                .policyType(PolicyType.HEALTH)
                .claimType(ClaimType.MEDICAL)
                .incidentDate(today.minusDays(10))
                .incidentTime(LocalTime.of(16, 0))
                .incidentLocation("City Pharmacy")
                .incidentDescription("Prescription medication reimbursement claim.")
                .thirdPartyInvolved(false)
                .policeReportFiled(false)
                .injuriesOrDeaths(false)
                .claimantIsPolicyHolder(true)
                .claimantName("Alice Smith")
                .relationship(RelationshipType.SELF)
                .contactPhone("9812345678")
                .contactEmail("alice.smith@example.com")
                .claimAmount(new BigDecimal("2500.00"))
                .medicalDocumentsAvailable(true)
                .declarationAccepted(true)
                .consentAccepted(true)
                .status(ClaimStatus.APPROVED)
                .createdAt(LocalDateTime.now().minusDays(8))
                .build();

        // Low-risk claim for POL-HOME-3003
        Claim c4 = Claim.builder()
                .claimReferenceNumber("CLM-20260830-D40404")
                .policyNumber("POL-HOME-3003")
                .policyType(PolicyType.HOME)
                .claimType(ClaimType.PROPERTY_DAMAGE)
                .incidentDate(today.minusDays(5))
                .incidentTime(LocalTime.of(15, 45))
                .incidentLocation("Oakwood Residence")
                .incidentDescription("Storm water pipe burst causing kitchen floor damage.")
                .thirdPartyInvolved(false)
                .policeReportFiled(false)
                .injuriesOrDeaths(false)
                .claimantIsPolicyHolder(true)
                .claimantName("Robert Johnson")
                .relationship(RelationshipType.SELF)
                .contactPhone("9988776655")
                .contactEmail("robert.j@example.com")
                .claimAmount(new BigDecimal("12500.00"))
                .declarationAccepted(true)
                .consentAccepted(true)
                .status(ClaimStatus.SUBMITTED)
                .createdAt(LocalDateTime.now().minusDays(3))
                .build();

        // High-risk claim pre-seeded for demo for POL-AUTO-1001
        Claim c5 = Claim.builder()
                .claimReferenceNumber("CLM-20260901-E50505")
                .policyNumber("POL-AUTO-1001")
                .policyType(PolicyType.AUTO)
                .claimType(ClaimType.VEHICLE_THEFT)
                .incidentDate(today.minusDays(2))
                .incidentTime(LocalTime.of(2, 30)) // 02:30 AM -> triggers FD003
                .incidentLocation("Downtown Parking Garage")
                .incidentDescription("Vehicle stolen from overnight parking structure while unattended.")
                .thirdPartyInvolved(true)
                .thirdPartyName("Unidentified Perpetrator")
                .thirdPartyContact("N/A")
                .policeReportFiled(true)
                .policeReportNumber("INVALID-9988") // triggers FD006
                .policeStationName("Central Precinct")
                .injuriesOrDeaths(false)
                .claimantIsPolicyHolder(false) // triggers FD008
                .claimantName("Mark Doe")
                .relationship(RelationshipType.OTHER)
                .contactPhone("9876543211")
                .contactEmail("mark.doe@example.com")
                .claimAmount(new BigDecimal("48000.00")) // > 90% sum insured on 15-day policy -> triggers FD007 & FD002
                .driverLicense("DL-987654321")
                .vehicleRegistration("KA-01-AB-1234")
                .declarationAccepted(true)
                .consentAccepted(true)
                .status(ClaimStatus.FLAGGED)
                .createdAt(LocalDateTime.now().minusDays(1))
                .build();

        claimRepository.saveAll(Arrays.asList(c1, c2, c3, c4, c5));

        // 4. Seed Fraud Analyses
        FraudAnalysis fa4 = FraudAnalysis.builder()
                .claimId(c4.getId())
                .fraudScore(0)
                .riskLevel(RiskLevel.LOW)
                .analysisStatus("COMPLETED")
                .overallReason("All automated fraud rule checks passed cleanly.")
                .recommendedAction("Standard claims processing")
                .analyzedAt(LocalDateTime.now().minusDays(3))
                .build();
        fa4.addRuleResult(FraudRuleResult.builder().ruleCode("FD001").ruleName("Duplicate Claims").severity("HIGH").weight(0.9).triggered(false).reason("No duplicate claims.").recommendedAction("Manual review").build());
        fa4.addRuleResult(FraudRuleResult.builder().ruleCode("FD003").ruleName("Unusual Claim Time").severity("LOW").weight(0.4).triggered(false).reason("Normal hours.").recommendedAction("Review").build());

        FraudAnalysis fa5 = FraudAnalysis.builder()
                .claimId(c5.getId())
                .fraudScore(100) // Capped at 100 (0.7 + 0.4 + 0.95 + 0.88 + 0.7 = 3.63 -> 363 -> 100)
                .riskLevel(RiskLevel.HIGH)
                .analysisStatus("COMPLETED")
                .overallReason("Vehicle theft claim filed within 30 days of policy start; Incident reported during suspicious early morning hours (02:30); Police report unverified; Claim amount >90% sum insured under 90 days; Inconsistent claimant.")
                .recommendedAction("Flag for fraud investigation; Financial review; Identity verification")
                .analyzedAt(LocalDateTime.now().minusDays(1))
                .build();
        fa5.addRuleResult(FraudRuleResult.builder().ruleCode("FD002").ruleName("Stolen Vehicle Recently Insured").severity("MEDIUM").weight(0.7).triggered(true).reason("Vehicle theft claim filed within 13 days of policy activation.").recommendedAction("Investigation").build());
        fa5.addRuleResult(FraudRuleResult.builder().ruleCode("FD003").ruleName("Unusual Claim Time").severity("LOW").weight(0.4).triggered(true).reason("Incident reported during suspicious late-night window (02:30).").recommendedAction("Review").build());
        fa5.addRuleResult(FraudRuleResult.builder().ruleCode("FD006").ruleName("Invalid Police Report").severity("HIGH").weight(0.95).triggered(true).reason("Police report number 'INVALID-9988' could not be verified.").recommendedAction("Flag for fraud").build());
        fa5.addRuleResult(FraudRuleResult.builder().ruleCode("FD007").ruleName("High Claim Amount vs Policy Sum Insured").severity("HIGH").weight(0.88).triggered(true).reason("Claim amount ($48000.00) is 96.0% of policy sum insured ($50000.00) while policy is 15 days old.").recommendedAction("Financial review").build());
        fa5.addRuleResult(FraudRuleResult.builder().ruleCode("FD008").ruleName("Inconsistent Claimant Information").severity("MEDIUM").weight(0.7).triggered(true).reason("Claimant 'Mark Doe' is not primary policyholder 'Johnathan Doe'.").recommendedAction("Identity verification").build());

        fraudAnalysisRepository.saveAll(Arrays.asList(fa4, fa5));

        log.info("Database seeding completed successfully. 10 policies, 3 investigators, 5 claims, and fraud analysis initialized.");
    }
}
