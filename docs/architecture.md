# Claims Fraud Detection System — High Level Architecture

## System Overview

The Claims Fraud Detection System is a full-stack enterprise web application built for automated real-time fraud assessment on insurance claim submissions.

```
+-------------------------------------------------------------------------+
|                                                                         |
|                          REACT FRONTEND (Vite)                          |
|    - Multi-section Form with Conditional Fields & Validation           |
|    - Interactive Fraud Score Gauge & Triggered Rules Breakdown          |
|    - Investigator Operations Dashboard & High-Risk Queue               |
|                                                                         |
+------------------------------------+------------------------------------+
                                     |
                                     | REST / JSON APIs
                                     v
+------------------------------------+------------------------------------+
|                                                                         |
|                       SPRING BOOT 3 REST BACKEND                        |
|                                                                         |
|  +------------------------+             +----------------------------+  |
|  | Claim Validation       |             | Configurable Fraud Engine  |  |
|  | - Policy verification  |             | - Rule Evaluator Strategy  |  |
|  | - Incident coverage    |  =======>   | - Dynamic JSON loading     |  |
|  | - Conditional fields   |             | - Weighted Score Calc      |  |
|  | - Active duplicate check|             | - Risk Level Mapping       |  |
|  +------------------------+             +--------------+-------------+  |
|                                                        |                |
|                                                        v                |
|                                             +------------------------+  |
|                                             | Police Verification    |  |
|                                             | Integration (Demo)     |  |
|                                             +------------------------+  |
+------------------------------------+------------------------------------+
                                     |
                                     v
+------------------------------------+------------------------------------+
|                                                                         |
|                      PERSISTENCE & NOTIFICATIONS                        |
|                                                                         |
|  +--------------------------------+     +----------------------------+  |
|  |  Microsoft SQL Server DB       |     | Notification Service       |  |
|  |  - JPA / Hibernate Entities    |     | - Threshold check (> 75)   |  |
|  |  - Claims, Policies, Fraud Logs|     | - MOCK Console / SMTP Mail |  |
|  +--------------------------------+     +----------------------------+  |
|                                                                         |
+-------------------------------------------------------------------------+
```

## Core Layered Architecture

1. **`controller`**: Exposes RESTful JSON API endpoints (`ClaimController`, `DashboardController`, `PolicyController`, `FraudRuleController`, `HealthController`).
2. **`service`**: Implements core business workflows (`ClaimService`, `PolicyService`, `DashboardService`, `PoliceReportVerificationService`).
3. **`fraud`**: Dynamic JSON-driven rule engine (`FraudDetectionEngine`, `FraudRuleLoader`, evaluators `FD001` - `FD008`).
4. **`notification`**: Handles email alert dispatch (`NotificationService`, `EmailNotificationService`).
5. **`repository`**: Spring Data JPA repositories interfacing with SQL Server / H2.
6. **`entity`**: JPA domain model mapping database tables.
7. **`dto`**: Request and response Transfer Objects.
8. **`mapper`**: Maps between JPA Entities and DTOs (`ClaimMapper`).
9. **`exception`**: Centralized exception handling via `@RestControllerAdvice` (`GlobalExceptionHandler`).

## Fraud Score Calculation Formula
For each triggered rule:
$$\text{Rule Score Contribution} = \text{Rule Weight} \times 100$$
$$\text{Fraud Score} = \min\left(100, \sum_{\text{Triggered Rules}} \text{Rule Score Contribution}\right)$$

### Risk Level Thresholds
- **0 - 49**: LOW Risk (Clean baseline processing)
- **50 - 74**: MEDIUM Risk (Review flagged pattern)
- **75 - 100**: HIGH Risk (Automatic Investigator Email Alert triggered)
