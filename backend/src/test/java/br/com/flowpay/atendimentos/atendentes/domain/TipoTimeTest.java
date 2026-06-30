package br.com.flowpay.atendimentos.atendentes.domain;

import br.com.flowpay.atendimentos.atendentes.domain.valueobject.TipoTime;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TipoTimeTest {

    @Test
    void assuntoComCartaoDeveRoteirParaCartoes() {
        assertEquals(TipoTime.CARTOES, TipoTime.fromAssunto("Problemas com cartao"));
        assertEquals(TipoTime.CARTOES, TipoTime.fromAssunto("Cartao bloqueado"));
    }

    @Test
    void assuntoComEmprestimoDeveRoteirParaEmprestimos() {
        assertEquals(TipoTime.EMPRESTIMOS, TipoTime.fromAssunto("Contratacao de emprestimo"));
        assertEquals(TipoTime.EMPRESTIMOS, TipoTime.fromAssunto("Simulacao de emprestimo pessoal"));
    }

    @Test
    void demaisAssuntosDevemRoteirParaOutros() {
        assertEquals(TipoTime.OUTROS, TipoTime.fromAssunto("Duvida sobre fatura"));
        assertEquals(TipoTime.OUTROS, TipoTime.fromAssunto("Cancelamento de conta"));
    }

    @Test
    void assuntoVazioDeveRetornarOutros() {
        assertEquals(TipoTime.OUTROS, TipoTime.fromAssunto(""));
        assertEquals(TipoTime.OUTROS, TipoTime.fromAssunto(null));
    }
}
