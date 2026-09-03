package com.hackathon.claimsfraud.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FraudRuleConfigDto {
    private String code;
    private String name;
    private String severity;
    private Double weight;
    private String action;
    private String description;
    private Boolean enabled;
}
