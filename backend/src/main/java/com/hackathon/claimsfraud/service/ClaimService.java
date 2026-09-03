package com.hackathon.claimsfraud.service;

import com.hackathon.claimsfraud.dto.*;
import com.hackathon.claimsfraud.entity.*;
import com.hackathon.claimsfraud.exception.BusinessValidationException;
import com.hackathon.claimsfraud.exception.DuplicateClaimException;
import com.hackathon.claimsfraud.exception.ResourceNotFoundException;
import com.hackathon.claimsfraud.fraud.FraudDetectionEngine;
import com.hackathon.claimsfraud.mapper.ClaimMapper;
import com.hackathon.claimsfraud.notification.NotificationService;
import com.hackathon.claimsfraud.repository.*;
import com.hackathon.claimsfraud.util.ClaimReferenceGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClaimService {

    private static final Logger log = LoggerFactory.getLogger(ClaimService.class);

    private final ClaimRepository claimRepository;
    private final PolicyRepository policyRepository;
    private final FraudAnalysisRepository fraudAnalysisRepository;
    private final ClaimDocumentRepository claimDocumentRepository;
    private final FraudDetectionEngine fraudEngine;
    private final NotificationService notificationService;
    private final ClaimMapper claimMapper;

    public ClaimService(ClaimRepository claimRepository,
                        PolicyRepository policyRepository,
                        FraudAnalysisRepository fraudAnalysisRepository,
                        ClaimDocumentRepository claimDocumentRepository,
                        FraudDetectionEngine fraudEngine,
                        NotificationService notificationService,
                        ClaimMapper claimMapper) {
        this.claimRepository = claimRepository;
        this.policyRepository = policyRepository;
        this.fraudAnalysisRepository = fraudAnalysisRepository;
        this.claimDocumentRepository = claimDocumentRepository;
        this.fraudEngine = fraudEngine;
        this.notificationService = notificationService;
        this.claimMapper = claimMapper;
    }

    @Transactional
    public ClaimResponse submitClaim(ClaimSubmissionRequest request) {
        log.info("Processing claim submission for Policy {}", request.getPolicyNumber());

        // 1. Verify policy exists and is active
        Policy policy = policyRepository.findByPolicyNumber(request.getPolicyNumber())
                .orElseThrow(() -> new BusinessValidationException("Policy not found with number: " + request.getPolicyNumber()));

        if (!"ACTIVE".equalsIgnoreCase(policy.getStatus())) {
            throw new BusinessValidationException("Policy is not active. Status: " + policy.getStatus());
        }

        // 2. Validate policy type match
        if (policy.getPolicyType() != request.getPolicyType()) {
            throw new BusinessValidationException(String.format("Submitted policy type (%s) does not match policy record (%s)",
                    request.getPolicyType(), policy.getPolicyType()));
        }

        // 3. Verify policy type and claim type compatibility
        validatePolicyClaimTypeCompatibility(request.getPolicyType(), request.getClaimType());

        // 4. Verify incident date coverage
        if (request.getIncidentDate().isBefore(policy.getStartDate())) {
            throw new BusinessValidationException(String.format("Incident date (%s) is before policy coverage start date (%s)",
                    request.getIncidentDate(), policy.getStartDate()));
        }
        if (request.getIncidentDate().isAfter(policy.getEndDate())) {
            throw new BusinessValidationException(String.format("Incident date (%s) is after policy coverage end date (%s)",
                    request.getIncidentDate(), policy.getEndDate()));
        }

        // 5. Validate conditional business fields
        validateConditionalFields(request, policy);

        // 6. Check duplicate active claims for same incident
        List<Claim> existingIncidentClaims = claimRepository.findActiveClaimsForSameIncident(
                request.getPolicyNumber(), request.getIncidentDate());
        if (!existingIncidentClaims.isEmpty()) {
            throw new DuplicateClaimException(String.format("An active claim already exists for policy %s on incident date %s (Reference: %s)",
                    request.getPolicyNumber(), request.getIncidentDate(), existingIncidentClaims.get(0).getClaimReferenceNumber()));
        }

        // 7. Generate Reference Number
        String claimReference = ClaimReferenceGenerator.generateReferenceNumber();

        // 8. Fetch historical claims for policy
        List<Claim> historicalClaims = claimRepository.findByPolicyNumber(request.getPolicyNumber());

        // 9. Execute Fraud Engine
        FraudAnalysis fraudAnalysis = fraudEngine.analyzeClaim(request, policy, historicalClaims);

        // 10. Map entity & set status based on risk score
        Claim claim = claimMapper.toEntity(request, claimReference);
        if (fraudAnalysis.getFraudScore() > 75) {
            claim.setStatus(ClaimStatus.FLAGGED);
        } else if (fraudAnalysis.getFraudScore() >= 50) {
            claim.setStatus(ClaimStatus.IN_REVIEW);
        } else {
            claim.setStatus(ClaimStatus.SUBMITTED);
        }

        Claim savedClaim = claimRepository.save(claim);

        // Link fraud analysis to claim and save
        fraudAnalysis.setClaimId(savedClaim.getId());
        FraudAnalysis savedAnalysis = fraudAnalysisRepository.save(fraudAnalysis);

        // Save documents summary if applicable
        saveClaimDocuments(savedClaim, request);

        // 11. Trigger High-Risk Email Alert if fraudScore > 75
        if (savedAnalysis.getFraudScore() > 75) {
            log.info("Fraud score {} > 75. Triggering investigator email alert for claim {}",
                    savedAnalysis.getFraudScore(), savedClaim.getClaimReferenceNumber());
            notificationService.sendHighRiskAlert(savedClaim, savedAnalysis);
        }

        return claimMapper.toClaimResponse(savedClaim, savedAnalysis);
    }

    @Transactional(readOnly = true)
    public List<ClaimResponse> getAllClaims() {
        List<Claim> claims = claimRepository.findAll();
        return claims.stream()
                .map(claim -> {
                    FraudAnalysis analysis = fraudAnalysisRepository.findByClaimId(claim.getId()).orElse(null);
                    return claimMapper.toClaimResponse(claim, analysis);
                })
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ClaimResponse getClaimById(Long id) {
        Claim claim = claimRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Claim not found with id: " + id));
        FraudAnalysis analysis = fraudAnalysisRepository.findByClaimId(claim.getId()).orElse(null);
        return claimMapper.toClaimResponse(claim, analysis);
    }

    @Transactional(readOnly = true)
    public ClaimResponse getClaimByReferenceNumber(String claimReferenceNumber) {
        Claim claim = claimRepository.findByClaimReferenceNumber(claimReferenceNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Claim not found with reference: " + claimReferenceNumber));
        FraudAnalysis analysis = fraudAnalysisRepository.findByClaimId(claim.getId()).orElse(null);
        return claimMapper.toClaimResponse(claim, analysis);
    }

    @Transactional(readOnly = true)
    public FraudAnalysisResponse getFraudAnalysisByClaimId(Long claimId) {
        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() -> new ResourceNotFoundException("Claim not found with id: " + claimId));
        FraudAnalysis analysis = fraudAnalysisRepository.findByClaimId(claimId)
                .orElseThrow(() -> new ResourceNotFoundException("Fraud analysis not found for claim id: " + claimId));
        return claimMapper.toFraudAnalysisResponse(analysis, claim.getClaimReferenceNumber());
    }

    @Transactional(readOnly = true)
    public List<ClaimResponse> getHighRiskClaims() {
        List<FraudAnalysis> highRiskAnalyses = fraudAnalysisRepository.findHighRiskAnalyses();
        List<Long> claimIds = highRiskAnalyses.stream().map(FraudAnalysis::getClaimId).collect(Collectors.toList());
        if (claimIds.isEmpty()) return new ArrayList<>();

        List<Claim> claims = claimRepository.findAllById(claimIds);
        return claims.stream()
                .map(claim -> {
                    FraudAnalysis analysis = highRiskAnalyses.stream()
                            .filter(fa -> fa.getClaimId().equals(claim.getId()))
                            .findFirst().orElse(null);
                    return claimMapper.toClaimResponse(claim, analysis);
                })
                .collect(Collectors.toList());
    }

    private void validatePolicyClaimTypeCompatibility(PolicyType policyType, ClaimType claimType) {
        if (policyType == PolicyType.HEALTH) {
            if (claimType == ClaimType.VEHICLE_THEFT || claimType == ClaimType.PROPERTY_DAMAGE) {
                throw new BusinessValidationException(String.format("Claim type '%s' is incompatible with HEALTH policy", claimType));
            }
        } else if (policyType == PolicyType.AUTO) {
            if (claimType == ClaimType.MEDICAL || claimType == ClaimType.NATURAL_DISASTER) {
                throw new BusinessValidationException(String.format("Claim type '%s' is incompatible with AUTO policy", claimType));
            }
        }
    }

    private void validateConditionalFields(ClaimSubmissionRequest request, Policy policy) {
        List<FieldErrorDto> errors = new ArrayList<>();

        // Auto Policy requirements
        if (request.getPolicyType() == PolicyType.AUTO) {
            if (request.getDriverLicense() == null || request.getDriverLicense().trim().isEmpty()) {
                errors.add(new FieldErrorDto("driverLicense", "Driver license is mandatory for AUTO policies"));
            }
            if (request.getVehicleRegistration() == null || request.getVehicleRegistration().trim().isEmpty()) {
                errors.add(new FieldErrorDto("vehicleRegistration", "Vehicle registration number is mandatory for AUTO policies"));
            }
        }

        // Third Party requirements
        if (Boolean.TRUE.equals(request.getThirdPartyInvolved())) {
            if (request.getThirdPartyName() == null || request.getThirdPartyName().trim().isEmpty()) {
                errors.add(new FieldErrorDto("thirdPartyName", "Third party name is mandatory when third party is involved"));
            }
            if (request.getThirdPartyContact() == null || request.getThirdPartyContact().trim().isEmpty()) {
                errors.add(new FieldErrorDto("thirdPartyContact", "Third party contact is mandatory when third party is involved"));
            }
            if (!Boolean.TRUE.equals(request.getPoliceReportFiled())) {
                errors.add(new FieldErrorDto("policeReportFiled", "Police report is mandatory when a third party is involved"));
            }
        }

        // Police Report requirements
        if (Boolean.TRUE.equals(request.getPoliceReportFiled())) {
            if (request.getPoliceReportNumber() == null || request.getPoliceReportNumber().trim().length() < 5) {
                errors.add(new FieldErrorDto("policeReportNumber", "Police report number must be 5-20 characters"));
            }
            if (request.getPoliceStationName() == null || request.getPoliceStationName().trim().length() < 3) {
                errors.add(new FieldErrorDto("policeStationName", "Police station name must be at least 3 characters"));
            }
        }

        // Injury requirements
        if (Boolean.TRUE.equals(request.getInjuriesOrDeaths())) {
            if (request.getInjuredPersonName() == null || request.getInjuredPersonName().trim().isEmpty()) {
                errors.add(new FieldErrorDto("injuredPersonName", "Injured person name is required when injuries/deaths are reported"));
            }
            if (request.getInjuryDeathType() == null || request.getInjuryDeathType().trim().isEmpty()) {
                errors.add(new FieldErrorDto("injuryDeathType", "Injury/death type description is required"));
            }
        }

        // Phone repeating digits check
        if (request.getContactPhone() != null && isRepeatedDigits(request.getContactPhone())) {
            errors.add(new FieldErrorDto("contactPhone", "Contact phone cannot consist of repeated dummy digits"));
        }

        if (!errors.isEmpty()) {
            throw new BusinessValidationException("Validation failed for conditional fields", errors);
        }
    }

    private boolean isRepeatedDigits(String phone) {
        String digits = phone.replaceAll("\\D", "");
        if (digits.length() < 10) return false;
        char first = digits.charAt(0);
        for (int i = 1; i < digits.length(); i++) {
            if (digits.charAt(i) != first) return false;
        }
        return true;
    }

    private void saveClaimDocuments(Claim claim, ClaimSubmissionRequest request) {
        if (Boolean.TRUE.equals(request.getPoliceReportFiled()) && request.getPoliceReportNumber() != null) {
            claimDocumentRepository.save(ClaimDocument.builder()
                    .claimId(claim.getId())
                    .documentType("POLICE_REPORT")
                    .documentReference(request.getPoliceReportNumber())
                    .available(true)
                    .build());
        }
        if (request.getDriverLicense() != null && !request.getDriverLicense().trim().isEmpty()) {
            claimDocumentRepository.save(ClaimDocument.builder()
                    .claimId(claim.getId())
                    .documentType("DRIVER_LICENSE")
                    .documentReference(request.getDriverLicense())
                    .available(true)
                    .build());
        }
        if (Boolean.TRUE.equals(request.getMedicalDocumentsAvailable())) {
            claimDocumentRepository.save(ClaimDocument.builder()
                    .claimId(claim.getId())
                    .documentType("MEDICAL_BILL")
                    .documentReference("DOC-MED-" + claim.getClaimReferenceNumber())
                    .available(true)
                    .build());
        }
    }
}
