export default function AtendenteStatusCard({ atendente }) {
  const { nome, capacidadeMaxima, atendimentosAtivos, ativo, disponivel } = atendente;
  const isFull = atendimentosAtivos >= capacidadeMaxima;
  const cls = `atendente-card ${!ativo ? 'inactive' : isFull ? 'full' : 'available'}`;
  return (
    <div className={cls}>
      <span className="name">{nome}</span>
      <span className="capacity">
        {atendimentosAtivos}/{capacidadeMaxima}
        {!ativo ? ' (inativo)' : isFull ? ' cheio' : ' livre'}
      </span>
    </div>
  );
}
