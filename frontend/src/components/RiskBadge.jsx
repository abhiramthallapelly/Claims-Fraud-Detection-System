import React from 'react';
import { ShieldAlert, ShieldCheck, AlertTriangle } from 'lucide-react';

const RiskBadge = ({ riskLevel, score }) => {
  const level = (riskLevel || '').toUpperCase();

  if (level === 'HIGH' || score >= 75) {
    return (
      <span className="badge badge-high">
        <ShieldAlert size={14} /> HIGH RISK
      </span>
    );
  }

  if (level === 'MEDIUM' || (score >= 50 && score < 75)) {
    return (
      <span className="badge badge-medium">
        <AlertTriangle size={14} /> MEDIUM RISK
      </span>
    );
  }

  return (
    <span className="badge badge-low">
      <ShieldCheck size={14} /> LOW RISK
    </span>
  );
};

export default RiskBadge;
