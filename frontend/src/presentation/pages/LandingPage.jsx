import { Link } from 'react-router-dom';

export default function LandingPage() {
  return (
    <div className="landing-container">
      <div className="landing-card">
        <div className="landing-logo">
          <svg width="56" height="56" viewBox="0 0 24 24" fill="none" stroke="#00c2a8" strokeWidth="2">
            <path d="M22 16.92v3a2 2 0 0 1-2.18 2 19.79 19.79 0 0 1-8.63-3.07 19.5 19.5 0 0 1-6-6 19.79 19.79 0 0 1-3.07-8.67A2 2 0 0 1 4.11 2h3a2 2 0 0 1 2 1.72c.127.96.361 1.903.7 2.81a2 2 0 0 1-.45 2.11L8.09 9.91a16 16 0 0 0 6 6l1.27-1.27a2 2 0 0 1 2.11-.45c.907.339 1.85.573 2.81.7A2 2 0 0 1 22 16.92z" />
          </svg>
          <h1>FlowPay</h1>
          <p className="landing-subtitle">Central de Atendimentos</p>
        </div>

        <div className="landing-options">
          <Link to="/solicitar" className="landing-option">
            <div className="option-icon option-icon-client">
              <svg width="32" height="32" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
                <path d="M21 15a2 2 0 0 1-2 2H7l-4 4V5a2 2 0 0 1 2-2h14a2 2 0 0 1 2 2z" />
              </svg>
            </div>
            <div className="option-text">
              <h2>Solicitar Atendimento</h2>
              <p>Abra uma solicitacao de atendimento</p>
            </div>
            <svg class="option-arrow" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
              <polyline points="9 18 15 12 9 6" />
            </svg>
          </Link>

          <Link to="/dashboard" className="landing-option">
            <div className="option-icon option-icon-admin">
              <svg width="32" height="32" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
                <rect x="3" y="3" width="7" height="7" />
                <rect x="14" y="3" width="7" height="7" />
                <rect x="14" y="14" width="7" height="7" />
                <rect x="3" y="14" width="7" height="7" />
              </svg>
            </div>
            <div className="option-text">
              <h2>Dashboard de Gestao</h2>
              <p>Acompanhe atendimentos em tempo real</p>
            </div>
            <svg class="option-arrow" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
              <polyline points="9 18 15 12 9 6" />
            </svg>
          </Link>
        </div>
      </div>
    </div>
  );
}
