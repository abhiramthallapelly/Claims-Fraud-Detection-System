package com.hackathon.claimsfraud.dto;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardSummaryResponse {
    private long totalClaims;
    private long highRiskClaims;
    private long mediumRiskClaims;
    private long lowRiskClaims;
    private long pendingInvestigations;
    private List<ClaimResponse> recentClaims;
    private List<ClaimResponse> highRiskClaimsList;
}
