package br.com.flowpay.atendimentos.distribuicao.domain;

import br.com.flowpay.atendimentos.distribuicao.domain.entity.FilaAtendimento;
import br.com.flowpay.atendimentos.distribuicao.domain.entity.Atendimento;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class FilaAtendimentoTest {

    @Test
    void deveEnfileirarERetornarProximo() {
        UUID timeId = UUID.randomUUID();
        FilaAtendimento fila = new FilaAtendimento(timeId);
        Atendimento a1 = Atendimento.novo("Cartao", null, 0, timeId);
        Atendimento a2 = Atendimento.novo("Emprestimo", null, 0, timeId);

        fila.enfileirar(a1);
        fila.enfileirar(a2);

        assertEquals(2, fila.tamanho());
        assertEquals(a1.getId(), fila.proximo().atendimentoId());
        assertEquals(1, fila.tamanho());
    }

    @Test
    void deveOrdenarPorPrioridadeMaiorPrimeiro() {
        UUID timeId = UUID.randomUUID();
        FilaAtendimento fila = new FilaAtendimento(timeId);
        Atendimento baixa = Atendimento.novo("A", null, 0, timeId);
        Atendimento alta = Atendimento.novo("B", null, 5, timeId);

        fila.enfileirar(baixa);
        fila.enfileirar(alta);

        assertEquals(alta.getId(), fila.proximo().atendimentoId());
    }

    @Test
    void deveRemoverItemDaFila() {
        UUID timeId = UUID.randomUUID();
        FilaAtendimento fila = new FilaAtendimento(timeId);
        Atendimento a1 = Atendimento.novo("X", null, 0, timeId);
        fila.enfileirar(a1);
        fila.remover(a1.getId());
        assertTrue(fila.isEmpty());
    }
}
