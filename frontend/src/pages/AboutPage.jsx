import React from 'react';
import { ShieldCheck, Cpu, Database, Mail, Code, Layers, FileCode } from 'lucide-react';

const AboutPage = () => {
  return (
    <div className="page-container">
      <div style={{ marginBottom: '2rem' }}>
        <h1 className="page-title">Claims Fraud Detection System — Hackathon Solution</h1>
        <p className="page-subtitle">Production-grade enterprise solution built for GenAI Use Case Hackathon</p>
      </div>

      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(320px, 1fr))', gap: '1.5rem', marginBottom: '2rem' }}>
        <div className="card">
          <div className="card-header">
            <h3 className="card-title" style={{ display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
              <Cpu size={20} color="#2563eb" /> Solution Purpose
            </h3>
          </div>
          <p style={{ fontSize: '0.9rem', color: '#475569', lineHeight: 1.6 }}>
            The Claims Fraud Detection System empowers insurance providers with automated real-time fraud evaluation. When a policyholder submits a claim, the system validates policy eligibility, evaluates configurable fraud detection rules in real-time, calculates a normalized fraud score (0-100), stores complete claim history, and automatically dispatches investigator email alerts when the fraud score exceeds 75.
          </p>
        </div>

        <div className="card">
          <div className="card-header">
            <h3 className="card-title" style={{ display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
              <Layers size={20} color="#10b981" /> Architecture Stack
            </h3>
          </div>
          <ul style={{ listStyleType: 'none', padding: 0, fontSize: '0.875rem', display: 'flex', flexDirection: 'column', gap: '0.5rem' }}>
            <li><strong>Backend:</strong> Java 17, Spring Boot 3.2.3, Spring Web, Spring Data JPA</li>
            <li><strong>Frontend:</strong> React + Vite, Axios, Lucide React, Enterprise CSS</li>
            <li><strong>Database:</strong> MicroSoft SQL Server (with H2 in-memory local fallback)</li>
            <li><strong>Rules Engine:</strong> Configurable JSON-driven engine (<code>fraud-rules.json</code>)</li>
            <li><strong>Notifications:</strong> Spring Mail (MOCK console & SMTP modes)</li>
          </ul>
        </div>
      </div>

      {/* Rules Summary Card */}
      <div className="card">
        <div className="card-header">
          <h3 className="card-title">Configured Fraud Rules (FD001 - FD008)</h3>
        </div>
        <div className="form-grid">
          <div style={{ background: '#f8fafc', padding: '1rem', borderRadius: '8px' }}>
            <strong style={{ color: '#2563eb' }}>FD001: Duplicate Claims</strong>
            <p style={{ fontSize: '0.8rem', color: '#64748b' }}>Same policy number with incident date within 15 days and matching claim type. (Weight: 0.9)</p>
          </div>
          <div style={{ background: '#f8fafc', padding: '1rem', borderRadius: '8px' }}>
            <strong style={{ color: '#2563eb' }}>FD002: Stolen Vehicle Recently Insured</strong>
            <p style={{ fontSize: '0.8rem', color: '#64748b' }}>Vehicle theft claim filed within 30 days of policy creation date. (Weight: 0.7)</p>
          </div>
          <div style={{ background: '#f8fafc', padding: '1rem', borderRadius: '8px' }}>
            <strong style={{ color: '#2563eb' }}>FD003: Unusual Claim Time</strong>
            <p style={{ fontSize: '0.8rem', color: '#64748b' }}>Incident reported between 00:00 and 04:00 hours. (Weight: 0.4)</p>
          </div>
          <div style={{ background: '#f8fafc', padding: '1rem', borderRadius: '8px' }}>
            <strong style={{ color: '#2563eb' }}>FD004: Frequent Claims</strong>
            <p style={{ fontSize: '0.8rem', color: '#64748b' }}>More than 3 claims filed under policy in the last 12 months. (Weight: 0.6)</p>
          </div>
          <div style={{ background: '#f8fafc', padding: '1rem', borderRadius: '8px' }}>
            <strong style={{ color: '#2563eb' }}>FD005: Delayed Claim Filing</strong>
            <p style={{ fontSize: '0.8rem', color: '#64748b' }}>More than 60 days elapsed between incident and claim filing. (Weight: 0.65)</p>
          </div>
          <div style={{ background: '#f8fafc', padding: '1rem', borderRadius: '8px' }}>
            <strong style={{ color: '#2563eb' }}>FD006: Invalid Police Report</strong>
            <p style={{ fontSize: '0.8rem', color: '#64748b' }}>Police report number failed law enforcement database verification. (Weight: 0.95)</p>
          </div>
          <div style={{ background: '#f8fafc', padding: '1rem', borderRadius: '8px' }}>
            <strong style={{ color: '#2563eb' }}>FD007: High Claim Amount vs Sum Insured</strong>
            <p style={{ fontSize: '0.8rem', color: '#64748b' }}>Claim amount &gt; 90% sum insured on policy &lt; 90 days old. (Weight: 0.88)</p>
          </div>
          <div style={{ background: '#f8fafc', padding: '1rem', borderRadius: '8px' }}>
            <strong style={{ color: '#2563eb' }}>FD008: Inconsistent Claimant Info</strong>
            <p style={{ fontSize: '0.8rem', color: '#64748b' }}>Claimant name/details differ from primary policyholder. (Weight: 0.7)</p>
          </div>
        </div>
      </div>

      {/* Demo Quick Start Guide */}
      <div className="card">
        <div className="card-header">
          <h3 className="card-title">Hackathon Demo Instructions</h3>
        </div>
        <div style={{ fontSize: '0.9rem', color: '#334155', lineHeight: 1.6 }}>
          <p><strong>1. Triggering Guaranteed High Risk Scenario (Score &gt; 75):</strong></p>
          <p style={{ color: '#64748b', marginBottom: '1rem' }}>
            Go to <em>Submit Claim</em> and click <strong>"Fill High Risk Demo"</strong>. This selects Policy <code>POL-AUTO-1001</code> (15 days old), sets <code>VEHICLE_THEFT</code> claim, incident time <code>02:30 AM</code>, unverified police report <code>INVALID-9988</code>, claim amount <code>$48,000</code> (&gt;90% sum insured), and inconsistent claimant <code>Mark Doe</code>. Submitting will result in Fraud Score <strong>100/100 (HIGH)</strong>, Status <strong>FLAGGED</strong>, and trigger an automated email alert!
          </p>

          <p><strong>2. Low Risk Scenario:</strong></p>
          <p style={{ color: '#64748b' }}>
            Click <strong>"Fill Low Risk Demo"</strong>. This uses Policy <code>POL-HOME-3003</code> with normal incident time, valid details, and amount <code>$12,500</code>. Submitting results in Fraud Score <strong>0/100 (LOW)</strong> and clean status.
          </p>
        </div>
      </div>
    </div>
  );
};

export default AboutPage;
