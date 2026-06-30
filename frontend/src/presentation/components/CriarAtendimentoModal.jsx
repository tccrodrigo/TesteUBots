import { useState, useEffect } from 'react';
import { useAtendimento } from '../../application/hooks/useAtendimento.js';

function resolverTimePrevisto(assunto) {
  const lower = (assunto || '').toLowerCase();
  if (lower.includes('cartao')) return 'Time Cartoes';
  if (lower.includes('emprestimo')) return 'Time Emprestimos';
  return 'Time Outros Assuntos';
}

export default function CriarAtendimentoModal({ open, onClose, onCreated }) {
  const { criar, loading, erro } = useAtendimento();
  const [assunto, setAssunto] = useState('');
  const [descricao, setDescricao] = useState('');
  const [prioridade, setPrioridade] = useState(0);
  const [localErro, setLocalErro] = useState('');

  useEffect(() => {
    if (open) {
      setAssunto('');
      setDescricao('');
      setPrioridade(0);
      setLocalErro('');
    }
  }, [open]);

  if (!open) return null;

  const timePrevisto = resolverTimePrevisto(assunto);

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!assunto.trim()) {
      setLocalErro('Assunto e obrigatorio');
      return;
    }
    setLocalErro('');
    try {
      await criar(assunto.trim(), descricao.trim() || undefined, prioridade || 0);
      onCreated();
      onClose();
    } catch (err) {
      setLocalErro(err.message);
    }
  };

  const erroFinal = erro || localErro;

  return (
    <div className="modal-overlay" onClick={onClose}>
      <div className="modal-content" onClick={(e) => e.stopPropagation()}>
        <div className="modal-header">
          <h2>Novo Atendimento</h2>
          <button className="modal-close" onClick={onClose} title="Fechar">
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
              <line x1="18" y1="6" x2="6" y2="18" />
              <line x1="6" y1="6" x2="18" y2="18" />
            </svg>
          </button>
        </div>

        <form onSubmit={handleSubmit} className="modal-form">
          <div className="modal-field">
            <label>Assunto *</label>
            <input
              type="text"
              value={assunto}
              onChange={(e) => setAssunto(e.target.value)}
              placeholder="Ex: Problemas com cartao, Contratacao de emprestimo..."
              autoFocus
            />
            {assunto.trim() && (
              <div className="routing-preview">
                Sera direcionado para: <strong>{timePrevisto}</strong>
              </div>
            )}
          </div>

          <div className="modal-field">
            <label>Descricao (opcional)</label>
            <textarea
              value={descricao}
              onChange={(e) => setDescricao(e.target.value)}
              placeholder="Detalhes da solicitacao do cliente..."
              rows={3}
            />
          </div>

          <div className="modal-field">
            <label>Prioridade (0 = normal)</label>
            <input
              type="number"
              min="0"
              value={prioridade}
              onChange={(e) => setPrioridade(parseInt(e.target.value) || 0)}
            />
            <span className="field-hint">Prioridade maior atende primeiro na fila</span>
          </div>

          {erroFinal && <div className="modal-error">{erroFinal}</div>}

          <div className="modal-actions">
            <button type="button" className="btn-cancel" onClick={onClose} disabled={loading}>
              Cancelar
            </button>
            <button type="submit" className="btn-submit" disabled={loading || !assunto.trim()}>
              {loading ? 'Enviando...' : 'Criar Atendimento'}
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}
