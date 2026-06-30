export class Atendente {
  constructor({ id, nome, timeId, capacidadeMaxima, atendimentosAtivos, ativo, disponivel }) {
    this.id = id;
    this.nome = nome;
    this.timeId = timeId;
    this.capacidadeMaxima = capacidadeMaxima ?? 3;
    this.atendimentosAtivos = atendimentosAtivos ?? 0;
    this.ativo = ativo ?? true;
    this.disponivel = disponivel ?? (this.ativo && this.atendimentosAtivos < this.capacidadeMaxima);
  }

  get isCheio() {
    return this.atendimentosAtivos >= this.capacidadeMaxima;
  }
}
