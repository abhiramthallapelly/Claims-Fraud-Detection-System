-- =============================================================================
-- CLAIMS FRAUD DETECTION SYSTEM - SAMPLE SEED DATA SCRIPT
-- Target Database: ClaimsFraudDB (MS SQL Server 2019 / 2022)
-- =============================================================================

USE ClaimsFraudDB;
GO

-- 1. SEED INVESTIGATORS
INSERT INTO dbo.investigators (username, email, active, created_at)
VALUES 
('inv_lead', 'lead.investigator@insurance.com', 1, SYSDATETIME()),
('sarah_fraud', 'sarah.smith@insurance.com', 1, SYSDATETIME()),
('mark_audit', 'mark.davis@insurance.com', 1, SYSDATETIME());
GO

-- 2. SEED 10 POLICIES
INSERT INTO dbo.policies 
(policy_number, policy_type, policy_holder_name, policy_holder_phone, policy_holder_email, start_date, end_date, sum_insured, status, vehicle_registration_number, driver_license_number, created_at)
VALUES
('POL-AUTO-1001', 'AUTO', 'Johnathan Doe', '9876543210', 'john.doe@example.com', DATEADD(day, -15, CAST(GETDATE() AS DATE)), DATEADD(year, 1, CAST(GETDATE() AS DATE)), 50000.00, 'ACTIVE', 'KA-01-AB-1234', 'DL-987654321', SYSDATETIME()),
('POL-HLTH-2002', 'HEALTH', 'Alice Smith', '9812345678', 'alice.smith@example.com', DATEADD(year, -2, CAST(GETDATE() AS DATE)), DATEADD(month, 6, CAST(GETDATE() AS DATE)), 100000.00, 'ACTIVE', NULL, NULL, SYSDATETIME()),
('POL-HOME-3003', 'HOME', 'Robert Johnson', '9988776655', 'robert.j@example.com', DATEADD(year, -3, CAST(GETDATE() AS DATE)), DATEADD(month, 8, CAST(GETDATE() AS DATE)), 250000.00, 'ACTIVE', NULL, NULL, SYSDATETIME()),
('POL-AUTO-1004', 'AUTO', 'Michael Brown', '9765432109', 'mbrown@example.com', DATEADD(month, -8, CAST(GETDATE() AS DATE)), DATEADD(month, 4, CAST(GETDATE() AS DATE)), 75000.00, 'ACTIVE', 'MH-12-CD-5678', 'DL-123456789', SYSDATETIME()),
('POL-HLTH-2005', 'HEALTH', 'Emily Davis', '9654321098', 'emily.davis@example.com', DATEADD(month, -18, CAST(GETDATE() AS DATE)), DATEADD(month, 6, CAST(GETDATE() AS DATE)), 150000.00, 'ACTIVE', NULL, NULL, SYSDATETIME()),
('POL-HOME-3006', 'HOME', 'David Wilson', '9543210987', 'dwilson@example.com', DATEADD(year, -1, CAST(GETDATE() AS DATE)), DATEADD(year, 1, CAST(GETDATE() AS DATE)), 500000.00, 'ACTIVE', NULL, NULL, SYSDATETIME()),
('POL-AUTO-1007', 'AUTO', 'Jessica Taylor', '9432109876', 'jtaylor@example.com', DATEADD(day, -10, CAST(GETDATE() AS DATE)), DATEADD(year, 1, CAST(GETDATE() AS DATE)), 60000.00, 'ACTIVE', 'DL-03-EF-9012', 'DL-554433221', SYSDATETIME()),
('POL-HLTH-2008', 'HEALTH', 'Christopher Martinez', '9321098765', 'cmartinez@example.com', DATEADD(month, -14, CAST(GETDATE() AS DATE)), DATEADD(month, 10, CAST(GETDATE() AS DATE)), 200000.00, 'ACTIVE', NULL, NULL, SYSDATETIME()),
('POL-HOME-3009', 'HOME', 'Amanda White', '9210987654', 'awhite@example.com', DATEADD(year, -4, CAST(GETDATE() AS DATE)), DATEADD(month, 2, CAST(GETDATE() AS DATE)), 300000.00, 'INACTIVE', NULL, NULL, SYSDATETIME()),
('POL-AUTO-1010', 'AUTO', 'Daniel Anderson', '9109876543', 'danderson@example.com', DATEADD(month, -6, CAST(GETDATE() AS DATE)), DATEADD(month, 6, CAST(GETDATE() AS DATE)), 45000.00, 'ACTIVE', 'TN-09-GH-3456', 'DL-778899001', SYSDATETIME());
GO

-- 3. SEED CLAIMS & FRAUD ANALYSES
INSERT INTO dbo.claims 
(claim_reference_number, policy_number, policy_type, claim_type, incident_date, incident_time, incident_location, incident_description, third_party_involved, police_report_filed, injuries_or_deaths, claimant_is_policyholder, claimant_name, relationship, contact_phone, contact_email, claim_amount, declaration_accepted, consent_accepted, status, created_at)
VALUES 
('CLM-20260830-D40404', 'POL-HOME-3003', 'HOME', 'PROPERTY_DAMAGE', DATEADD(day, -5, CAST(GETDATE() AS DATE)), '15:45:00', 'Oakwood Residence', 'Storm water pipe burst causing kitchen floor damage.', 0, 0, 0, 1, 'Robert Johnson', 'SELF', '9988776655', 'robert.j@example.com', 12500.00, 1, 1, 'SUBMITTED', SYSDATETIME());

INSERT INTO dbo.fraud_analyses (claim_id, fraud_score, risk_level, analysis_status, overall_reason, recommended_action, analyzed_at)
VALUES (1, 0, 'LOW', 'COMPLETED', 'All automated fraud rule checks passed cleanly.', 'Standard claims processing', SYSDATETIME());

-- High Risk Demo Scenario Claim
INSERT INTO dbo.claims 
(claim_reference_number, policy_number, policy_type, claim_type, incident_date, incident_time, incident_location, incident_description, third_party_involved, third_party_name, third_party_contact, police_report_filed, police_report_number, police_station_name, injuries_or_deaths, claimant_is_policyholder, claimant_name, relationship, contact_phone, contact_email, claim_amount, driver_license, vehicle_registration, declaration_accepted, consent_accepted, status, created_at)
VALUES 
('CLM-20260901-E50505', 'POL-AUTO-1001', 'AUTO', 'VEHICLE_THEFT', DATEADD(day, -2, CAST(GETDATE() AS DATE)), '02:30:00', 'Downtown Parking Garage', 'Vehicle stolen from overnight parking structure while unattended.', 1, 'Unidentified Suspect', 'N/A', 1, 'INVALID-9988', 'Central Precinct', 0, 0, 'Mark Doe', 'OTHER', '9876543211', 'mark.doe@example.com', 48000.00, 'DL-987654321', 'KA-01-AB-1234', 1, 1, 'FLAGGED', SYSDATETIME());

INSERT INTO dbo.fraud_analyses (claim_id, fraud_score, risk_level, analysis_status, overall_reason, recommended_action, analyzed_at)
VALUES (2, 100, 'HIGH', 'COMPLETED', 'Vehicle theft claim filed within 30 days of policy activation; Incident reported during suspicious late-night window (02:30); Police report unverified; Claim amount >90% sum insured under 90 days; Inconsistent claimant.', 'Flag for fraud investigation; Financial review; Identity verification', SYSDATETIME());

INSERT INTO dbo.fraud_rule_results (fraud_analysis_id, rule_code, rule_name, severity, weight, triggered, reason, recommended_action)
VALUES 
(2, 'FD002', 'Stolen Vehicle Recently Insured', 'MEDIUM', 0.7, 1, 'Vehicle theft claim filed within 13 days of policy activation.', 'Investigation'),
(2, 'FD003', 'Unusual Claim Time', 'LOW', 0.4, 1, 'Incident reported during suspicious late-night window (02:30).', 'Review'),
(2, 'FD006', 'Invalid Police Report', 'HIGH', 0.95, 1, 'Police report number INVALID-9988 could not be verified.', 'Flag for fraud'),
(2, 'FD007', 'High Claim Amount vs Policy Sum Insured', 'HIGH', 0.88, 1, 'Claim amount ($48000.00) is 96.0% of policy sum insured ($50000.00) while policy is 15 days old.', 'Financial review'),
(2, 'FD008', 'Inconsistent Claimant Information', 'MEDIUM', 0.7, 1, 'Claimant Mark Doe is not primary policyholder Johnathan Doe.', 'Identity verification');
GO
