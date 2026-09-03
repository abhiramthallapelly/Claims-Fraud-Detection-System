import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { ShieldAlert, RefreshCw, Eye, AlertCircle } from 'lucide-react';
import claimsApi from '../services/api';
import RiskBadge from '../components/RiskBadge';

const HighRiskPage = () => {
  const [highRiskClaims, setHighRiskClaims] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchHighRiskQueue();
  }, []);

  const fetchHighRiskQueue = async () => {
    try {
      setLoading(true);
      const res = await claimsApi.getHighRiskClaims();
      if (res.success && res.data) {
        setHighRiskClaims(res.data);
      }
    } catch (err) {
      console.error('Failed to load high risk claims queue:', err);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="page-container">
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '1.5rem' }}>
        <div>
          <h1 className="page-title" style={{ color: '#991b1b', display: 'flex', alignItems: 'center', gap: '0.6rem' }}>
            <ShieldAlert size={28} /> High-Risk Claims Investigation Queue
          </h1>
          <p className="page-subtitle">Priority queue for insurance claims with fraud scores &gt; 75 requiring formal fraud investigation</p>
        </div>
        <button className="btn btn-outline" onClick={fetchHighRiskQueue}>
          <RefreshCw size={16} /> Refresh Queue
        </button>
      </div>

      <div className="alert-banner alert-banner-danger">
        <ShieldAlert size={20} />
        <div>
          <strong>Investigator Workflow Protocol:</strong> All claims in this queue have triggered high-severity fraud rules. Review complete police verification, policyholder identity, and claim amount ratios before approving or rejecting.
        </div>
      </div>

      <div className="card" style={{ padding: 0 }}>
        <div className="table-responsive">
          <table className="data-table">
            <thead>
              <tr>
                <th>Claim Reference</th>
                <th>Policy Number</th>
                <th>Claim Type</th>
                <th>Incident Date</th>
                <th>Claim Amount</th>
                <th>Fraud Score</th>
                <th>Risk Level</th>
                <th>Status</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {loading ? (
                <tr>
                  <td colSpan="9" style={{ textAlign: 'center', padding: '3rem' }}>
                    Loading high risk queue...
                  </td>
                </tr>
              ) : highRiskClaims.length > 0 ? (
                highRiskClaims.map((claim) => (
                  <tr key={claim.id}>
                    <td style={{ fontWeight: '700', color: '#dc2626' }}>
                      {claim.claimReferenceNumber}
                    </td>
                    <td>{claim.policyNumber}</td>
                    <td>{claim.claimType}</td>
                    <td>{claim.incidentDate}</td>
                    <td style={{ fontWeight: '700' }}>${Number(claim.claimAmount).toLocaleString()}</td>
                    <td>
                      <span style={{ fontWeight: '800', color: '#ef4444', fontSize: '1.05rem' }}>
                        {claim.fraudAnalysis?.fraudScore ?? 0} / 100
                      </span>
                    </td>
                    <td>
                      <RiskBadge 
                        riskLevel={claim.fraudAnalysis?.riskLevel || 'HIGH'} 
                        score={claim.fraudAnalysis?.fraudScore || 80} 
                      />
                    </td>
                    <td>
                      <span className="badge badge-high">
                        {claim.status}
                      </span>
                    </td>
                    <td>
                      <Link to={`/claims/${claim.id}`} className="btn btn-danger" style={{ padding: '0.35rem 0.75rem', fontSize: '0.8rem' }}>
                        <Eye size={14} /> Open Investigation
                      </Link>
                    </td>
                  </tr>
                ))
              ) : (
                <tr>
                  <td colSpan="9" style={{ textAlign: 'center', padding: '3rem', color: '#94a3b8' }}>
                    No high-risk claims currently queued for investigation.
                  </td>
                </tr>
              )}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
};

export default HighRiskPage;
