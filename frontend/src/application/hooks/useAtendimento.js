import { useState, useCallback } from 'react';
import { criarAtendimento, finalizarAtendimento, adicionarObservacoes } from '../services/dashboardService';
import { Atendimento } from '../../domain/models/Atendimento.js';

/**
 * Hook for attendance operations: create, finalize, add observations.
 * Components use this instead of calling services directly (DDD: presentation → application hooks).
 */
export function useAtendimento() {
  const [loading, setLoading] = useState(false);
  const [erro, setErro] = useState('');

  const criar = useCallback(async (assunto, descricao, prioridade) => {
    setLoading(true);
    setErro('');
    try {
      const data = await criarAtendimento(assunto, descricao, prioridade);
      return new Atendimento(data);
    } catch (err) {
      const msg = err.response?.data?.erro || 'Erro ao criar atendimento';
      setErro(msg);
      throw new Error(msg);
    } finally {
      setLoading(false);
    }
  }, []);

  const finalizar = useCallback(async (id) => {
    setLoading(true);
    setErro('');
    try {
      const data = await finalizarAtendimento(id);
      return new Atendimento(data);
    } catch (err) {
      const msg = err.response?.data?.erro || 'Erro ao finalizar atendimento';
      setErro(msg);
      throw new Error(msg);
    } finally {
      setLoading(false);
    }
  }, []);

  const salvarObservacoes = useCallback(async (id, observacoes) => {
    setLoading(true);
    setErro('');
    try {
      const data = await adicionarObservacoes(id, observacoes);
      return new Atendimento(data);
    } catch (err) {
      const msg = err.response?.data?.erro || 'Erro ao salvar observacoes';
      setErro(msg);
      throw new Error(msg);
    } finally {
      setLoading(false);
    }
  }, []);

  return { loading, erro, criar, finalizar, salvarObservacoes };
}
