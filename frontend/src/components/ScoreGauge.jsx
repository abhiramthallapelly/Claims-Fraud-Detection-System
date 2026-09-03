import React from 'react';

const ScoreGauge = ({ score = 0, riskLevel = 'LOW' }) => {
  const getScoreClass = (s) => {
    if (s >= 75) return 'high';
    if (s >= 50) return 'medium';
    return 'low';
  };

  const scoreClass = getScoreClass(score);

  return (
    <div className="score-gauge-box">
      <div className={`score-circle ${scoreClass}`}>
        <span className="score-number">{score}</span>
        <span className="score-max">/ 100</span>
      </div>
      <div style={{ textAlign: 'center' }}>
        <h4 style={{ color: '#f8fafc', marginBottom: '0.25rem' }}>Fraud Score</h4>
        <p style={{ fontSize: '0.85rem', color: '#94a3b8' }}>
          Real-time Rule Engine Analysis
        </p>
      </div>
    </div>
  );
};

export default ScoreGauge;
