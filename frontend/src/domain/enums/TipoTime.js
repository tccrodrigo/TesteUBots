export const TipoTime = {
  CARTOES: 'CARTOES',
  EMPRESTIMOS: 'EMPRESTIMOS',
  OUTROS: 'OUTROS'
};

export const TipoTimeLabel = {
  CARTOES: 'Time Cartoes',
  EMPRESTIMOS: 'Time Emprestimos',
  OUTROS: 'Time Outros Assuntos'
};

/** Maps an attendance subject string to the team type. */
TipoTime.fromAssunto = function(assunto) {
  if (!assunto || !assunto.trim()) return TipoTime.OUTROS;
  const lower = assunto.toLowerCase();
  if (lower.includes('cartao')) return TipoTime.CARTOES;
  if (lower.includes('emprestimo')) return TipoTime.EMPRESTIMOS;
  return TipoTime.OUTROS;
};
