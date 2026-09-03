package com.hackathon.claimsfraud.repository;

import com.hackathon.claimsfraud.entity.FraudAnalysis;
import com.hackathon.claimsfraud.entity.RiskLevel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FraudAnalysisRepository extends JpaRepository<FraudAnalysis, Long> {
    Optional<FraudAnalysis> findByClaimId(Long claimId);

    List<FraudAnalysis> findByRiskLevel(RiskLevel riskLevel);

    long countByRiskLevel(RiskLevel riskLevel);

    @Query("SELECT fa FROM FraudAnalysis fa WHERE fa.riskLevel = 'HIGH' ORDER BY fa.analyzedAt DESC")
    List<FraudAnalysis> findHighRiskAnalyses();

    @Query("SELECT fa FROM FraudAnalysis fa WHERE fa.claimId IN :claimIds")
    List<FraudAnalysis> findByClaimIdIn(@Param("claimIds") List<Long> claimIds);
}
