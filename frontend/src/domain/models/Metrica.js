export class Metrica {
  constructor({ totalPendentes, totalEmFila, totalEmAtendimento, totalFinalizados }) {
    this.totalPendentes = totalPendentes ?? 0;
    this.totalEmFila = totalEmFila ?? 0;
    this.totalEmAtendimento = totalEmAtendimento ?? 0;
    this.totalFinalizados = totalFinalizados ?? 0;
  }

  get total() {
    return this.totalPendentes + this.totalEmFila + this.totalEmAtendimento + this.totalFinalizados;
  }
}
