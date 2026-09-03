import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { Search, Filter, Eye, RefreshCw, FileText } from 'lucide-react';
import claimsApi from '../services/api';
import RiskBadge from '../components/RiskBadge';

const ClaimsListPage = () => {
  const [claims, setClaims] = useState([]);
  const [loading, setLoading] = useState(true);
  const [searchTerm, setSearchTerm] = useState('');
  const [riskFilter, setRiskFilter] = useState('ALL');
  const [statusFilter, setStatusFilter] = useState('ALL');

  useEffect(() => {
    fetchClaims();
  }, []);

  const fetchClaims = async () => {
    try {
      setLoading(true);
      const res = await claimsApi.getAllClaims();
      if (res.success && res.data) {
        setClaims(res.data);
      }
    } catch (err) {
      console.error('Failed to load claims list:', err);
    } finally {
      setLoading(false);
    }
  };

  const filteredClaims = claims.filter(claim => {
    const matchesSearch = 
      claim.claimReferenceNumber.toLowerCase().includes(searchTerm.toLowerCase()) ||
      claim.policyNumber.toLowerCase().includes(searchTerm.toLowerCase()) ||
      claim.claimantName.toLowerCase().includes(searchTerm.toLowerCase());

    const risk = claim.fraudAnalysis?.riskLevel || 'LOW';
    const matchesRisk = riskFilter === 'ALL' || risk === riskFilter;
    const matchesStatus = statusFilter === 'ALL' || claim.status === statusFilter;

    return matchesSearch && matchesRisk && matchesStatus;
  });

  return (
    <div className="page-container">
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '1.5rem' }}>
        <div>
          <h1 className="page-title">Insurance Claims Registry</h1>
          <p className="page-subtitle">Master repository of filed claims with fraud scores and risk evaluations</p>
        </div>
        <button className="btn btn-outline" onClick={fetchClaims}>
          <RefreshCw size={16} /> Refresh Registry
        </button>
      </div>

      {/* Filter Controls Bar */}
      <div className="card" style={{ padding: '1rem', marginBottom: '1.5rem' }}>
        <div style={{ display: 'flex', flexWrap: 'wrap', gap: '1rem', alignItems: 'center' }}>
          <div style={{ flex: 1, minWidth: '240px', position: 'relative' }}>
            <Search size={18} color="#94a3b8" style={{ position: 'absolute', left: '12px', top: '50%', transform: 'translateY(-50%)' }} />
            <input
              type="text"
              className="form-control"
              style={{ paddingLeft: '2.4rem' }}
              placeholder="Search reference, policy number, or claimant..."
              value={searchTerm}
              onChange={(e) => setSearchTerm(e.target.value)}
            />
          </div>

          <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
            <Filter size={16} color="#64748b" />
            <span style={{ fontSize: '0.85rem', fontWeight: '600', color: '#475569' }}>Risk:</span>
            <select className="form-control" style={{ width: '130px' }} value={riskFilter} onChange={(e) => setRiskFilter(e.target.value)}>
              <option value="ALL">All Risks</option>
              <option value="HIGH">HIGH RISK</option>
              <option value="MEDIUM">MEDIUM RISK</option>
              <option value="LOW">LOW RISK</option>
            </select>
          </div>

          <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
            <span style={{ fontSize: '0.85rem', fontWeight: '600', color: '#475569' }}>Status:</span>
            <select className="form-control" style={{ width: '140px' }} value={statusFilter} onChange={(e) => setStatusFilter(e.target.value)}>
              <option value="ALL">All Statuses</option>
              <option value="SUBMITTED">SUBMITTED</option>
              <option value="IN_REVIEW">IN_REVIEW</option>
              <option value="FLAGGED">FLAGGED</option>
              <option value="APPROVED">APPROVED</option>
              <option value="REJECTED">REJECTED</option>
            </select>
          </div>
        </div>
      </div>

      {/* Claims Data Table */}
      <div className="card" style={{ padding: 0 }}>
        <div className="table-responsive">
          <table className="data-table">
            <thead>
              <tr>
                <th>Claim Reference</th>
                <th>Policy Number</th>
                <th>Claimant</th>
                <th>Type</th>
                <th>Incident Date</th>
                <th>Claim Amount</th>
                <th>Fraud Score</th>
                <th>Risk Level</th>
                <th>Status</th>
                <th>Action</th>
              </tr>
            </thead>
            <tbody>
              {loading ? (
                <tr>
                  <td colSpan="10" style={{ textAlign: 'center', padding: '3rem' }}>
                    Loading claims registry...
                  </td>
                </tr>
              ) : filteredClaims.length > 0 ? (
                filteredClaims.map((claim) => (
                  <tr key={claim.id}>
                    <td style={{ fontWeight: '700', color: '#2563eb' }}>
                      {claim.claimReferenceNumber}
                    </td>
                    <td>{claim.policyNumber}</td>
                    <td>{claim.claimantName}</td>
                    <td>{claim.claimType}</td>
                    <td>{claim.incidentDate}</td>
                    <td style={{ fontWeight: '600' }}>${Number(claim.claimAmount).toLocaleString()}</td>
                    <td>
                      <span style={{ fontWeight: '800' }}>
                        {claim.fraudAnalysis?.fraudScore ?? 0} / 100
                      </span>
                    </td>
                    <td>
                      <RiskBadge 
                        riskLevel={claim.fraudAnalysis?.riskLevel} 
                        score={claim.fraudAnalysis?.fraudScore} 
                      />
                    </td>
                    <td>
                      <span className={`badge badge-status`} style={{
                        backgroundColor: claim.status === 'FLAGGED' ? '#fee2e2' : claim.status === 'IN_REVIEW' ? '#fef3c7' : '#e2e8f0',
                        color: claim.status === 'FLAGGED' ? '#991b1b' : claim.status === 'IN_REVIEW' ? '#92400e' : '#334155'
                      }}>
                        {claim.status}
                      </span>
                    </td>
                    <td>
                      <Link to={`/claims/${claim.id}`} className="btn btn-outline" style={{ padding: '0.35rem 0.75rem', fontSize: '0.8rem' }}>
                        <Eye size={14} /> Details
                      </Link>
                    </td>
                  </tr>
                ))
              ) : (
                <tr>
                  <td colSpan="10" style={{ textAlign: 'center', padding: '3rem', color: '#94a3b8' }}>
                    No matching claims found in the registry.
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

export default ClaimsListPage;
