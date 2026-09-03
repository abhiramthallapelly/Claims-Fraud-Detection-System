# CLAIMS FRAUD DETECTION SYSTEM

> **GenAI Use Case Hackathon Project**  
> A full-stack, enterprise-grade insurance claims submission and real-time fraud detection platform built using **Java 17 Spring Boot 3**, **React (Vite)**, and **Microsoft SQL Server**.

---

## 1. Project Overview
The **Claims Fraud Detection System** is an end-to-end insurance web application that automates claims validation, executes a real-time rule engine to evaluate fraud risk factors, calculates a normalized **Fraud Score (0-100)**, flags suspicious claims, and dispatches automated investigator alerts when fraud risk exceeds configured thresholds.

---

## 2. Business Problem
Insurance fraud costs the global industry tens of billions of dollars annually. Traditional manual investigation workflows suffer from:
- Delayed detection of duplicate or fraudulent claims.
- Human oversight in identifying pattern anomalies (e.g. claims filed immediately after policy activation).
- Inconsistent risk scoring criteria across investigators.
- Lack of real-time automated alerts for high-risk claims.

---

## 3. Solution
Our application addresses these challenges through:
1. **Real-time Automated Rule Engine**: Evaluates 8 distinct fraud indicators upon claim submission.
2. **Deterministic Fraud Scoring & Risk Classification**: Calculates a weighted score and maps claims to LOW, MEDIUM, or HIGH risk.
3. **Instant Investigator Email Alerts**: Triggers automated alert notifications when Fraud Score > 75.
4. **Investigator Operations Dashboard**: Provides real-time metrics and a prioritized queue for manual investigation.

---

## 4. High-Level Architecture

```
React Frontend (Vite) <---> Spring Boot 3 REST API <---> Configurable Fraud Engine (JSON)
                                 |                                  |
                                 v                                  v
                       Microsoft SQL Server              Email Service (MOCK / SMTP)
```

### Layered Architecture Structure
- `controller`: RESTful API endpoints (`ClaimController`, `DashboardController`, `PolicyController`, etc.)
- `service`: Core business validation logic & orchestration
- `fraud`: JSON-loaded dynamic rule engine (`FraudDetectionEngine`, rule evaluators `FD001` - `FD008`)
- `notification`: Investigator email notification service (`MOCK` console & `SMTP`)
- `repository`: Spring Data JPA data access interfaces
- `entity`: Database domain entities mapping SQL Server schema
- `dto`: API Request and Response Transfer Objects
- `mapper`: DTO / Entity conversion utilities
- `exception`: Centralized `@RestControllerAdvice` exception handler

---

## 5. Technology Stack

- **Backend**: Java 17, Spring Boot 3.2.3, Spring Data JPA, Bean Validation, Spring Mail, Lombok, SLF4J, JUnit 5, Mockito, Springdoc OpenAPI (Swagger), JaCoCo
- **Frontend**: React 18, Vite 5, Axios, Lucide React, Modern Responsive Vanilla CSS
- **Database**: Microsoft SQL Server (Supports H2 in-memory fallback for instant out-of-the-box local testing)
- **Containerization**: Docker & Docker Compose

---

## 6. Folder Structure

```
claims-fraud-detection/
├── backend/
│   ├── pom.xml
│   ├── README.md
│   └── src/
│       ├── main/
│       │   ├── java/com/hackathon/claimsfraud/
│       │   │   ├── ClaimsFraudApplication.java
│       │   │   ├── config/
│       │   │   ├── controller/
│       │   │   ├── dto/
│       │   │   ├── entity/
│       │   │   ├── exception/
│       │   │   ├── fraud/
│       │   │   ├── mapper/
│       │   │   ├── notification/
│       │   │   ├── repository/
│       │   │   ├── service/
│       │   │   └── util/
│       │   └── resources/
│       │       ├── application.yml
│       │       ├── application-local.yml
│       │       └── fraud-rules.json
│       └── test/
├── frontend/
│   ├── package.json
│   ├── vite.config.js
│   ├── README.md
│   └── src/
│       ├── components/
│       ├── pages/
│       ├── services/
│       ├── styles/
│       ├── App.jsx
│       └── main.jsx
├── database/
│   ├── schema.sql
│   └── seed.sql
├── docs/
│   ├── architecture.md
│   ├── api.md
│   ├── fraud-rules.md
│   ├── demo-script.md
│   └── copilot-prompts.md
├── docker-compose.yml
├── .env.example
├── .gitignore
└── README.md
```

---

## 7. Prerequisites
- **Java 17** or Java 21
- **Node.js v18+** & **npm**
- **Maven** (or IDE embedded Maven)
- *(Optional)* **Microsoft SQL Server** or Docker

---

## 8. SQL Server Setup & Fallback Configuration

### Running with Docker (Recommended for SQL Server)
```bash
docker-compose up -d
```
Imports `database/schema.sql` and `database/seed.sql` into SQL Server on port `1433`.

### Out-of-the-box Fallback Mode
By default, the backend comes configured with an **H2 in-memory database fallback with MS SQL Server compatibility profile**. You can run the application immediately without installing SQL Server!

---

## 9. Environment Variables
Copy `.env.example` to `.env` or set environment variables:
- `DB_URL`: JDBC Connection URL
- `DB_USERNAME`: Database user (default: `sa`)
- `DB_PASSWORD`: Database password
- `MAIL_MODE`: `MOCK` (Logs to console) or `SMTP` (Sends email)
- `INVESTIGATOR_EMAIL`: Investigator alert destination email

---

## 10 & 11. How to Build & Run the Application

### Step 1: Start Backend (Spring Boot)
```bash
cd backend
mvn spring-boot:run
```
- Backend REST API: `http://localhost:8080/api`
- Swagger UI Documentation: `http://localhost:8080/swagger-ui.html`

### Step 2: Start Frontend (React)
```bash
cd frontend
npm install
npm run dev
```
- Frontend UI Dashboard: `http://localhost:5173`

---

## 12. API Documentation (Swagger)
Interactive OpenAPI docs are exposed at `http://localhost:8080/swagger-ui.html`.

Key endpoints:
- `POST /api/claims`: Submit new claim & trigger fraud engine
- `GET /api/claims`: List all claims
- `GET /api/claims/{id}`: View claim details
- `GET /api/claims/reference/{ref}`: Lookup by reference number `CLM-YYYYMMDD-XXXXXX`
- `GET /api/dashboard/summary`: Dashboard summary metrics
- `GET /api/investigations/high-risk`: High-risk investigator queue
- `GET /api/fraud-rules`: View loaded fraud rules

---

## 13. Fraud Rules & Scoring Formula

Loaded dynamically from `src/main/resources/fraud-rules.json`:

| Code | Rule Name | Severity | Weight | Score Contribution |
|------|-----------|----------|--------|--------------------|
| **FD001** | Duplicate Claims | HIGH | 0.90 | +90 pts |
| **FD002** | Stolen Vehicle Recently Insured | MEDIUM | 0.70 | +70 pts |
| **FD003** | Unusual Claim Time | LOW | 0.40 | +40 pts |
| **FD004** | Frequent Claims | MEDIUM | 0.60 | +60 pts |
| **FD005** | Delayed Claim Filing | MEDIUM | 0.65 | +65 pts |
| **FD006** | Invalid Police Report | HIGH | 0.95 | +95 pts |
| **FD007** | High Claim Amount vs Sum Insured | HIGH | 0.88 | +88 pts |
| **FD008** | Inconsistent Claimant Info | MEDIUM | 0.70 | +70 pts |

### Score Formula:
$$\text{Fraud Score} = \min\left(100, \sum (\text{Rule Weight} \times 100)\right)$$

- **0 - 49**: LOW Risk
- **50 - 74**: MEDIUM Risk
- **75 - 100**: HIGH Risk (**Automated Email Alert Triggered**)

---

## 14. Demo Scenarios

On the **Submit Claim** page, click the quick-fill buttons:
1. **Fill High Risk Demo**: Selects policy `POL-AUTO-1001` (15 days old), vehicle theft at 02:30 AM, invalid police report `INVALID-9988`, $48,000 claim amount, and inconsistent claimant. Yields **Score 100/100 (HIGH)**, status **FLAGGED**, and dispatches investigator alert email.
2. **Fill Low Risk Demo**: Yields **Score 0/100 (LOW)**.
3. **Fill Medium Risk Demo**: Yields **Score 65/100 (MEDIUM)**.

See `docs/demo-script.md` for full presentation script.

---

## 15. Testing & Code Coverage

Run backend tests and generate JaCoCo coverage report:
```bash
cd backend
mvn test
```
- **Test Results**: 13/13 Passed (100% Pass rate)
- **JaCoCo Report**: `backend/target/site/jacoco/index.html`

---

## 16. Email Configuration
Set `MAIL_MODE=MOCK` to log formatted investigator emails directly to backend console output without SMTP credentials, or set `MAIL_MODE=SMTP` with valid host/user/pass for actual mail delivery.

---

## 17. Troubleshooting
- **CORS error**: Ensure frontend is running on `http://localhost:5173`.
- **Database Connection**: Default uses H2 in-memory mode. If connecting to SQL Server, ensure container is active and `DB_URL` points to `localhost:1433`.

---

## 18. Future Enhancements
- Integration with LLMs (GenAI) for automated claim description summarization and anomaly detection.
- OCR document scanner for uploading physical police reports and medical invoices.
