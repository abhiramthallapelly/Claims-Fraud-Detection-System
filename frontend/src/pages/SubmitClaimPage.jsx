import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { 
  ShieldCheck, 
  Send, 
  CheckCircle, 
  AlertTriangle, 
  ShieldAlert, 
  ArrowLeft, 
  HelpCircle,
  Sparkles
} from 'lucide-react';
import claimsApi from '../services/api';
import { SEEDED_POLICIES } from '../services/mockData';
import ScoreGauge from '../components/ScoreGauge';
import RiskBadge from '../components/RiskBadge';

const SubmitClaimPage = () => {
  const navigate = useNavigate();
  const [policies, setPolicies] = useState(SEEDED_POLICIES);
  const [loadingPolicies, setLoadingPolicies] = useState(false);
  const [submitting, setSubmitting] = useState(false);
  const [errors, setErrors] = useState({});
  const [submissionResult, setSubmissionResult] = useState(null);

  // Form State
  const [formData, setFormData] = useState({
    policyNumber: '',
    policyType: 'AUTO',
    claimType: 'ACCIDENT',
    incidentDate: new Date().toISOString().split('T')[0],
    incidentTime: '14:30',
    incidentLocation: 'Downtown Expressway',
    incidentDescription: 'Minor collision resulting in bumper scratch and headlight damage.',
    thirdPartyInvolved: false,
    thirdPartyName: '',
    thirdPartyContact: '',
    policeReportFiled: false,
    policeReportNumber: '',
    policeStationName: '',
    injuriesOrDeaths: false,
    injuredPersonName: '',
    injuryDeathType: '',
    injuredPersonAge: 30,
    claimantIsPolicyHolder: true,
    claimantName: '',
    relationship: 'SELF',
    contactPhone: '9876543210',
    contactEmail: 'claimant@example.com',
    claimAmount: '2500.00',
    driverLicense: '',
    vehicleRegistration: '',
    medicalDocumentsAvailable: false,
    declarationAccepted: true,
    consentAccepted: true,
    digitalSignatureOrOtp: 'OTP-987654'
  });

  useEffect(() => {
    fetchPolicies();
  }, []);

  const fetchPolicies = async () => {
    try {
      setLoadingPolicies(true);
      const res = await claimsApi.getPolicies();
      if (res.success && res.data && res.data.length > 0) {
        setPolicies(res.data);
      } else {
        setPolicies(SEEDED_POLICIES);
      }
    } catch (err) {
      console.warn('Failed to fetch policies from API, using seeded fallback:', err);
      setPolicies(SEEDED_POLICIES);
    } finally {
      setLoadingPolicies(false);
    }
  };

  const handleChange = (e) => {
    const { name, value, type, checked } = e.target;
    const val = type === 'checkbox' ? checked : value;
    setFormData(prev => ({
      ...prev,
      [name]: val
    }));

    if (errors[name]) {
      setErrors(prev => ({ ...prev, [name]: null }));
    }
  };

  const handlePolicySelect = (e) => {
    const selectedNumber = e.target.value;
    const selectedPolicy = policies.find(p => p.policyNumber === selectedNumber);

    if (selectedPolicy) {
      setFormData(prev => ({
        ...prev,
        policyNumber: selectedPolicy.policyNumber,
        policyType: selectedPolicy.policyType,
        claimantName: selectedPolicy.policyHolderName,
        contactPhone: selectedPolicy.policyHolderPhone || prev.contactPhone,
        contactEmail: selectedPolicy.policyHolderEmail || prev.contactEmail,
        driverLicense: selectedPolicy.driverLicenseNumber || prev.driverLicense,
        vehicleRegistration: selectedPolicy.vehicleRegistrationNumber || prev.vehicleRegistration
      }));
    } else {
      setFormData(prev => ({ ...prev, policyNumber: selectedNumber }));
    }
  };

  // Preset Demo Scenarios
  const loadDemoScenario = (scenarioType) => {
    if (scenarioType === 'HIGH_RISK') {
      const targetPolicy = policies.find(p => p.policyNumber === 'POL-AUTO-1001') || policies[0];
      setFormData({
        policyNumber: targetPolicy ? targetPolicy.policyNumber : 'POL-AUTO-1001',
        policyType: 'AUTO',
        claimType: 'VEHICLE_THEFT',
        incidentDate: new Date(Date.now() - 2 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
        incidentTime: '02:30', // Unusual time -> FD003
        incidentLocation: 'Overnight Unattended Garage',
        incidentDescription: 'Vehicle stolen from garage during overnight hours while unattended.',
        thirdPartyInvolved: true,
        thirdPartyName: 'Unidentified Suspect',
        thirdPartyContact: 'N/A',
        policeReportFiled: true,
        policeReportNumber: 'INVALID-9988', // Unverified -> FD006
        policeStationName: 'City Precinct',
        injuriesOrDeaths: false,
        injuredPersonName: '',
        injuryDeathType: '',
        injuredPersonAge: 30,
        claimantIsPolicyHolder: false, // Inconsistent -> FD008
        claimantName: 'Mark Doe',
        relationship: 'OTHER',
        contactPhone: '9876543211',
        contactEmail: 'mark.doe@example.com',
        claimAmount: '48000.00', // High amount vs sum insured -> FD007 & FD002
        driverLicense: 'DL-987654321',
        vehicleRegistration: 'KA-01-AB-1234',
        medicalDocumentsAvailable: false,
        declarationAccepted: true,
        consentAccepted: true,
        digitalSignatureOrOtp: 'OTP-DEMO-HIGH'
      });
    } else if (scenarioType === 'MEDIUM_RISK') {
      const targetPolicy = policies.find(p => p.policyNumber === 'POL-HLTH-2002') || policies[1];
      setFormData({
        policyNumber: targetPolicy ? targetPolicy.policyNumber : 'POL-HLTH-2002',
        policyType: 'HEALTH',
        claimType: 'MEDICAL',
        incidentDate: new Date(Date.now() - 65 * 24 * 60 * 60 * 1000).toISOString().split('T')[0], // Delayed > 60 days -> FD005
        incidentTime: '11:00',
        incidentLocation: 'St Jude Medical Center',
        incidentDescription: 'Specialized therapy treatment and follow-up hospital stay.',
        thirdPartyInvolved: false,
        thirdPartyName: '',
        thirdPartyContact: '',
        policeReportFiled: false,
        policeReportNumber: '',
        policeStationName: '',
        injuriesOrDeaths: true,
        injuredPersonName: 'Alice Smith',
        injuryDeathType: 'Physical Injury Therapy',
        injuredPersonAge: 34,
        claimantIsPolicyHolder: true,
        claimantName: 'Alice Smith',
        relationship: 'SELF',
        contactPhone: '9812345678',
        contactEmail: 'alice.smith@example.com',
        claimAmount: '45000.00',
        driverLicense: '',
        vehicleRegistration: '',
        medicalDocumentsAvailable: true,
        declarationAccepted: true,
        consentAccepted: true,
        digitalSignatureOrOtp: 'OTP-DEMO-MED'
      });
    } else {
      // Low risk scenario
      const targetPolicy = policies.find(p => p.policyNumber === 'POL-HOME-3003') || policies[2];
      setFormData({
        policyNumber: targetPolicy ? targetPolicy.policyNumber : 'POL-HOME-3003',
        policyType: 'HOME',
        claimType: 'PROPERTY_DAMAGE',
        incidentDate: new Date(Date.now() - 3 * 24 * 60 * 60 * 1000).toISOString().split('T')[0],
        incidentTime: '15:45',
        incidentLocation: 'Oakwood Residence',
        incidentDescription: 'Rainwater pipe leak causing minor kitchen floor water damage.',
        thirdPartyInvolved: false,
        thirdPartyName: '',
        thirdPartyContact: '',
        policeReportFiled: false,
        policeReportNumber: '',
        policeStationName: '',
        injuriesOrDeaths: false,
        injuredPersonName: '',
        injuryDeathType: '',
        injuredPersonAge: 35,
        claimantIsPolicyHolder: true,
        claimantName: 'Robert Johnson',
        relationship: 'SELF',
        contactPhone: '9988776655',
        contactEmail: 'robert.j@example.com',
        claimAmount: '12500.00',
        driverLicense: '',
        vehicleRegistration: '',
        medicalDocumentsAvailable: false,
        declarationAccepted: true,
        consentAccepted: true,
        digitalSignatureOrOtp: 'OTP-DEMO-LOW'
      });
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setErrors({});
    setSubmitting(true);

    try {
      const payload = {
        ...formData,
        claimAmount: parseFloat(formData.claimAmount) || 0,
        injuredPersonAge: parseInt(formData.injuredPersonAge, 10) || null
      };

      const res = await claimsApi.submitClaim(payload);
      if (res.success && res.data) {
        setSubmissionResult(res.data);
      }
    } catch (err) {
      if (err.response && err.response.data && err.response.data.errors) {
        const errMap = {};
        err.response.data.errors.forEach(item => {
          errMap[item.field] = item.message;
        });
        setErrors(errMap);
      } else if (err.response && err.response.data && err.response.data.message) {
        setErrors({ global: err.response.data.message });
      } else {
        setErrors({ global: 'Failed to submit claim. Please check network connection.' });
      }
    } finally {
      setSubmitting(false);
    }
  };

  if (submissionResult) {
    const analysis = submissionResult.fraudAnalysis;
    return (
      <div className="page-container">
        <div className="card" style={{ maxWidth: '850px', margin: '0 auto', padding: '2.5rem' }}>
          <div style={{ textAlign: 'center', marginBottom: '2rem' }}>
            <CheckCircle size={56} color="#10b981" style={{ marginBottom: '1rem' }} />
            <h1 style={{ fontSize: '2rem', color: '#0f172a' }}>CLAIM SUBMITTED</h1>
            <p style={{ color: '#64748b', fontSize: '1rem' }}>
              Your insurance claim has been received and processed through the Real-Time Fraud Rule Engine.
            </p>
            <div style={{ marginTop: '1rem', background: '#f8fafc', padding: '0.75rem 1.5rem', borderRadius: '8px', display: 'inline-block', border: '1px solid #e2e8f0' }}>
              <span style={{ fontSize: '0.85rem', color: '#64748b' }}>Claim Reference Number: </span>
              <strong style={{ fontSize: '1.2rem', color: '#2563eb' }}>{submissionResult.claimReferenceNumber}</strong>
            </div>
          </div>

          {/* Analysis Breakdown Box */}
          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(280px, 1fr))', gap: '1.5rem', marginBottom: '2rem' }}>
            <ScoreGauge score={analysis?.fraudScore || 0} riskLevel={analysis?.riskLevel} />

            <div style={{ background: '#f8fafc', padding: '1.5rem', borderRadius: '12px', border: '1px solid #e2e8f0', display: 'flex', flexDirection: 'column', justifyContent: 'center' }}>
              <div style={{ marginBottom: '1rem' }}>
                <span style={{ fontSize: '0.8rem', color: '#64748b', textTransform: 'uppercase' }}>Risk Classification</span>
                <div style={{ marginTop: '0.25rem' }}>
                  <RiskBadge riskLevel={analysis?.riskLevel} score={analysis?.fraudScore} />
                </div>
              </div>
              <div style={{ marginBottom: '1rem' }}>
                <span style={{ fontSize: '0.8rem', color: '#64748b', textTransform: 'uppercase' }}>Claim Status</span>
                <div style={{ fontWeight: '700', color: submissionResult.status === 'FLAGGED' ? '#ef4444' : '#2563eb' }}>
                  {submissionResult.status === 'FLAGGED' ? 'FLAGGED FOR INVESTIGATION' : submissionResult.status}
                </div>
              </div>
              {analysis?.alertSent && (
                <div className="alert-banner alert-banner-danger" style={{ margin: 0, padding: '0.6rem 0.8rem', fontSize: '0.8rem' }}>
                  <ShieldAlert size={16} /> Investigator alert generated & sent to email.
                </div>
              )}
            </div>
          </div>

          {/* Triggered Rules List */}
          <div style={{ marginBottom: '2rem' }}>
            <h3 style={{ fontSize: '1.1rem', marginBottom: '1rem', borderBottom: '1px solid #e2e8f0', paddingBottom: '0.5rem' }}>
              Fraud Analysis Breakdown & Triggered Rules
            </h3>

            {analysis?.ruleResults && analysis.ruleResults.filter(r => r.triggered).length > 0 ? (
              <div style={{ display: 'flex', flexDirection: 'column', gap: '0.75rem' }}>
                {analysis.ruleResults.filter(r => r.triggered).map((rule, idx) => (
                  <div key={idx} style={{ background: '#fff5f5', borderLeft: '4px solid #ef4444', padding: '1rem', borderRadius: '4px' }}>
                    <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '0.25rem' }}>
                      <strong style={{ color: '#991b1b' }}>[{rule.ruleCode}] {rule.ruleName}</strong>
                      <span style={{ fontSize: '0.75rem', fontWeight: '700', color: '#dc2626' }}>
                        Weight: {rule.weight} ({rule.severity})
                      </span>
                    </div>
                    <p style={{ fontSize: '0.875rem', color: '#7f1d1d', margin: '0.25rem 0' }}>
                      <strong>Reason:</strong> {rule.reason}
                    </p>
                    <p style={{ fontSize: '0.8rem', color: '#991b1b' }}>
                      <strong>Recommended Action:</strong> {rule.recommendedAction}
                    </p>
                  </div>
                ))}
              </div>
            ) : (
              <div style={{ background: '#f0fdf4', borderLeft: '4px solid #10b981', padding: '1rem', borderRadius: '4px', color: '#166534', fontSize: '0.9rem' }}>
                <CheckCircle size={18} style={{ verticalAlign: 'middle', marginRight: '0.5rem' }} />
                No automated fraud flags triggered. Claim meets clean baseline evaluation criteria.
              </div>
            )}
          </div>

          <div style={{ display: 'flex', gap: '1rem', justifyContent: 'center' }}>
            <button className="btn btn-secondary" onClick={() => setSubmissionResult(null)}>
              <ArrowLeft size={16} /> Submit Another Claim
            </button>
            <button className="btn btn-primary" onClick={() => navigate(`/claims/${submissionResult.id}`)}>
              View Full Claim Details
            </button>
          </div>
        </div>
      </div>
    );
  }

  return (
    <div className="page-container">
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '1.5rem' }}>
        <div>
          <h1 className="page-title">Submit Insurance Claim</h1>
          <p className="page-subtitle">Complete policyholder claim form with real-time validation & fraud evaluation</p>
        </div>

        {/* Demo Scenario Quick-Fill Buttons */}
        <div style={{ display: 'flex', gap: '0.5rem' }}>
          <button type="button" className="btn btn-outline" style={{ fontSize: '0.8rem' }} onClick={() => loadDemoScenario('LOW_RISK')}>
            <Sparkles size={14} color="#10b981" /> Fill Low Risk Demo
          </button>
          <button type="button" className="btn btn-outline" style={{ fontSize: '0.8rem' }} onClick={() => loadDemoScenario('MEDIUM_RISK')}>
            <Sparkles size={14} color="#f59e0b" /> Fill Medium Risk Demo
          </button>
          <button type="button" className="btn btn-danger" style={{ fontSize: '0.8rem' }} onClick={() => loadDemoScenario('HIGH_RISK')}>
            <ShieldAlert size={14} /> Fill High Risk Demo
          </button>
        </div>
      </div>

      {errors.global && (
        <div className="alert-banner alert-banner-danger">
          <AlertTriangle size={20} />
          <div>{errors.global}</div>
        </div>
      )}

      <form onSubmit={handleSubmit}>
        {/* SECTION 1: POLICY INFORMATION */}
        <div className="card">
          <div className="card-header">
            <h3 className="card-title">Section 1: Policy Information</h3>
          </div>
          <div className="form-grid">
            <div className="form-group">
              <label className="form-label required">Select / Enter Policy Number</label>
              <select 
                className="form-control" 
                value={formData.policyNumber} 
                onChange={handlePolicySelect}
              >
                <option value="">-- Choose Seeded Policy --</option>
                {policies.map(p => (
                  <option key={p.id || p.policyNumber} value={p.policyNumber}>
                    {p.policyNumber}
                  </option>
                ))}
              </select>
              {errors.policyNumber && <span className="invalid-feedback">{errors.policyNumber}</span>}
            </div>

            <div className="form-group">
              <label className="form-label required">Policy Type</label>
              <select className="form-control" name="policyType" value={formData.policyType} onChange={handleChange}>
                <option value="HEALTH">HEALTH</option>
                <option value="AUTO">AUTO</option>
                <option value="HOME">HOME</option>
              </select>
            </div>
          </div>
        </div>

        {/* SECTION 2: INCIDENT INFORMATION */}
        <div className="card">
          <div className="card-header">
            <h3 className="card-title">Section 2: Incident Details</h3>
          </div>
          <div className="form-grid">
            <div className="form-group">
              <label className="form-label required">Nature of Claim</label>
              <select className="form-control" name="claimType" value={formData.claimType} onChange={handleChange}>
                <option value="ACCIDENT">ACCIDENT</option>
                <option value="THEFT">THEFT</option>
                <option value="MEDICAL">MEDICAL</option>
                <option value="NATURAL_DISASTER">NATURAL_DISASTER</option>
                <option value="VEHICLE_THEFT">VEHICLE_THEFT</option>
                <option value="PROPERTY_DAMAGE">PROPERTY_DAMAGE</option>
                <option value="OTHER">OTHER</option>
              </select>
            </div>

            <div className="form-group">
              <label className="form-label required">Incident Date</label>
              <input type="date" className="form-control" name="incidentDate" value={formData.incidentDate} onChange={handleChange} required />
              {errors.incidentDate && <span className="invalid-feedback">{errors.incidentDate}</span>}
            </div>

            <div className="form-group">
              <label className="form-label">Incident Time (HH:mm)</label>
              <input type="text" className="form-control" name="incidentTime" value={formData.incidentTime} onChange={handleChange} placeholder="e.g. 14:30 or 02:30" />
            </div>

            <div className="form-group">
              <label className="form-label required">Incident Location</label>
              <input type="text" className="form-control" name="incidentLocation" value={formData.incidentLocation} onChange={handleChange} required />
              {errors.incidentLocation && <span className="invalid-feedback">{errors.incidentLocation}</span>}
            </div>

            <div className="form-group full-width">
              <label className="form-label required">Incident Description (15 - 500 characters)</label>
              <textarea className="form-control" name="incidentDescription" rows="3" value={formData.incidentDescription} onChange={handleChange} required />
              {errors.incidentDescription && <span className="invalid-feedback">{errors.incidentDescription}</span>}
            </div>
          </div>
        </div>

        {/* SECTION 3 & 4: THIRD PARTY & POLICE REPORT */}
        <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(400px, 1fr))', gap: '1.5rem' }}>
          {/* Third Party */}
          <div className="card">
            <div className="card-header">
              <h3 className="card-title">Section 3: Third Party Involvement</h3>
            </div>
            <div className="form-group" style={{ marginBottom: '1rem' }}>
              <label className="form-label required">Was a Third Party Involved?</label>
              <select 
                className="form-control" 
                name="thirdPartyInvolved" 
                value={formData.thirdPartyInvolved ? 'YES' : 'NO'} 
                onChange={(e) => setFormData(prev => ({ ...prev, thirdPartyInvolved: e.target.value === 'YES' }))}
              >
                <option value="NO">NO</option>
                <option value="YES">YES</option>
              </select>
            </div>

            {formData.thirdPartyInvolved && (
              <div className="form-grid">
                <div className="form-group">
                  <label className="form-label required">Third Party Name</label>
                  <input type="text" className="form-control" name="thirdPartyName" value={formData.thirdPartyName} onChange={handleChange} />
                  {errors.thirdPartyName && <span className="invalid-feedback">{errors.thirdPartyName}</span>}
                </div>
                <div className="form-group">
                  <label className="form-label required">Third Party Contact</label>
                  <input type="text" className="form-control" name="thirdPartyContact" value={formData.thirdPartyContact} onChange={handleChange} />
                  {errors.thirdPartyContact && <span className="invalid-feedback">{errors.thirdPartyContact}</span>}
                </div>
              </div>
            )}
          </div>

          {/* Police Report */}
          <div className="card">
            <div className="card-header">
              <h3 className="card-title">Section 4: Police Report Details</h3>
            </div>
            <div className="form-group" style={{ marginBottom: '1rem' }}>
              <label className="form-label required">Was a Police Report Filed?</label>
              <select 
                className="form-control" 
                name="policeReportFiled" 
                value={formData.policeReportFiled ? 'YES' : 'NO'} 
                onChange={(e) => setFormData(prev => ({ ...prev, policeReportFiled: e.target.value === 'YES' }))}
              >
                <option value="NO">NO</option>
                <option value="YES">YES</option>
              </select>
            </div>

            {formData.policeReportFiled && (
              <div className="form-grid">
                <div className="form-group">
                  <label className="form-label required">Police Report Number</label>
                  <input type="text" className="form-control" name="policeReportNumber" value={formData.policeReportNumber} onChange={handleChange} placeholder="e.g. VALID-12345 or INVALID-9988" />
                  <span style={{ fontSize: '0.75rem', color: '#64748b' }}>Demo rule: Numbers starting with 'VALID' pass verification</span>
                  {errors.policeReportNumber && <span className="invalid-feedback">{errors.policeReportNumber}</span>}
                </div>
                <div className="form-group">
                  <label className="form-label required">Police Station Name</label>
                  <input type="text" className="form-control" name="policeStationName" value={formData.policeStationName} onChange={handleChange} placeholder="Central Precinct" />
                  {errors.policeStationName && <span className="invalid-feedback">{errors.policeStationName}</span>}
                </div>
              </div>
            )}
          </div>
        </div>

        {/* SECTION 5 & 6: INJURIES & CLAIMANT */}
        <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(400px, 1fr))', gap: '1.5rem' }}>
          {/* Injuries */}
          <div className="card">
            <div className="card-header">
              <h3 className="card-title">Section 5: Injuries / Deaths</h3>
            </div>
            <div className="form-group" style={{ marginBottom: '1rem' }}>
              <label className="form-label required">Any Injuries or Deaths Reported?</label>
              <select 
                className="form-control" 
                name="injuriesOrDeaths" 
                value={formData.injuriesOrDeaths ? 'YES' : 'NO'} 
                onChange={(e) => setFormData(prev => ({ ...prev, injuriesOrDeaths: e.target.value === 'YES' }))}
              >
                <option value="NO">NO</option>
                <option value="YES">YES</option>
              </select>
            </div>

            {formData.injuriesOrDeaths && (
              <div className="form-grid">
                <div className="form-group">
                  <label className="form-label required">Person Name</label>
                  <input type="text" className="form-control" name="injuredPersonName" value={formData.injuredPersonName} onChange={handleChange} />
                </div>
                <div className="form-group">
                  <label className="form-label required">Injury/Death Type</label>
                  <input type="text" className="form-control" name="injuryDeathType" value={formData.injuryDeathType} onChange={handleChange} />
                </div>
                <div className="form-group">
                  <label className="form-label">Age</label>
                  <input type="number" className="form-control" name="injuredPersonAge" value={formData.injuredPersonAge} onChange={handleChange} />
                </div>
              </div>
            )}
          </div>

          {/* Claimant */}
          <div className="card">
            <div className="card-header">
              <h3 className="card-title">Section 6: Claimant Information</h3>
            </div>
            <div className="form-group" style={{ marginBottom: '1rem' }}>
              <label className="form-label required">Is Claimant the Primary Policyholder?</label>
              <select 
                className="form-control" 
                name="claimantIsPolicyHolder" 
                value={formData.claimantIsPolicyHolder ? 'YES' : 'NO'} 
                onChange={(e) => setFormData(prev => ({ ...prev, claimantIsPolicyHolder: e.target.value === 'YES' }))}
              >
                <option value="YES">YES</option>
                <option value="NO">NO</option>
              </select>
            </div>

            <div className="form-grid">
              <div className="form-group">
                <label className="form-label required">Claimant Name</label>
                <input type="text" className="form-control" name="claimantName" value={formData.claimantName} onChange={handleChange} required />
                {errors.claimantName && <span className="invalid-feedback">{errors.claimantName}</span>}
              </div>
              <div className="form-group">
                <label className="form-label required">Relationship to Policyholder</label>
                <select className="form-control" name="relationship" value={formData.relationship} onChange={handleChange}>
                  <option value="SELF">SELF</option>
                  <option value="SPOUSE">SPOUSE</option>
                  <option value="CHILD">CHILD</option>
                  <option value="PARENT">PARENT</option>
                  <option value="OTHER">OTHER</option>
                </select>
              </div>
              <div className="form-group">
                <label className="form-label required">Contact Phone (10 Digits)</label>
                <input type="text" className="form-control" name="contactPhone" value={formData.contactPhone} onChange={handleChange} required />
                {errors.contactPhone && <span className="invalid-feedback">{errors.contactPhone}</span>}
              </div>
              <div className="form-group">
                <label className="form-label required">Contact Email</label>
                <input type="email" className="form-control" name="contactEmail" value={formData.contactEmail} onChange={handleChange} required />
                {errors.contactEmail && <span className="invalid-feedback">{errors.contactEmail}</span>}
              </div>
            </div>
          </div>
        </div>

        {/* SECTION 7: FINANCIAL & CONDITIONAL AUTO FIELDS */}
        <div className="card">
          <div className="card-header">
            <h3 className="card-title">Section 7: Financial & Policy Specific Data</h3>
          </div>
          <div className="form-grid">
            <div className="form-group">
              <label className="form-label required">Claim Amount ($)</label>
              <input type="number" step="0.01" className="form-control" name="claimAmount" value={formData.claimAmount} onChange={handleChange} required />
              {errors.claimAmount && <span className="invalid-feedback">{errors.claimAmount}</span>}
            </div>

            {formData.policyType === 'AUTO' && (
              <>
                <div className="form-group">
                  <label className="form-label required">Driver License Number (AUTO Policy)</label>
                  <input type="text" className="form-control" name="driverLicense" value={formData.driverLicense} onChange={handleChange} />
                  {errors.driverLicense && <span className="invalid-feedback">{errors.driverLicense}</span>}
                </div>
                <div className="form-group">
                  <label className="form-label required">Vehicle Registration Number (AUTO Policy)</label>
                  <input type="text" className="form-control" name="vehicleRegistration" value={formData.vehicleRegistration} onChange={handleChange} />
                  {errors.vehicleRegistration && <span className="invalid-feedback">{errors.vehicleRegistration}</span>}
                </div>
              </>
            )}

            <div className="form-group" style={{ justifyContent: 'center' }}>
              <label className="form-checkbox">
                <input 
                  type="checkbox" 
                  name="medicalDocumentsAvailable" 
                  checked={formData.medicalDocumentsAvailable} 
                  onChange={handleChange} 
                />
                <span>Medical bills and hospital documentation available for verification</span>
              </label>
            </div>
          </div>
        </div>

        {/* SECTION 8: DECLARATION & CONSENT */}
        <div className="card">
          <div className="card-header">
            <h3 className="card-title">Section 8: Legal Declaration & Data Sharing Consent</h3>
          </div>
          <div style={{ display: 'flex', flexDirection: 'column', gap: '1rem' }}>
            <label className="form-checkbox">
              <input 
                type="checkbox" 
                name="declarationAccepted" 
                checked={formData.declarationAccepted} 
                onChange={handleChange} 
                required 
              />
              <span>
                I hereby declare that all information provided in this claim submission is true, accurate, and complete to the best of my knowledge.
              </span>
            </label>
            {errors.declarationAccepted && <span className="invalid-feedback">{errors.declarationAccepted}</span>}

            <label className="form-checkbox">
              <input 
                type="checkbox" 
                name="consentAccepted" 
                checked={formData.consentAccepted} 
                onChange={handleChange} 
                required 
              />
              <span>
                I consent to data sharing, automated real-time fraud scoring checks, and background verification with law enforcement databases.
              </span>
            </label>
            {errors.consentAccepted && <span className="invalid-feedback">{errors.consentAccepted}</span>}

            <div className="form-group" style={{ maxWidth: '300px', marginTop: '0.5rem' }}>
              <label className="form-label">Digital Signature / OTP Verification Code</label>
              <input type="text" className="form-control" name="digitalSignatureOrOtp" value={formData.digitalSignatureOrOtp} onChange={handleChange} />
            </div>
          </div>
        </div>

        {/* Submit Actions */}
        <div style={{ display: 'flex', justifyContent: 'flex-end', gap: '1rem', marginBottom: '3rem' }}>
          <button type="button" className="btn btn-secondary" onClick={() => navigate('/')}>
            Cancel
          </button>
          <button type="submit" className="btn btn-primary" style={{ padding: '0.75rem 2rem' }} disabled={submitting}>
            {submitting ? 'Running Fraud Analysis Engine...' : (
              <>
                <Send size={18} /> Submit Claim & Run Fraud Analysis
              </>
            )}
          </button>
        </div>
      </form>
    </div>
  );
};

export default SubmitClaimPage;
