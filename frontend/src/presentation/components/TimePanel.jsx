import { useState, useEffect } from 'react';
import AtendenteStatusCard from './AtendenteStatusCard.jsx';
import FilaView from './FilaView.jsx';
import DetalhesAtendimentoModal from './DetalhesAtendimentoModal.jsx';

export default function TimePanel({ time }) {
  const { nome, tipo, atendentes, atendimentosAtivos, fila, atendentesDisponiveis, totalAtendentes } = time;
  const [selected, setSelected] = useState(null);

  // Close modal automatically if the selected attendance disappears from both active and fila
  useEffect(() => {
    if (!selected) return;
    const stillExists =
      (atendimentosAtivos || []).some((a) => a.id === selected.id) ||
      (fila || []).some((f) => f.atendimentoId === selected.id);
    if (!stillExists) setSelected(null);
  }, [atendimentosAtivos, fila, selected]);

  const resolverAtendenteNome = (atendenteId) => {
    if (!atendenteId || !atendentes) return null;
    const a = atendentes.find((x) => x.id === atendenteId);
    return a ? a.nome : null;
  };

  return (
    <div className="time-panel">
      <h2>{nome}</h2>
      <div className="team-type">
        {tipo} - {atendentesDisponiveis}/{totalAtendentes} disponiveis
      </div>

      <div className="section-label">Atendentes</div>
      {atendentes && atendentes.length > 0 ? (
        atendentes.map((a) => <AtendenteStatusCard key={a.id} atendente={a} />)
      ) : (
        <div className="fila-empty">Nenhum atendente</div>
      )}

      <div className="section-label">Em Atendimento</div>
      {atendimentosAtivos && atendimentosAtivos.length > 0 ? (
        atendimentosAtivos.map((a) => (
          <div
            key={a.id}
            className="atendimento-active atendimento-clickable"
            onClick={() => setSelected(a)}
          >
            <span>{a.assunto}</span>
            <span className="atendimento-chevron">
              {a.observacoes && <span className="obs-badge" title="Possui observacoes">obs</span>}
              <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
                <polyline points="9 18 15 12 9 6" />
              </svg>
            </span>
          </div>
        ))
      ) : (
        <div className="fila-empty">Nenhum atendimento ativo</div>
      )}

      <div className="section-label">Fila ({fila ? fila.length : 0})</div>
      {fila && fila.length > 0 ? (
        <div>
          {fila.map((f, index) => (
            <div
              key={f.atendimentoId}
              className="fila-item fila-item-clickable"
              onClick={() => setSelected({
                id: f.atendimentoId,
                assunto: f.assunto,
                prioridade: f.prioridade,
                status: 'EM_FILA',
                timeId: time.id,
                atendenteId: null,
                descricao: null,
                observacoes: null,
                createdAt: f.createdAt,
                assignedAt: null,
                finishedAt: null,
              })}
            >
              <span><span className="pos">#{index + 1}</span> {f.assunto}</span>
              <span className="fila-chevron">
                <svg width="12" height="12" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
                  <polyline points="9 18 15 12 9 6" />
                </svg>
              </span>
            </div>
          ))}
        </div>
      ) : (
        <div className="fila-empty">Fila vazia</div>
      )}

      <DetalhesAtendimentoModal
        open={!!selected}
        atendimento={selected}
        atendenteNome={selected ? resolverAtendenteNome(selected.atendenteId) : null}
        timeNome={nome}
        onClose={() => setSelected(null)}
      />
    </div>
  );
}
