import React from 'react';
import { ShieldCheck, Menu, X } from 'lucide-react';

const Navbar = ({ onToggleMobileMenu, isMobileMenuOpen }) => {
  return (
    <header className="navbar">
      <div className="navbar-left">
        <button 
          className="mobile-menu-btn" 
          onClick={onToggleMobileMenu}
          aria-label="Toggle Navigation Menu"
        >
          {isMobileMenuOpen ? <X size={22} /> : <Menu size={22} />}
        </button>
        <div className="navbar-brand">
          <ShieldCheck size={26} color="#2563eb" className="brand-icon" />
          <span className="brand-title">Claims Fraud Detection</span>
        </div>
      </div>
    </header>
  );
};

export default Navbar;
