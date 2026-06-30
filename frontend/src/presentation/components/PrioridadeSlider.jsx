import { useState } from 'react';

const NIVEIS = [
  { valor: 0, label: 'Normal', desc: 'Atendimento na ordem de chegada. Sem urgencia.', cor: '#4ecdc4' },
  { valor: 1, label: 'Baixa', desc: 'Pode aguardar. Atendido apos os prioritarios.', cor: '#6dd5a8' },
  { valor: 2, label: 'Media', desc: 'Cliente aguardando. Prioridade sobre normais.', cor: '#f0a500' },
  { valor: 3, label: 'Alta', desc: 'Cliente insatisfeito ou em espera prolongada.', cor: '#ff8c42' },
  { valor: 4, label: 'Urgente', desc: 'Risco de churn. Atendimento imediato ao liberar slot.', cor: '#ff6b6b' },
  { valor: 5, label: 'Critico', desc: 'Reclamacao grave ou prejuizo financeiro. Topo da fila.', cor: '#e83333' },
];

export default function PrioridadeSlider({ value, onChange }) {
  const nivel = NIVEIS[value] || NIVEIS[0];

  return (
    <div className="prioridade-slider-wrapper">
      <div className="prioridade-header">
        <span className="prioridade-label">Prioridade</span>
        <span
          className="prioridade-badge"
          style={{ background: nivel.cor, color: value >= 4 ? '#fff' : '#0f1117' }}
        >
          {value} - {nivel.label}
        </span>
      </div>

      <div className="prioridade-track-container">
        <div className="prioridade-track">
          <div
            className="prioridade-fill"
            style={{
              width: `${(value / 5) * 100}%`,
              background: `linear-gradient(90deg, #4ecdc4, ${nivel.cor})`,
            }}
          />
        </div>
        <input
          type="range"
          min="0"
          max="5"
          step="1"
          value={value}
          onChange={(e) => onChange(parseInt(e.target.value))}
          className="prioridade-range-input"
        />
        <div className="prioridade-marks">
          {NIVEIS.map((n) => (
            <span
              key={n.valor}
              className={`prioridade-mark ${value === n.valor ? 'active' : ''}`}
              onClick={() => onChange(n.valor)}
              style={value === n.valor ? { color: n.cor } : {}}
            >
              {n.valor}
            </span>
          ))}
        </div>
      </div>

      <div className="prioridade-desc" style={{ borderLeftColor: nivel.cor }}>
        <strong>{nivel.label}.</strong> {nivel.desc}
      </div>

      <span className="field-hint">Prioridade maior atende primeiro na fila</span>
    </div>
  );
}
