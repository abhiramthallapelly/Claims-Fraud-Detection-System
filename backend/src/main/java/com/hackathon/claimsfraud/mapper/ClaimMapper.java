package com.hackathon.claimsfraud.mapper;

import com.hackathon.claimsfraud.dto.*;
import com.hackathon.claimsfraud.entity.Claim;
import com.hackathon.claimsfraud.entity.FraudAnalysis;
import com.hackathon.claimsfraud.entity.FraudRuleResult;
import com.hackathon.claimsfraud.entity.Policy;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ClaimMapper {

    public Claim toEntity(ClaimSubmissionRequest request, String referenceNumber) {
        LocalTime parsedTime = null;
        if (request.getIncidentTime() != null && !request.getIncidentTime().trim().isEmpty()) {
            try {
                String timeStr = request.getIncidentTime().trim();
                if (timeStr.length() == 5) {
                    parsedTime = LocalTime.parse(timeStr, DateTimeFormatter.ofPattern("HH:mm"));
                } else {
                    parsedTime = LocalTime.parse(timeStr);
                }
            } catch (Exception ignored) {}
        }

        return Claim.builder()
                .claimReferenceNumber(referenceNumber)
                .policyNumber(request.getPolicyNumber())
                .policyType(request.getPolicyType())
                .claimType(request.getClaimType())
                .incidentDate(request.getIncidentDate())
                .incidentTime(parsedTime)
                .incidentLocation(request.getIncidentLocation())
                .incidentDescription(request.getIncidentDescription())
                .thirdPartyInvolved(request.getThirdPartyInvolved())
                .thirdPartyName(request.getThirdPartyName())
                .thirdPartyContact(request.getThirdPartyContact())
                .policeReportFiled(request.getPoliceReportFiled())
                .policeReportNumber(request.getPoliceReportNumber())
                .policeStationName(request.getPoliceStationName())
                .injuriesOrDeaths(request.getInjuriesOrDeaths())
                .injuredPersonName(request.getInjuredPersonName())
                .injuryDeathType(request.getInjuryDeathType())
                .injuredPersonAge(request.getInjuredPersonAge())
                .claimantIsPolicyHolder(request.getClaimantIsPolicyHolder())
                .claimantName(request.getClaimantName())
                .relationship(request.getRelationship())
                .contactPhone(request.getContactPhone())
                .contactEmail(request.getContactEmail())
                .claimAmount(request.getClaimAmount())
                .driverLicense(request.getDriverLicense())
                .vehicleRegistration(request.getVehicleRegistration())
                .medicalDocumentsAvailable(request.getMedicalDocumentsAvailable())
                .declarationAccepted(request.getDeclarationAccepted())
                .consentAccepted(request.getConsentAccepted())
                .digitalSignatureOrOtp(request.getDigitalSignatureOrOtp())
                .build();
    }

    public ClaimResponse toClaimResponse(Claim claim, FraudAnalysis analysis) {
        if (claim == null) return null;

        FraudAnalysisResponse analysisResponse = analysis != null ? toFraudAnalysisResponse(analysis, claim.getClaimReferenceNumber()) : null;

        return ClaimResponse.builder()
                .id(claim.getId())
                .claimReferenceNumber(claim.getClaimReferenceNumber())
                .policyNumber(claim.getPolicyNumber())
                .policyType(claim.getPolicyType())
                .claimType(claim.getClaimType())
                .incidentDate(claim.getIncidentDate())
                .incidentTime(claim.getIncidentTime())
                .incidentLocation(claim.getIncidentLocation())
                .incidentDescription(claim.getIncidentDescription())
                .thirdPartyInvolved(claim.getThirdPartyInvolved())
                .thirdPartyName(claim.getThirdPartyName())
                .thirdPartyContact(claim.getThirdPartyContact())
                .policeReportFiled(claim.getPoliceReportFiled())
                .policeReportNumber(claim.getPoliceReportNumber())
                .policeStationName(claim.getPoliceStationName())
                .injuriesOrDeaths(claim.getInjuriesOrDeaths())
                .injuredPersonName(claim.getInjuredPersonName())
                .injuryDeathType(claim.getInjuryDeathType())
                .injuredPersonAge(claim.getInjuredPersonAge())
                .claimantIsPolicyHolder(claim.getClaimantIsPolicyHolder())
                .claimantName(claim.getClaimantName())
                .relationship(claim.getRelationship())
                .contactPhone(claim.getContactPhone())
                .contactEmail(claim.getContactEmail())
                .claimAmount(claim.getClaimAmount())
                .driverLicense(claim.getDriverLicense())
                .vehicleRegistration(claim.getVehicleRegistration())
                .medicalDocumentsAvailable(claim.getMedicalDocumentsAvailable())
                .declarationAccepted(claim.getDeclarationAccepted())
                .consentAccepted(claim.getConsentAccepted())
                .digitalSignatureOrOtp(claim.getDigitalSignatureOrOtp())
                .status(claim.getStatus())
                .createdAt(claim.getCreatedAt())
                .updatedAt(claim.getUpdatedAt())
                .fraudAnalysis(analysisResponse)
                .build();
    }

    public FraudAnalysisResponse toFraudAnalysisResponse(FraudAnalysis analysis, String claimReferenceNumber) {
        if (analysis == null) return null;

        List<FraudRuleResultDto> ruleResultDtos = analysis.getRuleResults() != null
                ? analysis.getRuleResults().stream().map(this::toFraudRuleResultDto).collect(Collectors.toList())
                : Collections.emptyList();

        List<String> triggeredRules = new ArrayList<>();
        List<String> reasons = new ArrayList<>();
        List<String> recommendedActions = new ArrayList<>();

        if (analysis.getRuleResults() != null) {
            for (FraudRuleResult r : analysis.getRuleResults()) {
                if (Boolean.TRUE.equals(r.getTriggered())) {
                    triggeredRules.add(r.getRuleCode() + " - " + r.getRuleName());
                    if (r.getReason() != null) reasons.add(r.getReason());
                    if (r.getRecommendedAction() != null && !recommendedActions.contains(r.getRecommendedAction())) {
                        recommendedActions.add(r.getRecommendedAction());
                    }
                }
            }
        }

        return FraudAnalysisResponse.builder()
                .id(analysis.getId())
                .claimId(analysis.getClaimId())
                .claimReferenceNumber(claimReferenceNumber)
                .fraudScore(analysis.getFraudScore())
                .riskLevel(analysis.getRiskLevel())
                .analysisStatus(analysis.getAnalysisStatus())
                .overallReason(analysis.getOverallReason())
                .recommendedAction(analysis.getRecommendedAction())
                .analyzedAt(analysis.getAnalyzedAt())
                .ruleResults(ruleResultDtos)
                .triggeredRules(triggeredRules)
                .reasons(reasons)
                .recommendedActions(recommendedActions)
                .alertSent(analysis.getFraudScore() != null && analysis.getFraudScore() > 75)
                .build();
    }

    public FraudRuleResultDto toFraudRuleResultDto(FraudRuleResult result) {
        if (result == null) return null;
        return FraudRuleResultDto.builder()
                .id(result.getId())
                .ruleCode(result.getRuleCode())
                .ruleName(result.getRuleName())
                .severity(result.getSeverity())
                .weight(result.getWeight())
                .triggered(result.getTriggered())
                .reason(result.getReason())
                .recommendedAction(result.getRecommendedAction())
                .build();
    }

    public PolicyResponse toPolicyResponse(Policy policy) {
        if (policy == null) return null;
        return PolicyResponse.builder()
                .id(policy.getId())
                .policyNumber(policy.getPolicyNumber())
                .policyType(policy.getPolicyType())
                .policyHolderName(policy.getPolicyHolderName())
                .policyHolderPhone(policy.getPolicyHolderPhone())
                .policyHolderEmail(policy.getPolicyHolderEmail())
                .startDate(policy.getStartDate())
                .endDate(policy.getEndDate())
                .sumInsured(policy.getSumInsured())
                .status(policy.getStatus())
                .vehicleRegistrationNumber(policy.getVehicleRegistrationNumber())
                .driverLicenseNumber(policy.getDriverLicenseNumber())
                .createdAt(policy.getCreatedAt())
                .updatedAt(policy.getUpdatedAt())
                .build();
    }
}
