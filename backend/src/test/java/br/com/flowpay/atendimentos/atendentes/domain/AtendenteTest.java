package br.com.flowpay.atendimentos.atendentes.domain;

import br.com.flowpay.atendimentos.atendentes.domain.entity.Atendente;
import br.com.flowpay.atendimentos.atendentes.domain.valueobject.Capacidade;
import org.junit.jupiter.api.Test;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class AtendenteTest {

    @Test
    void novoAtendenteDeveEstarAtivoEDisponivel() {
        Atendente a = Atendente.novo("Joao", UUID.randomUUID(), 3);
        assertTrue(a.isAtivo());
        assertTrue(a.podeReceberAtendimento());
        assertEquals(0, a.getCapacidade().atual());
    }

    @Test
    void receberAtendimentoDeveIncrementarCapacidade() {
        Atendente a = Atendente.novo("Maria", UUID.randomUUID(), 3);
        a.receberAtendimento();
        assertEquals(1, a.getCapacidade().atual());
        assertTrue(a.podeReceberAtendimento());
    }

    @Test
    void deveAtingirCapacidadeMaximaApos3Atendimentos() {
        Atendente a = Atendente.novo("Pedro", UUID.randomUUID(), 3);
        a.receberAtendimento();
        a.receberAtendimento();
        a.receberAtendimento();
        assertFalse(a.podeReceberAtendimento());
        assertTrue(a.getCapacidade().estaCheia());
    }

    @Test
    void naoDeveReceberAlemDaCapacidadeMaxima() {
        Atendente a = Atendente.novo("Ana", UUID.randomUUID(), 3);
        a.receberAtendimento();
        a.receberAtendimento();
        a.receberAtendimento();
        assertThrows(IllegalStateException.class, a::receberAtendimento);
    }

    @Test
    void finalizarAtendimentoDeveLiberarCapacidade() {
        Atendente a = Atendente.novo("Carlos", UUID.randomUUID(), 3);
        a.receberAtendimento();
        a.receberAtendimento();
        a.finalizarAtendimento();
        assertEquals(1, a.getCapacidade().atual());
        assertTrue(a.podeReceberAtendimento());
    }

    @Test
    void atendenteInativoNaoPodeReceberAtendimento() {
        Atendente a = Atendente.novo("Bruno", UUID.randomUUID(), 3);
        a.desativar();
        assertFalse(a.podeReceberAtendimento());
        assertThrows(IllegalStateException.class, a::receberAtendimento);
    }

    @Test
    void ativarDevePermitirReceberNovamente() {
        Atendente a = Atendente.novo("Diego", UUID.randomUUID(), 3);
        a.desativar();
        a.ativar();
        assertTrue(a.podeReceberAtendimento());
    }
}
