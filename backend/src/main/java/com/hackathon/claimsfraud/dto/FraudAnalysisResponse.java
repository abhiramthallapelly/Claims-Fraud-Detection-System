package com.hackathon.claimsfraud.dto;

import com.hackathon.claimsfraud.entity.RiskLevel;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FraudAnalysisResponse {
    private Long id;
    private Long claimId;
    private String claimReferenceNumber;
    private Integer fraudScore;
    private RiskLevel riskLevel;
    private String analysisStatus;
    private String overallReason;
    private String recommendedAction;
    private LocalDateTime analyzedAt;
    private List<FraudRuleResultDto> ruleResults;
    private List<String> triggeredRules;
    private List<String> reasons;
    private List<String> recommendedActions;
    private Boolean alertSent;
}
