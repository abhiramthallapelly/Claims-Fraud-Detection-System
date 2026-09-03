package com.hackathon.claimsfraud.repository;

import com.hackathon.claimsfraud.entity.FraudRuleResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FraudRuleResultRepository extends JpaRepository<FraudRuleResult, Long> {
    List<FraudRuleResult> findByFraudAnalysisId(Long fraudAnalysisId);
}
