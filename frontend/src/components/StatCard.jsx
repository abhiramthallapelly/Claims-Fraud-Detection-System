import React from 'react';

const StatCard = ({ title, value, icon: Icon, color = 'blue', subtitle }) => {
  const getColorStyles = (c) => {
    switch (c) {
      case 'red':
        return { bg: '#fee2e2', iconColor: '#ef4444' };
      case 'yellow':
        return { bg: '#fef3c7', iconColor: '#f59e0b' };
      case 'green':
        return { bg: '#d1fae5', iconColor: '#10b981' };
      case 'purple':
        return { bg: '#f3e8ff', iconColor: '#a855f7' };
      default:
        return { bg: '#dbeafe', iconColor: '#2563eb' };
    }
  };

  const style = getColorStyles(color);

  return (
    <div className="card" style={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between', padding: '1.25rem' }}>
      <div>
        <span style={{ fontSize: '0.85rem', fontWeight: '600', color: '#64748b', textTransform: 'uppercase', letterSpacing: '0.04em' }}>
          {title}
        </span>
        <div style={{ fontSize: '2rem', fontWeight: '800', color: '#0f172a', margin: '0.25rem 0' }}>
          {value}
        </div>
        {subtitle && <span style={{ fontSize: '0.775rem', color: '#94a3b8' }}>{subtitle}</span>}
      </div>
      {Icon && (
        <div style={{
          width: '52px',
          height: '52px',
          borderRadius: '12px',
          backgroundColor: style.bg,
          display: 'flex',
          alignItems: 'center',
          justifyContent: 'center',
          color: style.iconColor
        }}>
          <Icon size={26} />
        </div>
      )}
    </div>
  );
};

export default StatCard;
