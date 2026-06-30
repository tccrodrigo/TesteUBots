import { StatusAtendimento } from '../enums/StatusAtendimento.js';

export class Atendimento {
  constructor({ id, assunto, descricao, observacoes, status, timeId, atendenteId,
                prioridade, createdAt, assignedAt, finishedAt }) {
    this.id = id;
    this.assunto = assunto;
    this.descricao = descricao || '';
    this.observacoes = observacoes || '';
    this.status = status || StatusAtendimento.PENDENTE;
    this.timeId = timeId;
    this.atendenteId = atendenteId;
    this.prioridade = prioridade ?? 0;
    this.createdAt = createdAt;
    this.assignedAt = assignedAt;
    this.finishedAt = finishedAt;
  }

  get isAtivo() {
    return this.status === StatusAtendimento.EM_ATENDIMENTO;
  }

  get isEmFila() {
    return this.status === StatusAtendimento.EM_FILA;
  }

  get isFinalizado() {
    return this.status === StatusAtendimento.FINALIZADO;
  }

  get podeFinalizar() {
    return this.isAtivo || this.isEmFila;
  }
}
