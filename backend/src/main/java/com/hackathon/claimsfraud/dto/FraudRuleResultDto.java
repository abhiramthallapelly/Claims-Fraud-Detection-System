package com.hackathon.claimsfraud.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FraudRuleResultDto {
    private Long id;
    private String ruleCode;
    private String ruleName;
    private String severity;
    private Double weight;
    private Boolean triggered;
    private String reason;
    private String recommendedAction;
}
