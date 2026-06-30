import { useState } from 'react';
import { useAtendimento } from '../../application/hooks/useAtendimento.js';
import { Time } from '../../domain/models/Time.js';
import { TipoTimeLabel } from '../../domain/enums/TipoTime.js';

function resolverTimePrevisto(assunto) {
  const tipo = Time.resolveTimeByAssunto(assunto);
  return TipoTimeLabel[tipo];
}

function statusLabel(status) {
  const map = { PENDENTE: 'Pendente', EM_FILA: 'Em Fila', EM_ATENDIMENTO: 'Em Atendimento', FINALIZADO: 'Finalizado' };
  return map[status] || status;
}

export default function SolicitarAtendimentoPage() {
  const { criar, loading, erro } = useAtendimento();
  const [assunto, setAssunto] = useState('');
  const [descricao, setDescricao] = useState('');
  const [prioridade, setPrioridade] = useState(0);
  const [confirmacao, setConfirmacao] = useState(null);
  const [localErro, setLocalErro] = useState('');

  const timePrevisto = assunto.trim() ? resolverTimePrevisto(assunto) : null;

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!assunto.trim()) {
      setLocalErro('Informe o assunto da solicitacao');
      return;
    }
    setLocalErro('');
    try {
      const atendimento = await criar(assunto.trim(), descricao.trim() || undefined, prioridade || 0);
      setConfirmacao({
        id: atendimento.id,
        status: atendimento.status,
        timeNome: resolverTimePrevisto(assunto),
        assunto: atendimento.assunto,
      });
      setAssunto('');
      setDescricao('');
      setPrioridade(0);
    } catch (err) {
      setLocalErro(err.message);
    }
  };

  const handleNovaSolicitacao = () => {
    setConfirmacao(null);
    setLocalErro('');
  };

  // Confirmation screen
  if (confirmacao) {
    const emAtendimento = confirmacao.status === 'EM_ATENDIMENTO';
    return (
      <div className="app-container">
        <div className="solicitar-container">
          <div className="confirmacao-card">
            <div className="confirmacao-icon">
              <svg width="48" height="48" viewBox="0 0 24 24" fill="none" stroke="#4ecdc4" strokeWidth="2">
                <path d="M22 11.08V12a10 10 0 1 1-5.93-9.14" />
                <polyline points="22 4 12 14.01 9 11.01" />
              </svg>
            </div>
            <h2>Solicitacao Recebida</h2>
            <p className="confirmacao-msg">
              {emAtendimento
                ? 'Seu atendimento ja foi direcionado a um atendente e sera iniciado em breve.'
                : 'Seu atendimento esta aguardando um atendente livre. Assim que possivel sera iniciado.'}
            </p>
            <div className="confirmacao-detalhes">
              <div className="confirmacao-row">
                <span className="detalhe-label">Protocolo</span>
                <span className="detalhe-value mono">{confirmacao.id}</span>
              </div>
              <div className="confirmacao-row">
                <span className="detalhe-label">Assunto</span>
                <span className="detalhe-value">{confirmacao.assunto}</span>
              </div>
              <div className="confirmacao-row">
                <span className="detalhe-label">Status</span>
                <span className="detalhe-value">{statusLabel(confirmacao.status)}</span>
              </div>
              <div className="confirmacao-row">
                <span className="detalhe-label">Time responsavel</span>
                <span className="detalhe-value">{confirmacao.timeNome}</span>
              </div>
            </div>
            <div className="confirmacao-actions">
              <button className="btn-submit" onClick={handleNovaSolicitacao}>Nova Solicitacao</button>
              <a href="/dashboard" className="link-dashboard">Ver Central de Gestao</a>
            </div>
          </div>
        </div>
      </div>
    );
  }

  // Form screen
  return (
    <div className="app-container">
      <div className="solicitar-container">
        <div className="solicitar-header">
          <h1>FlowPay</h1>
          <div className="subtitle">Central de Atendimento - Solicitacao</div>
        </div>

        <form className="solicitar-form" onSubmit={handleSubmit}>
          <div className="solicitar-field">
            <label>Assunto *</label>
            <input
              type="text"
              value={assunto}
              onChange={(e) => setAssunto(e.target.value)}
              placeholder="Ex: Problemas com cartao, Contratacao de emprestimo..."
              autoFocus
            />
            {timePrevisto && (
              <div className="routing-preview">
                Sera direcionado para: <strong>{timePrevisto}</strong>
              </div>
            )}
          </div>

          <div className="solicitar-field">
            <label>Descricao (opcional)</label>
            <textarea
              value={descricao}
              onChange={(e) => setDescricao(e.target.value)}
              placeholder="Descreva sua solicitacao em detalhes..."
              rows={5}
            />
          </div>

          <div className="solicitar-field">
            <label>Prioridade (0 = normal)</label>
            <input
              type="number"
              min="0"
              value={prioridade}
              onChange={(e) => setPrioridade(parseInt(e.target.value) || 0)}
            />
            <span className="field-hint">Prioridade maior atende primeiro na fila</span>
          </div>

          {(localErro || erro) && <div className="modal-error">{localErro || erro}</div>}

          <button type="submit" className="btn-submit btn-wide" disabled={loading || !assunto.trim()}>
            {loading ? 'Enviando...' : 'Solicitar Atendimento'}
          </button>
        </form>

        <div className="solicitar-footer">
          <a href="/dashboard" className="link-dashboard">Acessar Central de Gestao</a>
        </div>
      </div>
    </div>
  );
}
