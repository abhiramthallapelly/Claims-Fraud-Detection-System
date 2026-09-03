# Claims Fraud Detection System — Hackathon Demo Script

Follow this step-by-step walkthrough to present the live application to hackathon judges.

## Scenario 1: High-Risk Fraud Alert Demo (Guaranteed Score 100/100)

1. Open the UI at `http://localhost:5173`.
2. Click **Submit Claim** in the sidebar navigation.
3. Click the red button: **"Fill High Risk Demo"** at top right.
4. Observe auto-filled parameters:
   - **Policy**: `POL-AUTO-1001` (Active, created 15 days ago)
   - **Policy Type**: `AUTO`
   - **Claim Type**: `VEHICLE_THEFT`
   - **Incident Time**: `02:30` AM
   - **Police Report Number**: `INVALID-9988` (Failed verification)
   - **Claimant**: `Mark Doe` (Not primary policyholder `Johnathan Doe`)
   - **Claim Amount**: `$48,000.00` (96% of $50,000 sum insured on 15-day policy)
5. Click **Submit Claim & Run Fraud Analysis**.
6. **Result Screen Highlights**:
   - Unique Reference generated: `CLM-YYYYMMDD-XXXXXX`
   - Fraud Score: **100 / 100**
   - Risk Level: **HIGH** (Red Badge with glowing animation)
   - Status: **FLAGGED FOR INVESTIGATION**
   - Triggered Rules: `FD002`, `FD003`, `FD006`, `FD007`, `FD008`
   - Alert Banner: *"Investigator alert generated & sent to email."*
7. Open Backend Terminal Log to inspect the formatted MOCK email notification output.
8. Navigate to **High-Risk Queue** in the sidebar to see the claim queued for investigator review.

## Scenario 2: Low-Risk Clean Claim Demo (Score 0/100)

1. Click **Submit Claim** -> **"Fill Low Risk Demo"**.
2. Submits claim for Policy `POL-HOME-3003` with `$12,500` water damage claim.
3. Result: **Fraud Score 0/100 (LOW)**, clean status `SUBMITTED`, no triggered rules.

## Scenario 3: Medium-Risk Delayed Claim Demo (Score 65/100)

1. Click **Submit Claim** -> **"Fill Medium Risk Demo"**.
2. Submits health claim with incident date 65 days in the past (`FD005`).
3. Result: **Fraud Score 65/100 (MEDIUM)**, status `IN_REVIEW`.
