package br.com.flowpay.atendimentos.atendentes.domain;

import br.com.flowpay.atendimentos.atendentes.domain.valueobject.Capacidade;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CapacidadeTest {

    @Test
    void capacidadePadraoDeveSer3Com0Ativos() {
        Capacidade c = Capacidade.padrao();
        assertEquals(3, c.maxima());
        assertEquals(0, c.atual());
        assertTrue(c.disponivel());
        assertFalse(c.estaCheia());
    }

    @Test
    void deveEstarCheiaQuandoAtualIgualMaxima() {
        Capacidade c = new Capacidade(3, 3);
        assertFalse(c.disponivel());
        assertTrue(c.estaCheia());
    }

    @Test
    void incrementarDeveAumentarAtivos() {
        Capacidade c = Capacidade.padrao();
        Capacidade incrementada = c.incrementar();
        assertEquals(1, incrementada.atual());
        assertTrue(incrementada.disponivel());
    }

    @Test
    void decrementarDeveDiminuirAtivos() {
        Capacidade c = new Capacidade(3, 2);
        Capacidade decrementada = c.decrementar();
        assertEquals(1, decrementada.atual());
    }

    @Test
    void naoDevePermitirMaximaMenorQue1() {
        assertThrows(IllegalArgumentException.class, () -> new Capacidade(0, 0));
    }

    @Test
    void naoDevePermitirAtivosMaiorQueMaxima() {
        assertThrows(IllegalArgumentException.class, () -> new Capacidade(2, 3));
    }

    @Test
    void decrementarComZeroAtivosNaoDeveFicarNegativo() {
        Capacidade c = Capacidade.padrao();
        Capacidade dec = c.decrementar();
        assertEquals(0, dec.atual());
    }
}
