package com.hackathon.claimsfraud.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "fraud_rule_results")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FraudRuleResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fraud_analysis_id", nullable = false)
    @JsonIgnore
    private FraudAnalysis fraudAnalysis;

    @Column(name = "rule_code", nullable = false, length = 20)
    private String ruleCode;

    @Column(name = "rule_name", nullable = false, length = 100)
    private String ruleName;

    @Column(name = "severity", nullable = false, length = 20)
    private String severity;

    @Column(name = "weight", nullable = false)
    private Double weight;

    @Column(name = "triggered", nullable = false)
    private Boolean triggered;

    @Column(name = "reason", length = 500)
    private String reason;

    @Column(name = "recommended_action", length = 200)
    private String recommendedAction;
}
