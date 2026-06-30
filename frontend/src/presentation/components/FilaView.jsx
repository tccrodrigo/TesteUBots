export default function FilaView({ fila }) {
  if (!fila || fila.length === 0) {
    return <div className="fila-empty">Fila vazia</div>;
  }
  return (
    <div>
      {fila.map((item, index) => (
        <div key={item.atendimentoId} className="fila-item">
          <span><span className="pos">#{index + 1}</span> {item.assunto}</span>
          <span className="pos">P: {item.prioridade}</span>
        </div>
      ))}
    </div>
  );
}
