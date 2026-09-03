# Claims Fraud Detection System — Fraud Rules Specification

The fraud engine evaluates 8 rules defined in `src/main/resources/fraud-rules.json`.

| Rule Code | Rule Name | Severity | Weight | Score Impact | Action | Condition Summary |
|-----------|-----------|----------|--------|--------------|--------|-------------------|
| **FD001** | Duplicate Claims | HIGH | 0.90 | +90 | Manual review | Same policy number with incident date within 15 days and matching claim type. |
| **FD002** | Stolen Vehicle Recently Insured | MEDIUM | 0.70 | +70 | Investigation | Vehicle theft claim submitted within 30 days of policy start date. |
| **FD003** | Unusual Claim Time | LOW | 0.40 | +40 | Review | Incident reported between 00:00 and 04:00 hours. |
| **FD004** | Frequent Claims | MEDIUM | 0.60 | +60 | Pattern analysis | More than 3 claims filed under the policy in the past 12 months. |
| **FD005** | Delayed Claim Filing | MEDIUM | 0.65 | +65 | Delay investigation | More than 60 days elapsed between incident date and claim submission. |
| **FD006** | Invalid Police Report | HIGH | 0.95 | +95 | Flag for fraud | Police report number could not be verified in law enforcement database (starts with 'VALID' in demo). |
| **FD007** | High Claim Amount vs Sum Insured | HIGH | 0.88 | +88 | Financial review | Claim amount > 90% of policy sum insured while policy is < 90 days old. |
| **FD008** | Inconsistent Claimant Info | MEDIUM | 0.70 | +70 | Identity verification | Claimant is not primary policyholder and details differ. |

## Score Aggregation & Risk Thresholds
- **Formula**: `sum(weight * 100)` capped at 100.
- **Risk Level**:
  - `0 - 49`: **LOW**
  - `50 - 74`: **MEDIUM**
  - `75 - 100`: **HIGH** (Triggers automated investigator email alert)
