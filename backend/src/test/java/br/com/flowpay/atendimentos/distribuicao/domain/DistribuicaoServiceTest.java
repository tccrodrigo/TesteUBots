package br.com.flowpay.atendimentos.distribuicao.domain;

import br.com.flowpay.atendimentos.atendentes.domain.entity.Atendente;
import br.com.flowpay.atendimentos.atendentes.domain.repository.AtendenteRepository;
import br.com.flowpay.atendimentos.distribuicao.domain.entity.Atendimento;
import br.com.flowpay.atendimentos.distribuicao.domain.service.DistribuicaoService;
import br.com.flowpay.atendimentos.distribuicao.domain.valueobject.StatusAtendimento;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class DistribuicaoServiceTest {

    private AtendenteRepository atendenteRepository;
    private DistribuicaoService distribuicaoService;
    private UUID timeId;

    @BeforeEach
    void setUp() {
        atendenteRepository = mock(AtendenteRepository.class);
        distribuicaoService = new DistribuicaoService(atendenteRepository);
        timeId = UUID.randomUUID();
    }

    @Test
    void deveDistribuirParaAtendenteDisponivel() {
        Atendente atendente = Atendente.novo("Joao", timeId, 3);
        when(atendenteRepository.findDisponiveisByTimeId(timeId)).thenReturn(List.of(atendente));
        when(atendenteRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Atendimento atendimento = Atendimento.novo("Problemas com cartao", null, 0, timeId);

        Optional<Atendente> resultado = distribuicaoService.tentarDistribuir(atendimento);

        assertTrue(resultado.isPresent());
        assertEquals(atendente.getId(), atendimento.getAtendenteId());
        assertEquals(StatusAtendimento.EM_ATENDIMENTO, atendimento.getStatus());
        assertEquals(1, atendente.getCapacidade().atual());
        verify(atendenteRepository).save(atendente);
    }

    @Test
    void deveRetornarVazioQuandoNaoHaAtendentesDisponiveis() {
        when(atendenteRepository.findDisponiveisByTimeId(timeId)).thenReturn(List.of());

        Atendimento atendimento = Atendimento.novo("Contratacao de emprestimo", null, 0, timeId);

        Optional<Atendente> resultado = distribuicaoService.tentarDistribuir(atendimento);

        assertTrue(resultado.isEmpty());
        assertNull(atendimento.getAtendenteId());
        assertNotEquals(StatusAtendimento.EM_ATENDIMENTO, atendimento.getStatus());
    }

    @Test
    void deveDistribuirParaPrimeiroAtendenteDisponivel() {
        Atendente a1 = Atendente.novo("Atendente 1", timeId, 3);
        Atendente a2 = Atendente.novo("Atendente 2", timeId, 3);
        when(atendenteRepository.findDisponiveisByTimeId(timeId)).thenReturn(List.of(a1, a2));
        when(atendenteRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Atendimento atendimento = Atendimento.novo("Cartao bloqueado", null, 0, timeId);

        Optional<Atendente> resultado = distribuicaoService.tentarDistribuir(atendimento);

        assertTrue(resultado.isPresent());
        assertEquals(a1.getId(), resultado.get().getId());
    }

    @Test
    void reprocessarFilaDeveAtribuirAoAtendenteLivre() {
        Atendente atendente = Atendente.novo("Carlos", timeId, 3);
        when(atendenteRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Atendimento atendimento = Atendimento.novo("Duvida", null, 0, timeId);

        Optional<Atendente> resultado = distribuicaoService.tentarDistribuir(atendimento, atendente);

        assertTrue(resultado.isPresent());
        assertEquals(atendente.getId(), atendimento.getAtendenteId());
        assertEquals(StatusAtendimento.EM_ATENDIMENTO, atendimento.getStatus());
        assertEquals(1, atendente.getCapacidade().atual());
    }

    @Test
    void naoDeveDistribuirSeAtendenteNaoPodeReceber() {
        Atendente atendente = Atendente.novo("Ana", timeId, 3);
        atendente.receberAtendimento();
        atendente.receberAtendimento();
        atendente.receberAtendimento();

        Atendimento atendimento = Atendimento.novo("Emprestimo", null, 0, timeId);

        Optional<Atendente> resultado = distribuicaoService.tentarDistribuir(atendimento, atendente);

        assertTrue(resultado.isEmpty());
        assertNull(atendimento.getAtendenteId());
    }
}
