package com.hackathon.claimsfraud.controller;

import com.hackathon.claimsfraud.dto.ApiResponse;
import com.hackathon.claimsfraud.dto.ClaimResponse;
import com.hackathon.claimsfraud.dto.DashboardSummaryResponse;
import com.hackathon.claimsfraud.service.ClaimService;
import com.hackathon.claimsfraud.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "Dashboard & Investigations API", description = "Endpoints for investigator dashboard summary metrics and high-risk claim queues")
public class DashboardController {

    private final DashboardService dashboardService;
    private final ClaimService claimService;

    public DashboardController(DashboardService dashboardService, ClaimService claimService) {
        this.dashboardService = dashboardService;
        this.claimService = claimService;
    }

    @GetMapping("/dashboard/summary")
    @Operation(summary = "Get Dashboard Summary Metrics", description = "Returns total claims, risk level breakdowns, and recent claim lists for investigator dashboard")
    public ResponseEntity<ApiResponse<DashboardSummaryResponse>> getDashboardSummary() {
        DashboardSummaryResponse summary = dashboardService.getDashboardSummary();
        return ResponseEntity.ok(ApiResponse.success(summary, "Dashboard summary retrieved successfully"));
    }

    @GetMapping("/investigations/high-risk")
    @Operation(summary = "Get High Risk Claims Queue", description = "Retrieves queue of high-risk claims flagged for manual investigation")
    public ResponseEntity<ApiResponse<List<ClaimResponse>>> getHighRiskClaims() {
        List<ClaimResponse> highRiskClaims = claimService.getHighRiskClaims();
        return ResponseEntity.ok(ApiResponse.success(highRiskClaims, "High risk claims queue retrieved successfully"));
    }
}
