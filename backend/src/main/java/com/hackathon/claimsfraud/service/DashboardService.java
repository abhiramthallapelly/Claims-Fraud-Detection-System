package com.hackathon.claimsfraud.service;

import com.hackathon.claimsfraud.dto.ClaimResponse;
import com.hackathon.claimsfraud.dto.DashboardSummaryResponse;
import com.hackathon.claimsfraud.entity.Claim;
import com.hackathon.claimsfraud.entity.ClaimStatus;
import com.hackathon.claimsfraud.entity.FraudAnalysis;
import com.hackathon.claimsfraud.entity.RiskLevel;
import com.hackathon.claimsfraud.mapper.ClaimMapper;
import com.hackathon.claimsfraud.repository.ClaimRepository;
import com.hackathon.claimsfraud.repository.FraudAnalysisRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private static final Logger log = LoggerFactory.getLogger(DashboardService.class);

    private final ClaimRepository claimRepository;
    private final FraudAnalysisRepository fraudAnalysisRepository;
    private final ClaimMapper claimMapper;

    public DashboardService(ClaimRepository claimRepository,
                            FraudAnalysisRepository fraudAnalysisRepository,
                            ClaimMapper claimMapper) {
        this.claimRepository = claimRepository;
        this.fraudAnalysisRepository = fraudAnalysisRepository;
        this.claimMapper = claimMapper;
    }

    @Transactional(readOnly = true)
    public DashboardSummaryResponse getDashboardSummary() {
        log.info("Generating dashboard summary analytics");

        long totalClaims = claimRepository.count();
        long highRisk = fraudAnalysisRepository.countByRiskLevel(RiskLevel.HIGH);
        long mediumRisk = fraudAnalysisRepository.countByRiskLevel(RiskLevel.MEDIUM);
        long lowRisk = fraudAnalysisRepository.countByRiskLevel(RiskLevel.LOW);

        long pendingInvestigations = claimRepository.findByStatus(ClaimStatus.FLAGGED).size() +
                claimRepository.findByStatus(ClaimStatus.IN_REVIEW).size();

        List<Claim> recent = claimRepository.findTop10ByOrderByCreatedAtDesc();
        List<ClaimResponse> recentResponses = recent.stream()
                .map(c -> {
                    FraudAnalysis fa = fraudAnalysisRepository.findByClaimId(c.getId()).orElse(null);
                    return claimMapper.toClaimResponse(c, fa);
                })
                .collect(Collectors.toList());

        List<FraudAnalysis> highRiskAnalyses = fraudAnalysisRepository.findHighRiskAnalyses();
        List<Long> highRiskClaimIds = highRiskAnalyses.stream().map(FraudAnalysis::getClaimId).collect(Collectors.toList());

        List<ClaimResponse> highRiskClaimResponses = claimRepository.findAllById(highRiskClaimIds).stream()
                .map(c -> {
                    FraudAnalysis fa = highRiskAnalyses.stream()
                            .filter(analysis -> analysis.getClaimId().equals(c.getId()))
                            .findFirst().orElse(null);
                    return claimMapper.toClaimResponse(c, fa);
                })
                .collect(Collectors.toList());

        return DashboardSummaryResponse.builder()
                .totalClaims(totalClaims)
                .highRiskClaims(highRisk)
                .mediumRiskClaims(mediumRisk)
                .lowRiskClaims(lowRisk)
                .pendingInvestigations(pendingInvestigations)
                .recentClaims(recentResponses)
                .highRiskClaimsList(highRiskClaimResponses)
                .build();
    }
}
