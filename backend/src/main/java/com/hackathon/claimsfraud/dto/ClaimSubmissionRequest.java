package com.hackathon.claimsfraud.dto;

import com.hackathon.claimsfraud.entity.ClaimType;
import com.hackathon.claimsfraud.entity.PolicyType;
import com.hackathon.claimsfraud.entity.RelationshipType;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClaimSubmissionRequest {

    @NotBlank(message = "Policy number is required")
    @Pattern(regexp = "^[A-Za-z0-9-]{10,15}$", message = "Policy number must be 10-15 alphanumeric characters")
    private String policyNumber;

    @NotNull(message = "Policy type is required")
    private PolicyType policyType;

    @NotNull(message = "Claim type is required")
    private ClaimType claimType;

    @NotNull(message = "Incident date is required")
    @PastOrPresent(message = "Incident date must be in the past or present")
    private LocalDate incidentDate;

    private String incidentTime; // Format: HH:mm

    @NotBlank(message = "Incident location is required")
    @Size(min = 3, max = 200, message = "Incident location must be between 3 and 200 characters")
    private String incidentLocation;

    @NotBlank(message = "Incident description is required")
    @Size(min = 15, max = 500, message = "Incident description must be between 15 and 500 characters")
    private String incidentDescription;

    @NotNull(message = "Third party involved flag is required")
    private Boolean thirdPartyInvolved;

    private String thirdPartyName;
    private String thirdPartyContact;

    @NotNull(message = "Police report filed flag is required")
    private Boolean policeReportFiled;

    private String policeReportNumber;
    private String policeStationName;

    @NotNull(message = "Injuries or deaths flag is required")
    private Boolean injuriesOrDeaths;

    private String injuredPersonName;
    private String injuryDeathType;
    private Integer injuredPersonAge;

    @NotNull(message = "Claimant is policyholder flag is required")
    private Boolean claimantIsPolicyHolder;

    @NotBlank(message = "Claimant name is required")
    @Size(min = 2, max = 100, message = "Claimant name must be between 2 and 100 characters")
    private String claimantName;

    @NotNull(message = "Relationship type is required")
    private RelationshipType relationship;

    @NotBlank(message = "Contact phone is required")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Contact phone must be a valid 10-digit number starting with 6-9")
    private String contactPhone;

    @NotBlank(message = "Contact email is required")
    @Email(message = "Contact email must be a valid email format")
    private String contactEmail;

    @NotNull(message = "Claim amount is required")
    @DecimalMin(value = "1.00", message = "Claim amount must be greater than zero")
    private BigDecimal claimAmount;

    // AUTO policy specific fields
    private String driverLicense;
    private String vehicleRegistration;

    // Additional MVP fields
    private Boolean medicalDocumentsAvailable;

    @NotNull(message = "Declaration acceptance is mandatory")
    @AssertTrue(message = "Declaration acceptance is mandatory")
    private Boolean declarationAccepted;

    @NotNull(message = "Consent acceptance is mandatory")
    @AssertTrue(message = "Consent acceptance is mandatory")
    private Boolean consentAccepted;

    private String digitalSignatureOrOtp;
}
