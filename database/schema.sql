-- =============================================================================
-- CLAIMS FRAUD DETECTION SYSTEM - MICROSOFT SQL SERVER DDL SCHEMA
-- Target Database: ClaimsFraudDB (MS SQL Server 2019 / 2022)
-- =============================================================================

IF NOT EXISTS (SELECT * FROM sys.databases WHERE name = 'ClaimsFraudDB')
BEGIN
    CREATE DATABASE ClaimsFraudDB;
END
GO

USE ClaimsFraudDB;
GO

-- Drop tables in reverse order of foreign key dependency
IF OBJECT_ID('dbo.fraud_alerts', 'U') IS NOT NULL DROP TABLE dbo.fraud_alerts;
IF OBJECT_ID('dbo.claim_documents', 'U') IS NOT NULL DROP TABLE dbo.claim_documents;
IF OBJECT_ID('dbo.fraud_rule_results', 'U') IS NOT NULL DROP TABLE dbo.fraud_rule_results;
IF OBJECT_ID('dbo.fraud_analyses', 'U') IS NOT NULL DROP TABLE dbo.fraud_analyses;
IF OBJECT_ID('dbo.claims', 'U') IS NOT NULL DROP TABLE dbo.claims;
IF OBJECT_ID('dbo.policies', 'U') IS NOT NULL DROP TABLE dbo.policies;
IF OBJECT_ID('dbo.investigators', 'U') IS NOT NULL DROP TABLE dbo.investigators;
GO

-- 1. POLICIES TABLE
CREATE TABLE dbo.policies (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    policy_number VARCHAR(50) NOT NULL UNIQUE,
    policy_type VARCHAR(20) NOT NULL, -- HEALTH, AUTO, HOME
    policy_holder_name VARCHAR(100) NOT NULL,
    policy_holder_phone VARCHAR(20) NOT NULL,
    policy_holder_email VARCHAR(100) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    sum_insured DECIMAL(15, 2) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    vehicle_registration_number VARCHAR(50) NULL,
    driver_license_number VARCHAR(50) NULL,
    created_at DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    updated_at DATETIME2 NULL
);
CREATE INDEX IX_policies_policy_number ON dbo.policies(policy_number);
GO

-- 2. CLAIMS TABLE
CREATE TABLE dbo.claims (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    claim_reference_number VARCHAR(50) NOT NULL UNIQUE,
    policy_number VARCHAR(50) NOT NULL,
    policy_type VARCHAR(20) NOT NULL,
    claim_type VARCHAR(30) NOT NULL,
    incident_date DATE NOT NULL,
    incident_time TIME(0) NULL,
    incident_location VARCHAR(200) NOT NULL,
    incident_description VARCHAR(1000) NOT NULL,
    third_party_involved BIT NOT NULL DEFAULT 0,
    third_party_name VARCHAR(100) NULL,
    third_party_contact VARCHAR(50) NULL,
    police_report_filed BIT NOT NULL DEFAULT 0,
    police_report_number VARCHAR(50) NULL,
    police_station_name VARCHAR(100) NULL,
    injuries_or_deaths BIT NOT NULL DEFAULT 0,
    injured_person_name VARCHAR(100) NULL,
    injury_death_type VARCHAR(100) NULL,
    injured_person_age INT NULL,
    claimant_is_policyholder BIT NOT NULL DEFAULT 1,
    claimant_name VARCHAR(100) NOT NULL,
    relationship VARCHAR(20) NOT NULL DEFAULT 'SELF',
    contact_phone VARCHAR(20) NOT NULL,
    contact_email VARCHAR(100) NOT NULL,
    claim_amount DECIMAL(15, 2) NOT NULL,
    driver_license VARCHAR(50) NULL,
    vehicle_registration VARCHAR(50) NULL,
    medical_documents_available BIT NULL,
    declaration_accepted BIT NOT NULL DEFAULT 0,
    consent_accepted BIT NOT NULL DEFAULT 0,
    digital_signature_or_otp VARCHAR(100) NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'SUBMITTED',
    created_at DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    updated_at DATETIME2 NULL,
    CONSTRAINT FK_claims_policies FOREIGN KEY (policy_number) REFERENCES dbo.policies(policy_number)
);
CREATE INDEX IX_claims_claim_reference ON dbo.claims(claim_reference_number);
CREATE INDEX IX_claims_policy_number ON dbo.claims(policy_number);
GO

-- 3. FRAUD_ANALYSES TABLE
CREATE TABLE dbo.fraud_analyses (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    claim_id BIGINT NOT NULL,
    fraud_score INT NOT NULL,
    risk_level VARCHAR(20) NOT NULL, -- LOW, MEDIUM, HIGH
    analysis_status VARCHAR(30) NOT NULL DEFAULT 'COMPLETED',
    overall_reason VARCHAR(1000) NULL,
    recommended_action VARCHAR(500) NULL,
    analyzed_at DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    CONSTRAINT FK_fraud_analyses_claims FOREIGN KEY (claim_id) REFERENCES dbo.claims(id) ON DELETE CASCADE
);
CREATE INDEX IX_fraud_analyses_claim_id ON dbo.fraud_analyses(claim_id);
GO

-- 4. FRAUD_RULE_RESULTS TABLE
CREATE TABLE dbo.fraud_rule_results (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    fraud_analysis_id BIGINT NOT NULL,
    rule_code VARCHAR(20) NOT NULL,
    rule_name VARCHAR(100) NOT NULL,
    severity VARCHAR(20) NOT NULL,
    weight FLOAT NOT NULL,
    triggered BIT NOT NULL DEFAULT 0,
    reason VARCHAR(500) NULL,
    recommended_action VARCHAR(200) NULL,
    CONSTRAINT FK_fraud_rule_results_analysis FOREIGN KEY (fraud_analysis_id) REFERENCES dbo.fraud_analyses(id) ON DELETE CASCADE
);
GO

-- 5. INVESTIGATORS TABLE
CREATE TABLE dbo.investigators (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL,
    active BIT NOT NULL DEFAULT 1,
    created_at DATETIME2 NOT NULL DEFAULT SYSDATETIME()
);
GO

-- 6. FRAUD_ALERTS TABLE
CREATE TABLE dbo.fraud_alerts (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    claim_id BIGINT NOT NULL,
    fraud_score INT NOT NULL,
    recipient_email VARCHAR(100) NOT NULL,
    subject VARCHAR(200) NOT NULL,
    message VARCHAR(2000) NOT NULL,
    sent_at DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    status VARCHAR(20) NOT NULL DEFAULT 'SENT',
    CONSTRAINT FK_fraud_alerts_claims FOREIGN KEY (claim_id) REFERENCES dbo.claims(id)
);
GO

-- 7. CLAIM_DOCUMENTS TABLE
CREATE TABLE dbo.claim_documents (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    claim_id BIGINT NOT NULL,
    document_type VARCHAR(50) NOT NULL,
    document_reference VARCHAR(100) NOT NULL,
    available BIT NOT NULL DEFAULT 1,
    created_at DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    CONSTRAINT FK_claim_documents_claims FOREIGN KEY (claim_id) REFERENCES dbo.claims(id) ON DELETE CASCADE
);
GO
