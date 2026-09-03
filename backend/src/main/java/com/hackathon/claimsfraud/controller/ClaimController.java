package com.hackathon.claimsfraud.controller;

import com.hackathon.claimsfraud.dto.ApiResponse;
import com.hackathon.claimsfraud.dto.ClaimResponse;
import com.hackathon.claimsfraud.dto.ClaimSubmissionRequest;
import com.hackathon.claimsfraud.dto.FraudAnalysisResponse;
import com.hackathon.claimsfraud.service.ClaimService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/claims")
@Tag(name = "Claims API", description = "Endpoints for insurance claim submission, tracking, and fraud analysis")
public class ClaimController {

    private final ClaimService claimService;

    public ClaimController(ClaimService claimService) {
        this.claimService = claimService;
    }

    @PostMapping
    @Operation(summary = "Submit new insurance claim", description = "Submits a claim, executes real-time fraud rule engine, calculates score, and sends alert if score > 75")
    public ResponseEntity<ApiResponse<ClaimResponse>> submitClaim(@Valid @RequestBody ClaimSubmissionRequest request) {
        ClaimResponse response = claimService.submitClaim(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Claim submitted successfully"));
    }

    @GetMapping
    @Operation(summary = "Get all insurance claims", description = "Retrieves complete list of insurance claims with associated fraud analysis")
    public ResponseEntity<ApiResponse<List<ClaimResponse>>> getAllClaims() {
        List<ClaimResponse> claims = claimService.getAllClaims();
        return ResponseEntity.ok(ApiResponse.success(claims, "Fetched all claims successfully"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get claim by ID", description = "Retrieves claim details by database ID")
    public ResponseEntity<ApiResponse<ClaimResponse>> getClaimById(@PathVariable Long id) {
        ClaimResponse claim = claimService.getClaimById(id);
        return ResponseEntity.ok(ApiResponse.success(claim, "Fetched claim details successfully"));
    }

    @GetMapping("/reference/{claimReferenceNumber}")
    @Operation(summary = "Get claim by Reference Number", description = "Finds claim details using unique reference number CLM-YYYYMMDD-XXXXXX")
    public ResponseEntity<ApiResponse<ClaimResponse>> getClaimByReferenceNumber(@PathVariable String claimReferenceNumber) {
        ClaimResponse claim = claimService.getClaimByReferenceNumber(claimReferenceNumber);
        return ResponseEntity.ok(ApiResponse.success(claim, "Fetched claim by reference successfully"));
    }

    @GetMapping("/{id}/fraud-analysis")
    @Operation(summary = "Get fraud analysis for claim", description = "Retrieves detailed fraud score, rule evaluations, and recommendations for a claim")
    public ResponseEntity<ApiResponse<FraudAnalysisResponse>> getFraudAnalysisByClaimId(@PathVariable Long id) {
        FraudAnalysisResponse analysis = claimService.getFraudAnalysisByClaimId(id);
        return ResponseEntity.ok(ApiResponse.success(analysis, "Fetched fraud analysis successfully"));
    }
}
