import { useState } from 'react';
import { Link } from 'react-router-dom';
import { useDashboard } from '../../application/hooks/useDashboard';
import MetricaCard from '../components/MetricaCard.jsx';
import TimePanel from '../components/TimePanel.jsx';
import RealtimeIndicator from '../components/RealtimeIndicator.jsx';
import CriarAtendimentoModal from '../components/CriarAtendimentoModal.jsx';

export default function DashboardPage() {
  const { dashboard, connected, loading } = useDashboard();
  const [modalOpen, setModalOpen] = useState(false);

  if (loading) return <div className="loading">Carregando dashboard...</div>;
  if (!dashboard) return <div className="loading">Sem dados</div>;

  return (
    <div className="app-container">
      <div className="app-header">
        <div>
          <h1>FlowPay - Central de Gestao</h1>
          <div className="subtitle">Dashboard de distribuicao e monitoramento em tempo real</div>
        </div>
        <div className="header-right">
          <RealtimeIndicator connected={connected} />
          <button className="btn-new-attendance" onClick={() => setModalOpen(true)}>
            <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.5">
              <line x1="12" y1="5" x2="12" y2="19" />
              <line x1="5" y1="12" x2="19" y2="12" />
            </svg>
            Novo Atendimento
          </button>
          <Link to="/solicitar" className="nav-link-portal">Portal do Cliente</Link>
        </div>
      </div>

      <div className="metrics-row">
        <MetricaCard label="Pendentes" value={dashboard.totalPendentes} type="pendente" />
        <MetricaCard label="Em Fila" value={dashboard.totalEmFila} type="fila" />
        <MetricaCard label="Em Atendimento" value={dashboard.totalEmAtendimento} type="atendimento" />
        <MetricaCard label="Finalizados" value={dashboard.totalFinalizados} type="finalizado" />
      </div>

      <div className="times-grid">
        {dashboard.times && dashboard.times.map((time) => (
          <TimePanel key={time.id} time={time} />
        ))}
      </div>

      <CriarAtendimentoModal
        open={modalOpen}
        onClose={() => setModalOpen(false)}
        onCreated={() => {}}
      />
    </div>
  );
}
