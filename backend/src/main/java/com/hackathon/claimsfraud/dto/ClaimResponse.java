package com.hackathon.claimsfraud.dto;

import com.hackathon.claimsfraud.entity.ClaimStatus;
import com.hackathon.claimsfraud.entity.ClaimType;
import com.hackathon.claimsfraud.entity.PolicyType;
import com.hackathon.claimsfraud.entity.RelationshipType;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClaimResponse {

    private Long id;
    private String claimReferenceNumber;
    private String policyNumber;
    private PolicyType policyType;
    private ClaimType claimType;
    private LocalDate incidentDate;
    private LocalTime incidentTime;
    private String incidentLocation;
    private String incidentDescription;
    private Boolean thirdPartyInvolved;
    private String thirdPartyName;
    private String thirdPartyContact;
    private Boolean policeReportFiled;
    private String policeReportNumber;
    private String policeStationName;
    private Boolean injuriesOrDeaths;
    private String injuredPersonName;
    private String injuryDeathType;
    private Integer injuredPersonAge;
    private Boolean claimantIsPolicyHolder;
    private String claimantName;
    private RelationshipType relationship;
    private String contactPhone;
    private String contactEmail;
    private BigDecimal claimAmount;
    private String driverLicense;
    private String vehicleRegistration;
    private Boolean medicalDocumentsAvailable;
    private Boolean declarationAccepted;
    private Boolean consentAccepted;
    private String digitalSignatureOrOtp;
    private ClaimStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Fraud analysis summary attached for UI convenience
    private FraudAnalysisResponse fraudAnalysis;
}
