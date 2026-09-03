package com.hackathon.claimsfraud.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "claims")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Claim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "claim_reference_number", nullable = false, unique = true, length = 50)
    private String claimReferenceNumber;

    @Column(name = "policy_number", nullable = false, length = 50)
    private String policyNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "policy_type", nullable = false, length = 20)
    private PolicyType policyType;

    @Enumerated(EnumType.STRING)
    @Column(name = "claim_type", nullable = false, length = 30)
    private ClaimType claimType;

    @Column(name = "incident_date", nullable = false)
    private LocalDate incidentDate;

    @Column(name = "incident_time")
    private LocalTime incidentTime;

    @Column(name = "incident_location", nullable = false, length = 200)
    private String incidentLocation;

    @Column(name = "incident_description", nullable = false, length = 1000)
    private String incidentDescription;

    @Column(name = "third_party_involved", nullable = false)
    private Boolean thirdPartyInvolved;

    @Column(name = "third_party_name", length = 100)
    private String thirdPartyName;

    @Column(name = "third_party_contact", length = 50)
    private String thirdPartyContact;

    @Column(name = "police_report_filed", nullable = false)
    private Boolean policeReportFiled;

    @Column(name = "police_report_number", length = 50)
    private String policeReportNumber;

    @Column(name = "police_station_name", length = 100)
    private String policeStationName;

    @Column(name = "injuries_or_deaths", nullable = false)
    private Boolean injuriesOrDeaths;

    @Column(name = "injured_person_name", length = 100)
    private String injuredPersonName;

    @Column(name = "injury_death_type", length = 100)
    private String injuryDeathType;

    @Column(name = "injured_person_age")
    private Integer injuredPersonAge;

    @Column(name = "claimant_is_policyholder", nullable = false)
    private Boolean claimantIsPolicyHolder;

    @Column(name = "claimant_name", nullable = false, length = 100)
    private String claimantName;

    @Enumerated(EnumType.STRING)
    @Column(name = "relationship", nullable = false, length = 20)
    private RelationshipType relationship;

    @Column(name = "contact_phone", nullable = false, length = 20)
    private String contactPhone;

    @Column(name = "contact_email", nullable = false, length = 100)
    private String contactEmail;

    @Column(name = "claim_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal claimAmount;

    @Column(name = "driver_license", length = 50)
    private String driverLicense;

    @Column(name = "vehicle_registration", length = 50)
    private String vehicleRegistration;

    @Column(name = "medical_documents_available")
    private Boolean medicalDocumentsAvailable;

    @Column(name = "declaration_accepted", nullable = false)
    private Boolean declarationAccepted;

    @Column(name = "consent_accepted", nullable = false)
    private Boolean consentAccepted;

    @Column(name = "digital_signature_or_otp", length = 100)
    private String digitalSignatureOrOtp;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private ClaimStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        if (this.status == null) {
            this.status = ClaimStatus.SUBMITTED;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
