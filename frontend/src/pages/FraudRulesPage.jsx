import React, { useState, useEffect } from 'react';
import { Sliders, RefreshCw, CheckCircle, AlertOctagon } from 'lucide-react';
import claimsApi from '../services/api';

const FraudRulesPage = () => {
  const [rules, setRules] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchRules();
  }, []);

  const fetchRules = async () => {
    try {
      setLoading(true);
      const res = await claimsApi.getFraudRules();
      if (res.success && res.data) {
        setRules(res.data);
      }
    } catch (err) {
      console.error('Failed to load fraud rules:', err);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="page-container">
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '1.5rem' }}>
        <div>
          <h1 className="page-title">Configured Fraud Detection Rules</h1>
          <p className="page-subtitle">Rule engine configuration loaded dynamically from JSON config (fraud-rules.json)</p>
        </div>
        <button className="btn btn-outline" onClick={fetchRules}>
          <RefreshCw size={16} /> Reload Rules JSON
        </button>
      </div>

      <div className="alert-banner alert-banner-info">
        <Sliders size={20} />
        <div>
          <strong>Configurable Architecture:</strong> Rules are loaded at runtime from <code>src/main/resources/fraud-rules.json</code>. Rule weights directly determine fraud score contribution: <code>Score Contribution = Rule Weight × 100</code> (Capped at 100).
        </div>
      </div>

      <div className="card" style={{ padding: 0 }}>
        <div className="table-responsive">
          <table className="data-table">
            <thead>
              <tr>
                <th>Rule Code</th>
                <th>Rule Name</th>
                <th>Severity</th>
                <th>Weight</th>
                <th>Score Impact</th>
                <th>Recommended Action</th>
                <th>Description</th>
                <th>Status</th>
              </tr>
            </thead>
            <tbody>
              {loading ? (
                <tr>
                  <td colSpan="8" style={{ textAlign: 'center', padding: '3rem' }}>
                    Loading rule configurations...
                  </td>
                </tr>
              ) : rules.length > 0 ? (
                rules.map((rule) => (
                  <tr key={rule.code}>
                    <td style={{ fontWeight: '800', color: '#2563eb' }}>{rule.code}</td>
                    <td style={{ fontWeight: '600' }}>{rule.name}</td>
                    <td>
                      <span className={`badge ${rule.severity === 'HIGH' ? 'badge-high' : rule.severity === 'MEDIUM' ? 'badge-medium' : 'badge-low'}`}>
                        {rule.severity}
                      </span>
                    </td>
                    <td style={{ fontWeight: '700' }}>{rule.weight}</td>
                    <td style={{ fontWeight: '800', color: '#0f172a' }}>
                      +{Math.round(rule.weight * 100)} pts
                    </td>
                    <td style={{ fontWeight: '600', color: '#1e293b' }}>{rule.action}</td>
                    <td style={{ fontSize: '0.8rem', color: '#64748b', maxWidth: '300px' }}>{rule.description}</td>
                    <td>
                      <span style={{ fontSize: '0.75rem', fontWeight: '700', color: rule.enabled ? '#10b981' : '#94a3b8' }}>
                        {rule.enabled ? '● ACTIVE' : '○ DISABLED'}
                      </span>
                    </td>
                  </tr>
                ))
              ) : (
                <tr>
                  <td colSpan="8" style={{ textAlign: 'center', padding: '3rem', color: '#94a3b8' }}>
                    No rule configurations loaded.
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

export default FraudRulesPage;
