package com.hackathon.claimsfraud.service;

import com.hackathon.claimsfraud.dto.ClaimResponse;
import com.hackathon.claimsfraud.dto.ClaimSubmissionRequest;
import com.hackathon.claimsfraud.entity.*;
import com.hackathon.claimsfraud.exception.BusinessValidationException;
import com.hackathon.claimsfraud.exception.ResourceNotFoundException;
import com.hackathon.claimsfraud.fraud.FraudDetectionEngine;
import com.hackathon.claimsfraud.mapper.ClaimMapper;
import com.hackathon.claimsfraud.notification.NotificationService;
import com.hackathon.claimsfraud.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClaimServiceTest {

    @Mock
    private ClaimRepository claimRepository;

    @Mock
    private PolicyRepository policyRepository;

    @Mock
    private FraudAnalysisRepository fraudAnalysisRepository;

    @Mock
    private ClaimDocumentRepository claimDocumentRepository;

    @Mock
    private FraudDetectionEngine fraudEngine;

    @Mock
    private NotificationService notificationService;

    @Mock
    private ClaimMapper claimMapper;

    @InjectMocks
    private ClaimService claimService;

    private Policy activePolicy;
    private ClaimSubmissionRequest validRequest;

    @BeforeEach
    void setUp() {
        activePolicy = Policy.builder()
                .id(1L)
                .policyNumber("POL-HOME-3003")
                .policyType(PolicyType.HOME)
                .policyHolderName("Robert Johnson")
                .startDate(LocalDate.now().minusYears(1))
                .endDate(LocalDate.now().plusYears(1))
                .sumInsured(new BigDecimal("250000.00"))
                .status("ACTIVE")
                .build();

        validRequest = ClaimSubmissionRequest.builder()
                .policyNumber("POL-HOME-3003")
                .policyType(PolicyType.HOME)
                .claimType(ClaimType.PROPERTY_DAMAGE)
                .incidentDate(LocalDate.now().minusDays(3))
                .incidentTime("14:30")
                .incidentLocation("Home Address")
                .incidentDescription("Water pipe leakage damage in kitchen")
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
    }

    @Test
    @DisplayName("Submitting valid claim should save claim and return ClaimResponse")
    void testSubmitClaimSuccess() {
        when(policyRepository.findByPolicyNumber("POL-HOME-3003")).thenReturn(Optional.of(activePolicy));
        when(claimRepository.findActiveClaimsForSameIncident(any(), any())).thenReturn(new ArrayList<>());
        when(claimRepository.findByPolicyNumber("POL-HOME-3003")).thenReturn(new ArrayList<>());

        FraudAnalysis mockAnalysis = FraudAnalysis.builder()
                .id(10L)
                .fraudScore(20)
                .riskLevel(RiskLevel.LOW)
                .analysisStatus("COMPLETED")
                .overallReason("Clean")
                .recommendedAction("Standard processing")
                .build();

        when(fraudEngine.analyzeClaim(any(), any(), any())).thenReturn(mockAnalysis);

        Claim savedEntity = Claim.builder()
                .id(100L)
                .claimReferenceNumber("CLM-20260902-123456")
                .policyNumber("POL-HOME-3003")
                .status(ClaimStatus.SUBMITTED)
                .build();

        when(claimMapper.toEntity(any(), any())).thenReturn(savedEntity);
        when(claimRepository.save(any())).thenReturn(savedEntity);
        when(fraudAnalysisRepository.save(any())).thenReturn(mockAnalysis);

        ClaimResponse mockResponse = ClaimResponse.builder()
                .id(100L)
                .claimReferenceNumber("CLM-20260902-123456")
                .status(ClaimStatus.SUBMITTED)
                .build();

        when(claimMapper.toClaimResponse(any(), any())).thenReturn(mockResponse);

        ClaimResponse result = claimService.submitClaim(validRequest);

        assertNotNull(result);
        assertEquals("CLM-20260902-123456", result.getClaimReferenceNumber());
        verify(claimRepository, times(1)).save(any());
        verify(fraudAnalysisRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Submitting claim for non-existent policy should throw BusinessValidationException")
    void testSubmitClaimPolicyNotFound() {
        when(policyRepository.findByPolicyNumber("INVALID-POLICY")).thenReturn(Optional.empty());

        validRequest.setPolicyNumber("INVALID-POLICY");

        assertThrows(BusinessValidationException.class, () -> claimService.submitClaim(validRequest));
    }

    @Test
    @DisplayName("Fetching non-existent claim by id should throw ResourceNotFoundException")
    void testGetClaimByIdNotFound() {
        when(claimRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> claimService.getClaimById(999L));
    }
}
