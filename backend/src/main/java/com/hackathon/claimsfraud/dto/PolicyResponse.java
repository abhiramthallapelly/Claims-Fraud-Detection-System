package com.hackathon.claimsfraud.dto;

import com.hackathon.claimsfraud.entity.PolicyType;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PolicyResponse {
    private Long id;
    private String policyNumber;
    private PolicyType policyType;
    private String policyHolderName;
    private String policyHolderPhone;
    private String policyHolderEmail;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal sumInsured;
    private String status;
    private String vehicleRegistrationNumber;
    private String driverLicenseNumber;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
