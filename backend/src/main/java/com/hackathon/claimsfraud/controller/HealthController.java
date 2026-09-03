package com.hackathon.claimsfraud.controller;

import com.hackathon.claimsfraud.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
@Tag(name = "Health Check API", description = "Application health status check endpoint")
public class HealthController {

    @GetMapping
    @Operation(summary = "Check application health", description = "Returns operational status and backend application metadata")
    public ResponseEntity<ApiResponse<Map<String, Object>>> checkHealth() {
        Map<String, Object> statusMap = new HashMap<>();
        statusMap.put("status", "UP");
        statusMap.put("service", "Claims Fraud Detection API");
        statusMap.put("version", "1.0.0");
        statusMap.put("timestamp", System.currentTimeMillis());
        return ResponseEntity.ok(ApiResponse.success(statusMap, "Claims Fraud Detection System backend is operational"));
    }
}
