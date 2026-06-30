import { useState, useEffect } from 'react';
import { useAtendimento } from '../../application/hooks/useAtendimento.js';

function formatarData(dataStr) {
  if (!dataStr) return '-';
  try {
    const d = new Date(dataStr);
    return d.toLocaleString('pt-BR', { day: '2-digit', month: '2-digit', hour: '2-digit', minute: '2-digit' });
  } catch {
    return dataStr;
  }
}

function statusLabel(status) {
  const map = { PENDENTE: 'Pendente', EM_FILA: 'Em Fila', EM_ATENDIMENTO: 'Em Atendimento', FINALIZADO: 'Finalizado' };
  return map[status] || status;
}

function statusClass(status) {
  const map = { PENDENTE: 'st-pendente', EM_FILA: 'st-fila', EM_ATENDIMENTO: 'st-ativo', FINALIZADO: 'st-finalizado' };
  return map[status] || '';
}

export default function DetalhesAtendimentoModal({ open, atendimento, atendenteNome, timeNome, onClose }) {
  const { finalizar, salvarObservacoes, loading, erro } = useAtendimento();
  const [observacoes, setObservacoes] = useState('');
  const [localErro, setLocalErro] = useState('');
  const [msgSucesso, setMsgSucesso] = useState('');

  useEffect(() => {
    if (open && atendimento) {
      setObservacoes(atendimento.observacoes || '');
      setLocalErro('');
      setMsgSucesso('');
    }
  }, [open, atendimento]);

  if (!open || !atendimento) return null;

  const podeFinalizar = atendimento.status === 'EM_ATENDIMENTO' || atendimento.status === 'EM_FILA';
  const erroFinal = erro || localErro;

  const handleSalvarObs = async () => {
    setLocalErro('');
    setMsgSucesso('');
    try {
      await salvarObservacoes(atendimento.id, observacoes);
      setMsgSucesso('Observacoes salvas com sucesso');
      setTimeout(() => setMsgSucesso(''), 3000);
    } catch (err) {
      setLocalErro(err.message);
    }
  };

  const handleFinalizar = async () => {
    try {
      await finalizar(atendimento.id);
      onClose();
    } catch (err) {
      setLocalErro(err.message);
    }
  };

  return (
    <div className="modal-overlay" onClick={onClose}>
      <div className="modal-content modal-wide" onClick={(e) => e.stopPropagation()}>
        <div className="modal-header">
          <h2>Detalhes do Atendimento</h2>
          <button className="modal-close" onClick={onClose} title="Fechar">
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
              <line x1="18" y1="6" x2="6" y2="18" />
              <line x1="6" y1="6" x2="18" y2="18" />
            </svg>
          </button>
        </div>

        <div className="detalhes-body">
          <div className="detalhe-row">
            <span className="detalhe-label">Status</span>
            <span className={`detalhe-status ${statusClass(atendimento.status)}`}>{statusLabel(atendimento.status)}</span>
          </div>

          <div className="detalhe-row">
            <span className="detalhe-label">Assunto</span>
            <span className="detalhe-value">{atendimento.assunto}</span>
          </div>

          {atendimento.descricao && (
            <div className="detalhe-row">
              <span className="detalhe-label">Descricao</span>
              <span className="detalhe-value">{atendimento.descricao}</span>
            </div>
          )}

          <div className="detalhe-row">
            <span className="detalhe-label">Time responsavel</span>
            <span className="detalhe-value">{timeNome || '-'}</span>
          </div>

          {atendenteNome && (
            <div className="detalhe-row">
              <span className="detalhe-label">Atendente</span>
              <span className="detalhe-value">{atendenteNome}</span>
            </div>
          )}

          <div className="detalhe-grid">
            <div className="detalhe-row">
              <span className="detalhe-label">Prioridade</span>
              <span className="detalhe-value">{atendimento.prioridade}</span>
            </div>
            <div className="detalhe-row">
              <span className="detalhe-label">Criado em</span>
              <span className="detalhe-value">{formatarData(atendimento.createdAt)}</span>
            </div>
            <div className="detalhe-row">
              <span className="detalhe-label">Atribuido em</span>
              <span className="detalhe-value">{formatarData(atendimento.assignedAt)}</span>
            </div>
            <div className="detalhe-row">
              <span className="detalhe-label">Finalizado em</span>
              <span className="detalhe-value">{formatarData(atendimento.finishedAt)}</span>
            </div>
          </div>

          <div className="detalhe-divider"></div>

          <div className="detalhe-obs-section">
            <label className="detalhe-label">Observacoes adicionais</label>
            <textarea
              className="detalhe-obs-input"
              value={observacoes}
              onChange={(e) => setObservacoes(e.target.value)}
              placeholder="Adicione informacoes sobre o andamento do atendimento, notas internas, combinacoes com o cliente..."
              rows={4}
            />
            {msgSucesso && <div className="detalhe-sucesso">{msgSucesso}</div>}
            {erroFinal && <div className="modal-error">{erroFinal}</div>}
            <button
              className="btn-save-obs"
              onClick={handleSalvarObs}
              disabled={loading}
            >
              {loading ? 'Salvando...' : 'Salvar Observacoes'}
            </button>
          </div>

          {podeFinalizar && (
            <div className="detalhe-actions">
              <button className="btn-finalize-modal" onClick={handleFinalizar} disabled={loading}>
                Finalizar Atendimento
              </button>
            </div>
          )}
        </div>
      </div>
    </div>
  );
}
