import React, { useState, useEffect } from 'react';
import { useParams, Link } from 'react-router-dom';
import { 
  ArrowLeft, 
  ShieldAlert, 
  ShieldCheck, 
  FileText, 
  User, 
  MapPin, 
  Clock, 
  DollarSign, 
  CheckCircle, 
  AlertCircle,
  Mail
} from 'lucide-react';
import claimsApi from '../services/api';
import ScoreGauge from '../components/ScoreGauge';
import RiskBadge from '../components/RiskBadge';

const ClaimDetailsPage = () => {
  const { id } = useParams();
  const [claim, setClaim] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    fetchClaimDetails();
  }, [id]);

  const fetchClaimDetails = async () => {
    try {
      setLoading(true);
      const res = await claimsApi.getClaimById(id);
      if (res.success && res.data) {
        setClaim(res.data);
      } else {
        setError('Claim not found.');
      }
    } catch (err) {
      setError('Failed to fetch claim details.');
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return (
      <div className="page-container" style={{ textAlign: 'center', padding: '4rem' }}>
        <p style={{ color: '#64748b' }}>Loading detailed claim records...</p>
      </div>
    );
  }

  if (error || !claim) {
    return (
      <div className="page-container">
        <div className="card" style={{ textAlign: 'center', padding: '3rem' }}>
          <AlertCircle size={48} color="#ef4444" style={{ marginBottom: '1rem' }} />
          <h3>{error || 'Claim Not Found'}</h3>
          <Link to="/claims" className="btn btn-primary" style={{ marginTop: '1rem' }}>
            Back to Registry
          </Link>
        </div>
      </div>
    );
  }

  const analysis = claim.fraudAnalysis;

  return (
    <div className="page-container">
      <div style={{ display: 'flex', alignItems: 'center', gap: '1rem', marginBottom: '1.5rem' }}>
        <Link to="/claims" className="btn btn-outline" style={{ padding: '0.4rem 0.8rem' }}>
          <ArrowLeft size={16} /> Back to Registry
        </Link>
        <div>
          <h1 className="page-title" style={{ margin: 0 }}>
            Claim Reference: {claim.claimReferenceNumber}
          </h1>
          <span style={{ fontSize: '0.85rem', color: '#64748b' }}>
            Submitted on {new Date(claim.createdAt).toLocaleString()}
          </span>
        </div>
      </div>

      {/* Top Banner if High Risk */}
      {analysis?.fraudScore > 75 && (
        <div className="alert-banner alert-banner-danger">
          <ShieldAlert size={24} />
          <div style={{ flex: 1 }}>
            <strong>HIGH-RISK FRAUD ALERT DETECTED!</strong> This claim score is {analysis.fraudScore}/100. Automatic email notification alert was dispatched to investigator team.
          </div>
          <span style={{ fontSize: '0.8rem', fontWeight: '700', textTransform: 'uppercase' }}>
            ALERT STATUS: {analysis?.alertSent ? 'SENT' : 'DISPATCHED'}
          </span>
        </div>
      )}

      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(320px, 1fr))', gap: '1.5rem' }}>
        {/* LEFT COLUMN: CLAIM DETAILS */}
        <div style={{ display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
          {/* Policy Information */}
          <div className="card">
            <div className="card-header">
              <h3 className="card-title">Policy & Coverage Overview</h3>
            </div>
            <div className="form-grid">
              <div>
                <span className="form-label">Policy Number</span>
                <p style={{ fontWeight: '700', color: '#2563eb' }}>{claim.policyNumber}</p>
              </div>
              <div>
                <span className="form-label">Policy Type</span>
                <p style={{ fontWeight: '600' }}>{claim.policyType}</p>
              </div>
              <div>
                <span className="form-label">Claim Type</span>
                <p style={{ fontWeight: '600' }}>{claim.claimType}</p>
              </div>
              <div>
                <span className="form-label">Claim Amount</span>
                <p style={{ fontWeight: '800', color: '#0f172a', fontSize: '1.1rem' }}>
                  ${Number(claim.claimAmount).toLocaleString()}
                </p>
              </div>
            </div>
          </div>

          {/* Incident Information */}
          <div className="card">
            <div className="card-header">
              <h3 className="card-title">Incident Details</h3>
            </div>
            <div style={{ display: 'flex', flexDirection: 'column', gap: '1rem' }}>
              <div style={{ display: 'flex', gap: '2rem' }}>
                <div>
                  <span className="form-label">Incident Date</span>
                  <p>{claim.incidentDate}</p>
                </div>
                <div>
                  <span className="form-label">Incident Time</span>
                  <p>{claim.incidentTime || 'N/A'}</p>
                </div>
                <div>
                  <span className="form-label">Location</span>
                  <p>{claim.incidentLocation}</p>
                </div>
              </div>

              <div>
                <span className="form-label">Description</span>
                <p style={{ background: '#f8fafc', padding: '0.75rem', borderRadius: '6px', fontSize: '0.9rem', color: '#334155' }}>
                  {claim.incidentDescription}
                </p>
              </div>
            </div>
          </div>

          {/* Claimant & Third Party Details */}
          <div className="card">
            <div className="card-header">
              <h3 className="card-title">Claimant & Third Party Information</h3>
            </div>
            <div className="form-grid">
              <div>
                <span className="form-label">Claimant Name</span>
                <p style={{ fontWeight: '600' }}>{claim.claimantName}</p>
              </div>
              <div>
                <span className="form-label">Relationship to Policyholder</span>
                <p>{claim.relationship}</p>
              </div>
              <div>
                <span className="form-label">Contact Phone</span>
                <p>{claim.contactPhone}</p>
              </div>
              <div>
                <span className="form-label">Contact Email</span>
                <p>{claim.contactEmail}</p>
              </div>

              {claim.thirdPartyInvolved && (
                <>
                  <div>
                    <span className="form-label">Third Party Name</span>
                    <p style={{ color: '#dc2626', fontWeight: '600' }}>{claim.thirdPartyName}</p>
                  </div>
                  <div>
                    <span className="form-label">Third Party Contact</span>
                    <p>{claim.thirdPartyContact}</p>
                  </div>
                </>
              )}

              {claim.policeReportFiled && (
                <>
                  <div>
                    <span className="form-label">Police Report Number</span>
                    <p style={{ fontWeight: '700' }}>{claim.policeReportNumber}</p>
                  </div>
                  <div>
                    <span className="form-label">Police Station</span>
                    <p>{claim.policeStationName}</p>
                  </div>
                </>
              )}
            </div>
          </div>
        </div>

        {/* RIGHT COLUMN: FRAUD SCORE ENGINE ANALYSIS */}
        <div style={{ display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
          <ScoreGauge score={analysis?.fraudScore || 0} riskLevel={analysis?.riskLevel} />

          {/* Analysis Summary Box */}
          <div className="card">
            <div className="card-header">
              <h3 className="card-title">Fraud Risk Classification</h3>
              <RiskBadge riskLevel={analysis?.riskLevel} score={analysis?.fraudScore} />
            </div>

            <div style={{ marginBottom: '1rem' }}>
              <span className="form-label">Overall Evaluation Summary</span>
              <p style={{ fontSize: '0.875rem', color: '#475569', marginTop: '0.25rem' }}>
                {analysis?.overallReason || 'Evaluation pending.'}
              </p>
            </div>

            <div style={{ marginBottom: '1rem' }}>
              <span className="form-label">Recommended Investigator Action</span>
              <p style={{ fontSize: '0.875rem', fontWeight: '700', color: '#2563eb', marginTop: '0.25rem' }}>
                {analysis?.recommendedAction || 'Standard processing'}
              </p>
            </div>

            <div style={{ fontSize: '0.75rem', color: '#94a3b8', borderTop: '1px solid #f1f5f9', paddingTop: '0.5rem' }}>
              Analysis Executed At: {analysis?.analyzedAt ? new Date(analysis.analyzedAt).toLocaleString() : 'N/A'}
            </div>
          </div>

          {/* Triggered Fraud Rules Card */}
          <div className="card">
            <div className="card-header">
              <h3 className="card-title">Evaluated Fraud Rules</h3>
            </div>

            {analysis?.ruleResults && analysis.ruleResults.length > 0 ? (
              <div style={{ display: 'flex', flexDirection: 'column', gap: '0.75rem' }}>
                {analysis.ruleResults.map((rule, idx) => (
                  <div 
                    key={idx} 
                    style={{ 
                      padding: '0.875rem', 
                      borderRadius: '6px', 
                      background: rule.triggered ? '#fff5f5' : '#f8fafc',
                      borderLeft: `4px solid ${rule.triggered ? '#ef4444' : '#cbd5e1'}` 
                    }}
                  >
                    <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
                      <span style={{ fontWeight: '700', fontSize: '0.85rem', color: rule.triggered ? '#991b1b' : '#334155' }}>
                        [{rule.ruleCode}] {rule.ruleName}
                      </span>
                      <span className={`badge ${rule.triggered ? 'badge-high' : 'badge-status'}`} style={{ fontSize: '0.65rem' }}>
                        {rule.triggered ? 'TRIGGERED' : 'PASSED'}
                      </span>
                    </div>
                    <p style={{ fontSize: '0.8rem', color: rule.triggered ? '#7f1d1d' : '#64748b', marginTop: '0.35rem' }}>
                      {rule.reason}
                    </p>
                  </div>
                ))}
              </div>
            ) : (
              <p style={{ color: '#94a3b8', fontSize: '0.85rem' }}>No rule logs available.</p>
            )}
          </div>
        </div>
      </div>
    </div>
  );
};

export default ClaimDetailsPage;
