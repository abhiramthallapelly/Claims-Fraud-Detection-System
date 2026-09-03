# Claims Fraud Detection System — REST API Specification

All APIs return a standardized JSON response structure:

```json
{
  "success": true,
  "message": "Operation description",
  "data": { ... },
  "timestamp": "2026-09-02T15:30:00"
}
```

## API Endpoints

### 1. Submit Claim & Run Real-Time Fraud Analysis
- **POST** `/api/claims`
- **Request Body**: `ClaimSubmissionRequest` (JSON)
- **Response**: `201 Created` with generated reference number, fraud score, risk level, status, and triggered rules.

### 2. Get All Insurance Claims
- **GET** `/api/claims`
- **Response**: `200 OK` list of claims with attached fraud analysis summaries.

### 3. Get Claim Details by ID
- **GET** `/api/claims/{id}`
- **Response**: `200 OK` claim object.

### 4. Find Claim by Reference Number
- **GET** `/api/claims/reference/{claimReferenceNumber}`
- **Response**: `200 OK` claim details.

### 5. Get Fraud Analysis for Claim
- **GET** `/api/claims/{id}/fraud-analysis`
- **Response**: `200 OK` fraud analysis object with rule evaluation breakdown.

### 6. Investigator Dashboard Summary
- **GET** `/api/dashboard/summary`
- **Response**: `200 OK` containing total claims, high risk count, medium risk count, low risk count, pending count, recent claims, and high-risk claims list.

### 7. Get High Risk Queue
- **GET** `/api/investigations/high-risk`
- **Response**: `200 OK` list of high risk claims (score > 75).

### 8. Get Policy Details
- **GET** `/api/policies/{policyNumber}`
- **Response**: `200 OK` policy entity response.

### 9. Get All Policies
- **GET** `/api/policies`
- **Response**: `200 OK` list of policies.

### 10. Get Configured Fraud Rules
- **GET** `/api/fraud-rules`
- **Response**: `200 OK` list of active rule configurations loaded from `fraud-rules.json`.

### 11. Health Check
- **GET** `/api/health`
- **Response**: `200 OK` `{ "status": "UP", "service": "Claims Fraud Detection API", "version": "1.0.0" }`.

## OpenAPI / Swagger UI
Available at: `http://localhost:8080/swagger-ui.html`
