export default function MetricaCard({ label, value, type }) {
  return (
    <div className={`metric-card metric-${type}`}>
      <div className="label">{label}</div>
      <div className="value">{value}</div>
    </div>
  );
}
