package com.hackathon.claimsfraud.controller;

import com.hackathon.claimsfraud.dto.ApiResponse;
import com.hackathon.claimsfraud.dto.PolicyResponse;
import com.hackathon.claimsfraud.service.PolicyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/policies")
@Tag(name = "Policies API", description = "Endpoints for retrieving active insurance policies")
public class PolicyController {

    private final PolicyService policyService;

    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }

    @GetMapping
    @Operation(summary = "Get all insurance policies", description = "Retrieves all seeded policies available for claims submission")
    public ResponseEntity<ApiResponse<List<PolicyResponse>>> getAllPolicies() {
        List<PolicyResponse> policies = policyService.getAllPolicies();
        return ResponseEntity.ok(ApiResponse.success(policies, "Fetched all policies successfully"));
    }

    @GetMapping("/{policyNumber}")
    @Operation(summary = "Get policy details by policy number", description = "Retrieves specific policy information by unique policy number")
    public ResponseEntity<ApiResponse<PolicyResponse>> getPolicyByNumber(@PathVariable String policyNumber) {
        PolicyResponse policy = policyService.getPolicyByNumber(policyNumber);
        return ResponseEntity.ok(ApiResponse.success(policy, "Fetched policy details successfully"));
    }
}
