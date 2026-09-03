package com.hackathon.claimsfraud.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "fraud_analyses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FraudAnalysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "claim_id", nullable = false)
    private Long claimId;

    @Column(name = "fraud_score", nullable = false)
    private Integer fraudScore;

    @Enumerated(EnumType.STRING)
    @Column(name = "risk_level", nullable = false, length = 20)
    private RiskLevel riskLevel;

    @Column(name = "analysis_status", nullable = false, length = 30)
    private String analysisStatus;

    @Column(name = "overall_reason", length = 1000)
    private String overallReason;

    @Column(name = "recommended_action", length = 500)
    private String recommendedAction;

    @Column(name = "analyzed_at", nullable = false)
    private LocalDateTime analyzedAt;

    @OneToMany(mappedBy = "fraudAnalysis", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @Builder.Default
    private List<FraudRuleResult> ruleResults = new ArrayList<>();

    public void addRuleResult(FraudRuleResult result) {
        ruleResults.add(result);
        result.setFraudAnalysis(this);
    }

    @PrePersist
    protected void onCreate() {
        if (this.analyzedAt == null) {
            this.analyzedAt = LocalDateTime.now();
        }
        if (this.analysisStatus == null) {
            this.analysisStatus = "COMPLETED";
        }
    }
}
