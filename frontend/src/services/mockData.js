// Seeded policies matching backend database
export const SEEDED_POLICIES = [
  {
    id: 1,
    policyNumber: 'POL-AUTO-1001',
    policyType: 'AUTO',
    policyHolderName: 'Johnathan Doe',
    policyHolderPhone: '9876543210',
    policyHolderEmail: 'john.doe@example.com',
    sumInsured: 50000.0,
    status: 'ACTIVE',
    startDate: new Date(Date.now() - 15 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    endDate: new Date(Date.now() + 350 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    vehicleRegistrationNumber: 'KA-01-AB-1234',
    driverLicenseNumber: 'DL-987654321'
  },
  {
    id: 2,
    policyNumber: 'POL-HLTH-2002',
    policyType: 'HEALTH',
    policyHolderName: 'Alice Smith',
    policyHolderPhone: '9812345678',
    policyHolderEmail: 'alice.smith@example.com',
    sumInsured: 100000.0,
    status: 'ACTIVE',
    startDate: new Date(Date.now() - 700 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    endDate: new Date(Date.now() + 180 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    vehicleRegistrationNumber: null,
    driverLicenseNumber: null
  },
  {
    id: 3,
    policyNumber: 'POL-HOME-3003',
    policyType: 'HOME',
    policyHolderName: 'Robert Johnson',
    policyHolderPhone: '9988776655',
    policyHolderEmail: 'robert.j@example.com',
    sumInsured: 250000.0,
    status: 'ACTIVE',
    startDate: new Date(Date.now() - 1000 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    endDate: new Date(Date.now() + 240 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    vehicleRegistrationNumber: null,
    driverLicenseNumber: null
  },
  {
    id: 4,
    policyNumber: 'POL-AUTO-1004',
    policyType: 'AUTO',
    policyHolderName: 'Michael Brown',
    policyHolderPhone: '9765432109',
    policyHolderEmail: 'mbrown@example.com',
    sumInsured: 75000.0,
    status: 'ACTIVE',
    startDate: new Date(Date.now() - 240 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    endDate: new Date(Date.now() + 120 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    vehicleRegistrationNumber: 'MH-12-CD-5678',
    driverLicenseNumber: 'DL-123456789'
  },
  {
    id: 5,
    policyNumber: 'POL-HLTH-2005',
    policyType: 'HEALTH',
    policyHolderName: 'Emily Davis',
    policyHolderPhone: '9654321098',
    policyHolderEmail: 'emily.davis@example.com',
    sumInsured: 150000.0,
    status: 'ACTIVE',
    startDate: new Date(Date.now() - 540 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    endDate: new Date(Date.now() + 180 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    vehicleRegistrationNumber: null,
    driverLicenseNumber: null
  },
  {
    id: 6,
    policyNumber: 'POL-HOME-3006',
    policyType: 'HOME',
    policyHolderName: 'David Wilson',
    policyHolderPhone: '9543210987',
    policyHolderEmail: 'dwilson@example.com',
    sumInsured: 500000.0,
    status: 'ACTIVE',
    startDate: new Date(Date.now() - 365 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    endDate: new Date(Date.now() + 365 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    vehicleRegistrationNumber: null,
    driverLicenseNumber: null
  },
  {
    id: 7,
    policyNumber: 'POL-AUTO-1007',
    policyType: 'AUTO',
    policyHolderName: 'Jessica Taylor',
    policyHolderPhone: '9432109876',
    policyHolderEmail: 'jtaylor@example.com',
    sumInsured: 60000.0,
    status: 'ACTIVE',
    startDate: new Date(Date.now() - 10 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    endDate: new Date(Date.now() + 355 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    vehicleRegistrationNumber: 'DL-03-EF-9012',
    driverLicenseNumber: 'DL-554433221'
  },
  {
    id: 8,
    policyNumber: 'POL-HLTH-2008',
    policyType: 'HEALTH',
    policyHolderName: 'Christopher Martinez',
    policyHolderPhone: '9321098765',
    policyHolderEmail: 'cmartinez@example.com',
    sumInsured: 200000.0,
    status: 'ACTIVE',
    startDate: new Date(Date.now() - 420 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    endDate: new Date(Date.now() + 300 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    vehicleRegistrationNumber: null,
    driverLicenseNumber: null
  },
  {
    id: 9,
    policyNumber: 'POL-HOME-3009',
    policyType: 'HOME',
    policyHolderName: 'Amanda White',
    policyHolderPhone: '9210987654',
    policyHolderEmail: 'awhite@example.com',
    sumInsured: 300000.0,
    status: 'INACTIVE',
    startDate: new Date(Date.now() - 1460 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    endDate: new Date(Date.now() + 60 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    vehicleRegistrationNumber: null,
    driverLicenseNumber: null
  },
  {
    id: 10,
    policyNumber: 'POL-AUTO-1010',
    policyType: 'AUTO',
    policyHolderName: 'Daniel Anderson',
    policyHolderPhone: '9109876543',
    policyHolderEmail: 'danderson@example.com',
    sumInsured: 45000.0,
    status: 'ACTIVE',
    startDate: new Date(Date.now() - 180 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    endDate: new Date(Date.now() + 180 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    vehicleRegistrationNumber: 'TN-09-GH-3456',
    driverLicenseNumber: 'DL-778899001'
  }
];

export const FRAUD_RULES_CONFIG = [
  {
    code: 'FD001',
    name: 'Duplicate Claims',
    severity: 'HIGH',
    weight: 0.9,
    action: 'Manual review',
    description: 'Same policy number with incident date within 15 days and same claim type.',
    enabled: true
  },
  {
    code: 'FD002',
    name: 'Stolen Vehicle Recently Insured',
    severity: 'MEDIUM',
    weight: 0.7,
    action: 'Investigation',
    description: 'Policy started within 30 days of vehicle theft claim submission.',
    enabled: true
  },
  {
    code: 'FD003',
    name: 'Unusual Claim Time',
    severity: 'LOW',
    weight: 0.4,
    action: 'Review',
    description: 'Incident reported between 00:00 and 04:00 hours.',
    enabled: true
  },
  {
    code: 'FD004',
    name: 'Frequent Claims',
    severity: 'MEDIUM',
    weight: 0.6,
    action: 'Pattern analysis',
    description: 'More than 3 claims filed under the policy in the last 12 months.',
    enabled: true
  },
  {
    code: 'FD005',
    name: 'Delayed Claim Filing',
    severity: 'MEDIUM',
    weight: 0.65,
    action: 'Delay investigation',
    description: 'More than 60 days elapsed between incident date and claim filing without prior notification.',
    enabled: true
  },
  {
    code: 'FD006',
    name: 'Invalid Police Report',
    severity: 'HIGH',
    weight: 0.95,
    action: 'Flag for fraud',
    description: 'Police report number could not be verified in the law enforcement database.',
    enabled: true
  },
  {
    code: 'FD007',
    name: 'High Claim Amount vs Policy Sum Insured',
    severity: 'HIGH',
    weight: 0.88,
    action: 'Financial review',
    description: 'Claim amount exceeds 90% of sum insured while policy is less than 90 days old.',
    enabled: true
  },
  {
    code: 'FD008',
    name: 'Inconsistent Claimant Information',
    severity: 'MEDIUM',
    weight: 0.7,
    action: 'Identity verification',
    description: 'Claimant is not the primary policyholder and contact/relationship details trigger mismatch indicators.',
    enabled: true
  }
];

export const INITIAL_CLAIMS = [
  {
    id: 1,
    claimReferenceNumber: 'CLM-20260901-E50505',
    policyNumber: 'POL-AUTO-1001',
    policyType: 'AUTO',
    claimType: 'VEHICLE_THEFT',
    incidentDate: new Date(Date.now() - 2 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    incidentTime: '02:30:00',
    incidentLocation: 'Downtown Parking Garage',
    incidentDescription: 'Vehicle stolen from overnight parking structure while unattended.',
    thirdPartyInvolved: true,
    thirdPartyName: 'Unidentified Suspect',
    thirdPartyContact: 'N/A',
    policeReportFiled: true,
    policeReportNumber: 'INVALID-9988',
    policeStationName: 'Central Precinct',
    injuriesOrDeaths: false,
    claimantIsPolicyHolder: false,
    claimantName: 'Mark Doe',
    relationship: 'OTHER',
    contactPhone: '9876543211',
    contactEmail: 'mark.doe@example.com',
    claimAmount: 48000.0,
    driverLicense: 'DL-987654321',
    vehicleRegistration: 'KA-01-AB-1234',
    declarationAccepted: true,
    consentAccepted: true,
    status: 'FLAGGED',
    createdAt: new Date(Date.now() - 2 * 24 * 60 * 60 * 1000).toISOString(),
    fraudAnalysis: {
      id: 1,
      claimId: 1,
      fraudScore: 100,
      riskLevel: 'HIGH',
      analysisStatus: 'COMPLETED',
      alertSent: true,
      overallReason: 'Vehicle theft claim filed within 15 days of policy activation; Incident reported during suspicious late-night window (02:30); Police report unverified; Claim amount >90% sum insured under 90 days; Inconsistent claimant.',
      recommendedAction: 'Flag for fraud investigation; Financial review; Identity verification',
      analyzedAt: new Date(Date.now() - 2 * 24 * 60 * 60 * 1000).toISOString(),
      ruleResults: [
        {
          ruleCode: 'FD002',
          ruleName: 'Stolen Vehicle Recently Insured',
          severity: 'MEDIUM',
          weight: 0.7,
          triggered: true,
          reason: 'Vehicle theft claim filed within 15 days of policy activation.',
          recommendedAction: 'Investigation'
        },
        {
          ruleCode: 'FD003',
          ruleName: 'Unusual Claim Time',
          severity: 'LOW',
          weight: 0.4,
          triggered: true,
          reason: 'Incident reported during suspicious late-night window (02:30).',
          recommendedAction: 'Review'
        },
        {
          ruleCode: 'FD006',
          ruleName: 'Invalid Police Report',
          severity: 'HIGH',
          weight: 0.95,
          triggered: true,
          reason: 'Police report number INVALID-9988 could not be verified.',
          recommendedAction: 'Flag for fraud'
        },
        {
          ruleCode: 'FD007',
          ruleName: 'High Claim Amount vs Policy Sum Insured',
          severity: 'HIGH',
          weight: 0.88,
          triggered: true,
          reason: 'Claim amount ($48,000.00) is 96.0% of sum insured ($50,000.00) within 90 days of policy creation.',
          recommendedAction: 'Financial review'
        },
        {
          ruleCode: 'FD008',
          ruleName: 'Inconsistent Claimant Information',
          severity: 'MEDIUM',
          weight: 0.7,
          triggered: true,
          reason: 'Claimant Mark Doe is not primary policyholder Johnathan Doe.',
          recommendedAction: 'Identity verification'
        }
      ]
    }
  },
  {
    id: 2,
    claimReferenceNumber: 'CLM-20260830-D40404',
    policyNumber: 'POL-HOME-3003',
    policyType: 'HOME',
    claimType: 'PROPERTY_DAMAGE',
    incidentDate: new Date(Date.now() - 5 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    incidentTime: '15:45:00',
    incidentLocation: 'Oakwood Residence',
    incidentDescription: 'Storm water pipe burst causing kitchen floor damage.',
    thirdPartyInvolved: false,
    policeReportFiled: false,
    injuriesOrDeaths: false,
    claimantIsPolicyHolder: true,
    claimantName: 'Robert Johnson',
    relationship: 'SELF',
    contactPhone: '9988776655',
    contactEmail: 'robert.j@example.com',
    claimAmount: 12500.0,
    declarationAccepted: true,
    consentAccepted: true,
    status: 'SUBMITTED',
    createdAt: new Date(Date.now() - 5 * 24 * 60 * 60 * 1000).toISOString(),
    fraudAnalysis: {
      id: 2,
      claimId: 2,
      fraudScore: 0,
      riskLevel: 'LOW',
      analysisStatus: 'COMPLETED',
      alertSent: false,
      overallReason: 'All automated fraud rule checks passed cleanly.',
      recommendedAction: 'Standard claims processing',
      analyzedAt: new Date(Date.now() - 5 * 24 * 60 * 60 * 1000).toISOString(),
      ruleResults: []
    }
  },
  {
    id: 3,
    claimReferenceNumber: 'CLM-20260825-C30303',
    policyNumber: 'POL-HLTH-2002',
    policyType: 'HEALTH',
    claimType: 'MEDICAL',
    incidentDate: new Date(Date.now() - 65 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    incidentTime: '11:00:00',
    incidentLocation: 'St Jude Medical Center',
    incidentDescription: 'Specialized therapy treatment and follow-up hospital stay.',
    thirdPartyInvolved: false,
    policeReportFiled: false,
    injuriesOrDeaths: true,
    injuredPersonName: 'Alice Smith',
    injuryDeathType: 'Physical Injury Therapy',
    injuredPersonAge: 34,
    claimantIsPolicyHolder: true,
    claimantName: 'Alice Smith',
    relationship: 'SELF',
    contactPhone: '9812345678',
    contactEmail: 'alice.smith@example.com',
    claimAmount: 45000.0,
    declarationAccepted: true,
    consentAccepted: true,
    status: 'REVIEW',
    createdAt: new Date(Date.now() - 10 * 24 * 60 * 60 * 1000).toISOString(),
    fraudAnalysis: {
      id: 3,
      claimId: 3,
      fraudScore: 65,
      riskLevel: 'MEDIUM',
      analysisStatus: 'COMPLETED',
      alertSent: false,
      overallReason: 'Delayed claim filing (>60 days after incident).',
      recommendedAction: 'Delay investigation; verify hospitalization records',
      analyzedAt: new Date(Date.now() - 10 * 24 * 60 * 60 * 1000).toISOString(),
      ruleResults: [
        {
          ruleCode: 'FD005',
          ruleName: 'Delayed Claim Filing',
          severity: 'MEDIUM',
          weight: 0.65,
          triggered: true,
          reason: 'More than 60 days elapsed between incident date and claim filing without prior notification.',
          recommendedAction: 'Delay investigation'
        }
      ]
    }
  }
];

// In-Memory / LocalStorage Claims Store
export function getStoredClaims() {
  try {
    const data = localStorage.getItem('mock_claims');
    if (data) {
      return JSON.parse(data);
    }
  } catch (e) {
    console.warn('LocalStorage error:', e);
  }
  return INITIAL_CLAIMS;
}

export function saveStoredClaims(claims) {
  try {
    localStorage.setItem('mock_claims', JSON.stringify(claims));
  } catch (e) {
    console.warn('LocalStorage error:', e);
  }
}

// Client-side rule evaluation engine when backend is offline
export function evaluateMockFraudRules(claimData) {
  const policy = SEEDED_POLICIES.find(p => p.policyNumber === claimData.policyNumber) || {
    policyNumber: claimData.policyNumber,
    sumInsured: 50000.0,
    startDate: new Date(Date.now() - 30 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
    policyHolderName: claimData.claimantName || 'Policyholder'
  };

  const existingClaims = getStoredClaims();
  const ruleResults = [];
  let rawScore = 0;
  const triggeredReasons = [];
  const recommendedActions = [];

  // FD001: Duplicate Claims
  const isDuplicate = existingClaims.some(c => 
    c.policyNumber === claimData.policyNumber &&
    c.claimType === claimData.claimType &&
    Math.abs(new Date(c.incidentDate) - new Date(claimData.incidentDate)) <= 15 * 24 * 60 * 60 * 1000
  );
  if (isDuplicate) {
    ruleResults.push({
      ruleCode: 'FD001',
      ruleName: 'Duplicate Claims',
      severity: 'HIGH',
      weight: 0.9,
      triggered: true,
      reason: 'Duplicate claim detected with same policy, incident date window (<15 days), and claim type.',
      recommendedAction: 'Manual review for duplicate claim submission'
    });
    rawScore += 90;
    triggeredReasons.push('[FD001 - Duplicate Claims]');
    recommendedActions.push('Manual review');
  }

  // FD002: Stolen Vehicle Recently Insured
  const policyAgeDays = policy.startDate 
    ? Math.floor((new Date() - new Date(policy.startDate)) / (24 * 60 * 60 * 1000)) 
    : 100;
  if (claimData.claimType === 'VEHICLE_THEFT' && policyAgeDays <= 30) {
    ruleResults.push({
      ruleCode: 'FD002',
      ruleName: 'Stolen Vehicle Recently Insured',
      severity: 'MEDIUM',
      weight: 0.7,
      triggered: true,
      reason: `Vehicle theft claim filed within ${policyAgeDays} days of policy inception.`,
      recommendedAction: 'Comprehensive vehicle theft fraud investigation'
    });
    rawScore += 70;
    triggeredReasons.push('[FD002 - Stolen Vehicle Recently Insured]');
    recommendedActions.push('Investigation');
  }

  // FD003: Unusual Claim Time
  if (claimData.incidentTime) {
    const hour = parseInt(claimData.incidentTime.split(':')[0], 10);
    if (hour >= 0 && hour <= 4) {
      ruleResults.push({
        ruleCode: 'FD003',
        ruleName: 'Unusual Claim Time',
        severity: 'LOW',
        weight: 0.4,
        triggered: true,
        reason: `Incident occurred during unusual late-night hours (${claimData.incidentTime}).`,
        recommendedAction: 'Review circumstances of late-night incident'
      });
      rawScore += 40;
      triggeredReasons.push('[FD003 - Unusual Claim Time]');
      recommendedActions.push('Review');
    }
  }

  // FD005: Delayed Claim Filing
  const daysSinceIncident = Math.floor((new Date() - new Date(claimData.incidentDate)) / (24 * 60 * 60 * 1000));
  if (daysSinceIncident > 60) {
    ruleResults.push({
      ruleCode: 'FD005',
      ruleName: 'Delayed Claim Filing',
      severity: 'MEDIUM',
      weight: 0.65,
      triggered: true,
      reason: `Claim filed ${daysSinceIncident} days after the incident occurred (>60 days delay).`,
      recommendedAction: 'Request justification for delayed claim notification'
    });
    rawScore += 65;
    triggeredReasons.push('[FD005 - Delayed Claim Filing]');
    recommendedActions.push('Delay investigation');
  }

  // FD006: Invalid Police Report
  if (claimData.policeReportFiled) {
    const reportNum = (claimData.policeReportNumber || '').toUpperCase();
    if (reportNum.includes('INVALID') || reportNum.length < 5 || reportNum === '00000') {
      ruleResults.push({
        ruleCode: 'FD006',
        ruleName: 'Invalid Police Report',
        severity: 'HIGH',
        weight: 0.95,
        triggered: true,
        reason: `Police report number '${claimData.policeReportNumber}' failed automated database verification.`,
        recommendedAction: 'Direct verification with police precinct'
      });
      rawScore += 95;
      triggeredReasons.push('[FD006 - Invalid Police Report]');
      recommendedActions.push('Flag for fraud');
    }
  }

  // FD007: High Claim Amount vs Policy Sum Insured
  const amount = parseFloat(claimData.claimAmount) || 0;
  if (policy.sumInsured && policyAgeDays <= 90 && (amount / policy.sumInsured) >= 0.9) {
    const pct = Math.round((amount / policy.sumInsured) * 100);
    ruleResults.push({
      ruleCode: 'FD007',
      ruleName: 'High Claim Amount vs Policy Sum Insured',
      severity: 'HIGH',
      weight: 0.88,
      triggered: true,
      reason: `Claim amount ($${amount.toLocaleString()}) is ${pct}% of sum insured ($${policy.sumInsured.toLocaleString()}) within policy onset window.`,
      recommendedAction: 'Underwriting and financial claims audit'
    });
    rawScore += 88;
    triggeredReasons.push('[FD007 - High Claim Amount vs Sum Insured]');
    recommendedActions.push('Financial review');
  }

  // FD008: Inconsistent Claimant Information
  if (claimData.claimantIsPolicyHolder === false || claimData.claimantIsPolicyHolder === 'false') {
    ruleResults.push({
      ruleCode: 'FD008',
      ruleName: 'Inconsistent Claimant Information',
      severity: 'MEDIUM',
      weight: 0.7,
      triggered: true,
      reason: `Claimant '${claimData.claimantName}' is not registered policyholder '${policy.policyHolderName}'.`,
      recommendedAction: 'Verify identity and power of attorney / authorization'
    });
    rawScore += 70;
    triggeredReasons.push('[FD008 - Inconsistent Claimant Information]');
    recommendedActions.push('Identity verification');
  }

  const finalScore = Math.min(100, Math.round(rawScore));
  let riskLevel = 'LOW';
  if (finalScore >= 75) {
    riskLevel = 'HIGH';
  } else if (finalScore >= 50) {
    riskLevel = 'MEDIUM';
  }

  return {
    fraudScore: finalScore,
    riskLevel,
    analysisStatus: 'COMPLETED',
    alertSent: finalScore >= 75,
    overallReason: triggeredReasons.length > 0 
      ? triggeredReasons.join('; ') 
      : 'All automated fraud rule checks passed cleanly.',
    recommendedAction: recommendedActions.length > 0 
      ? recommendedActions.join('; ') 
      : 'Standard claims processing',
    analyzedAt: new Date().toISOString(),
    ruleResults
  };
}
