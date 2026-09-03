package com.hackathon.claimsfraud.controller;

import com.hackathon.claimsfraud.dto.ApiResponse;
import com.hackathon.claimsfraud.dto.FraudRuleConfigDto;
import com.hackathon.claimsfraud.fraud.FraudDetectionEngine;
import com.hackathon.claimsfraud.fraud.FraudRuleConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/fraud-rules")
@Tag(name = "Fraud Rules API", description = "Endpoints for viewing active fraud detection rules and configuration weights")
public class FraudRuleController {

    private final FraudDetectionEngine fraudEngine;

    public FraudRuleController(FraudDetectionEngine fraudEngine) {
        this.fraudEngine = fraudEngine;
    }

    @GetMapping
    @Operation(summary = "Get configured fraud rules", description = "Retrieves all configured fraud rules loaded from JSON configuration file")
    public ResponseEntity<ApiResponse<List<FraudRuleConfigDto>>> getFraudRules() {
        List<FraudRuleConfig> rules = fraudEngine.getRuleConfigurations();
        List<FraudRuleConfigDto> dtoList = rules.stream()
                .map(r -> FraudRuleConfigDto.builder()
                        .code(r.getCode())
                        .name(r.getName())
                        .severity(r.getSeverity())
                        .weight(r.getWeight())
                        .action(r.getAction())
                        .description(r.getDescription())
                        .enabled(r.getEnabled())
                        .build())
                .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success(dtoList, "Configured fraud rules fetched successfully"));
    }
}
