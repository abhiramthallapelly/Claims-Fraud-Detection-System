package com.hackathon.claimsfraud.fraud;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FraudRuleConfig {
    private String code;
    private String name;
    private String severity;
    private Double weight;
    private String action;
    private String description;
    private Boolean enabled;
}
