import React, { useState } from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import Navbar from './components/Navbar';
import Sidebar from './components/Sidebar';
import Footer from './components/Footer';

import DashboardPage from './pages/DashboardPage';
import SubmitClaimPage from './pages/SubmitClaimPage';
import ClaimsListPage from './pages/ClaimsListPage';
import ClaimDetailsPage from './pages/ClaimDetailsPage';
import HighRiskPage from './pages/HighRiskPage';
import FraudRulesPage from './pages/FraudRulesPage';
import AboutPage from './pages/AboutPage';

function App() {
  const [mobileMenuOpen, setMobileMenuOpen] = useState(false);

  const toggleMobileMenu = () => {
    setMobileMenuOpen(prev => !prev);
  };

  const closeMobileMenu = () => {
    setMobileMenuOpen(false);
  };

  return (
    <Router>
      <div className="app-layout">
        <Sidebar isOpen={mobileMenuOpen} onClose={closeMobileMenu} />
        <div className="main-content">
          <Navbar 
            onToggleMobileMenu={toggleMobileMenu} 
            isMobileMenuOpen={mobileMenuOpen} 
          />
          <div style={{ flex: 1 }}>
            <Routes>
              <Route path="/" element={<DashboardPage />} />
              <Route path="/submit-claim" element={<SubmitClaimPage />} />
              <Route path="/claims" element={<ClaimsListPage />} />
              <Route path="/claims/:id" element={<ClaimDetailsPage />} />
              <Route path="/investigations" element={<HighRiskPage />} />
              <Route path="/rules" element={<FraudRulesPage />} />
              <Route path="/about" element={<AboutPage />} />
              <Route path="*" element={<Navigate to="/" replace />} />
            </Routes>
          </div>
          <Footer />
        </div>
      </div>
    </Router>
  );
}

export default App;
