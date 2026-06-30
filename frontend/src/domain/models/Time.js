import { TipoTime, TipoTimeLabel } from '../enums/TipoTime.js';

export class Time {
  constructor({ id, nome, tipo }) {
    this.id = id;
    this.nome = nome;
    this.tipo = tipo;
  }

  get label() {
    return TipoTimeLabel[this.tipo] || this.nome;
  }

  static resolveTimeByAssunto(assunto) {
    return TipoTime.fromAssunto(assunto);
  }
}
