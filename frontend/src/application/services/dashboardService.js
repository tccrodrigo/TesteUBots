import api from '../../infrastructure/httpClient';

export async function fetchDashboard() {
  const { data } = await api.get('/dashboard');
  return data;
}

export async function criarAtendimento(assunto, descricao, prioridade) {
  const body = { assunto };
  if (descricao) body.descricao = descricao;
  if (prioridade !== undefined && prioridade !== null) body.prioridade = prioridade;
  const { data } = await api.post('/atendimentos', body);
  return data;
}

export async function finalizarAtendimento(id) {
  const { data } = await api.post(`/atendimentos/${id}/finalizar`);
  return data;
}

export async function buscarAtendimento(id) {
  const { data } = await api.get(`/atendimentos/${id}`);
  return data;
}

export async function adicionarObservacoes(id, observacoes) {
  const { data } = await api.patch(`/atendimentos/${id}/observacoes`, { observacoes });
  return data;
}

export async function fetchTimes() {
  const { data } = await api.get('/times');
  return data;
}
