import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { 
  FileText, 
  ShieldAlert, 
  AlertTriangle, 
  ShieldCheck, 
  Clock, 
  Eye, 
  PlusCircle, 
  ArrowRight 
} from 'lucide-react';
import claimsApi from '../services/api';
import StatCard from '../components/StatCard';
import RiskBadge from '../components/RiskBadge';

const DashboardPage = () => {
  const [summary, setSummary] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchSummary();
  }, []);

  const fetchSummary = async () => {
    try {
      setLoading(true);
      const res = await claimsApi.getDashboardSummary();
      if (res.success) {
        setSummary(res.data);
      }
    } catch (err) {
      console.error('Failed to load dashboard summary:', err);
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return (
      <div className="page-container" style={{ textAlign: 'center', padding: '4rem' }}>
        <p style={{ color: '#64748b', fontSize: '1.1rem' }}>Loading Fraud Detection Dashboard...</p>
      </div>
    );
  }

  return (
    <div className="page-container">
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '1.5rem' }}>
        <div>
          <h1 className="page-title">Fraud Operations Dashboard</h1>
          <p className="page-subtitle">Real-time insurance claims monitoring and automated fraud risk assessment</p>
        </div>
        <Link to="/submit-claim" className="btn btn-primary">
          <PlusCircle size={18} /> Submit New Claim
        </Link>
      </div>

      {summary?.highRiskClaims > 0 && (
        <div className="alert-banner alert-banner-danger">
          <ShieldAlert size={24} />
          <div style={{ flex: 1 }}>
            <strong>High-Risk Alert Queue Active!</strong> {summary.highRiskClaims} claim(s) triggered high fraud scores (&gt;75) requiring urgent manual investigator review.
          </div>
          <Link to="/investigations" className="btn btn-danger" style={{ fontSize: '0.8rem', padding: '0.4rem 0.8rem' }}>
            Review Queue <ArrowRight size={14} />
          </Link>
        </div>
      )}

      {/* Metric Cards Grid */}
      <div className="form-grid" style={{ marginBottom: '2rem' }}>
        <StatCard
          title="Total Claims"
          value={summary?.totalClaims || 0}
          icon={FileText}
          color="blue"
          subtitle="All filed insurance claims"
        />
        <StatCard
          title="High Risk Claims"
          value={summary?.highRiskClaims || 0}
          icon={ShieldAlert}
          color="red"
          subtitle="Score > 75 (Alert Sent)"
        />
        <StatCard
          title="Medium Risk Claims"
          value={summary?.mediumRiskClaims || 0}
          icon={AlertTriangle}
          color="yellow"
          subtitle="Score 50 - 74 (Review)"
        />
        <StatCard
          title="Low Risk Claims"
          value={summary?.lowRiskClaims || 0}
          icon={ShieldCheck}
          color="green"
          subtitle="Score < 50 (Clean)"
        />
        <StatCard
          title="Pending Review"
          value={summary?.pendingInvestigations || 0}
          icon={Clock}
          color="purple"
          subtitle="Flagged or in review"
        />
      </div>

      {/* Tables Row */}
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(500px, 1fr))', gap: '1.5rem' }}>
        {/* Recent Claims Table */}
        <div className="card">
          <div className="card-header">
            <h3 className="card-title">Recent Claim Submissions</h3>
            <Link to="/claims" style={{ fontSize: '0.85rem', fontWeight: '600' }}>View All ({summary?.totalClaims || 0})</Link>
          </div>
          <div className="table-responsive">
            <table className="data-table">
              <thead>
                <tr>
                  <th>Claim Ref</th>
                  <th>Policy No</th>
                  <th>Type</th>
                  <th>Amount</th>
                  <th>Risk Level</th>
                  <th>Action</th>
                </tr>
              </thead>
              <tbody>
                {summary?.recentClaims && summary.recentClaims.length > 0 ? (
                  summary.recentClaims.map((claim) => (
                    <tr key={claim.id}>
                      <td style={{ fontWeight: '600', color: '#2563eb' }}>{claim.claimReferenceNumber}</td>
                      <td>{claim.policyNumber}</td>
                      <td>{claim.claimType}</td>
                      <td>${Number(claim.claimAmount).toLocaleString()}</td>
                      <td>
                        <RiskBadge 
                          riskLevel={claim.fraudAnalysis?.riskLevel} 
                          score={claim.fraudAnalysis?.fraudScore} 
                        />
                      </td>
                      <td>
                        <Link to={`/claims/${claim.id}`} className="btn btn-outline" style={{ padding: '0.3rem 0.6rem', fontSize: '0.75rem' }}>
                          <Eye size={14} /> View
                        </Link>
                      </td>
                    </tr>
                  ))
                ) : (
                  <tr>
                    <td colSpan="6" style={{ textAlign: 'center', color: '#94a3b8' }}>No claims recorded yet.</td>
                  </tr>
                )}
              </tbody>
            </table>
          </div>
        </div>

        {/* High Risk Queue Preview */}
        <div className="card">
          <div className="card-header">
            <h3 className="card-title" style={{ color: '#991b1b', display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
              <ShieldAlert size={18} /> High-Risk Priority Queue
            </h3>
            <Link to="/investigations" style={{ fontSize: '0.85rem', fontWeight: '600', color: '#dc2626' }}>Open Investigator Queue</Link>
          </div>
          <div className="table-responsive">
            <table className="data-table">
              <thead>
                <tr>
                  <th>Claim Ref</th>
                  <th>Policy No</th>
                  <th>Score</th>
                  <th>Triggered Reasons</th>
                  <th>Action</th>
                </tr>
              </thead>
              <tbody>
                {summary?.highRiskClaimsList && summary.highRiskClaimsList.length > 0 ? (
                  summary.highRiskClaimsList.map((claim) => (
                    <tr key={claim.id}>
                      <td style={{ fontWeight: '600', color: '#dc2626' }}>{claim.claimReferenceNumber}</td>
                      <td>{claim.policyNumber}</td>
                      <td>
                        <span style={{ fontWeight: '800', color: '#ef4444' }}>
                          {claim.fraudAnalysis?.fraudScore} / 100
                        </span>
                      </td>
                      <td style={{ fontSize: '0.8rem', color: '#64748b', maxWidth: '200px', whiteSpace: 'nowrap', overflow: 'hidden', textOverflow: 'ellipsis' }}>
                        {claim.fraudAnalysis?.overallReason || 'Multiple fraud flags'}
                      </td>
                      <td>
                        <Link to={`/claims/${claim.id}`} className="btn btn-danger" style={{ padding: '0.3rem 0.6rem', fontSize: '0.75rem' }}>
                          Investigate
                        </Link>
                      </td>
                    </tr>
                  ))
                ) : (
                  <tr>
                    <td colSpan="5" style={{ textAlign: 'center', color: '#94a3b8' }}>No high-risk claims currently queued.</td>
                  </tr>
                )}
              </tbody>
            </table>
          </div>
        </div>
      </div>
    </div>
  );
};

export default DashboardPage;
