package com.hackathon.claimsfraud.repository;

import com.hackathon.claimsfraud.entity.Claim;
import com.hackathon.claimsfraud.entity.ClaimStatus;
import com.hackathon.claimsfraud.entity.ClaimType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ClaimRepository extends JpaRepository<Claim, Long> {

    Optional<Claim> findByClaimReferenceNumber(String claimReferenceNumber);

    List<Claim> findByPolicyNumber(String policyNumber);

    List<Claim> findByStatus(ClaimStatus status);

    @Query("SELECT c FROM Claim c WHERE c.policyNumber = :policyNumber AND c.incidentDate = :incidentDate AND c.status != 'REJECTED'")
    List<Claim> findActiveClaimsForSameIncident(@Param("policyNumber") String policyNumber, @Param("incidentDate") LocalDate incidentDate);

    @Query("SELECT c FROM Claim c WHERE c.policyNumber = :policyNumber AND c.claimType = :claimType AND c.incidentDate BETWEEN :startDate AND :endDate")
    List<Claim> findDuplicateClaims(
            @Param("policyNumber") String policyNumber,
            @Param("claimType") ClaimType claimType,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    @Query("SELECT COUNT(c) FROM Claim c WHERE c.policyNumber = :policyNumber AND c.createdAt >= :since")
    long countClaimsForPolicySince(@Param("policyNumber") String policyNumber, @Param("since") LocalDateTime since);

    List<Claim> findTop10ByOrderByCreatedAtDesc();
}
