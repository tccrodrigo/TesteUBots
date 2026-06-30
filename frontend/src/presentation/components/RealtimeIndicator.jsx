export default function RealtimeIndicator({ connected }) {
  return (
    <div className="connection-indicator">
      <div className={`connection-dot ${connected ? 'connected' : 'disconnected'}`} />
      <span>{connected ? 'Tempo real conectado' : 'Desconectado'}</span>
    </div>
  );
}
