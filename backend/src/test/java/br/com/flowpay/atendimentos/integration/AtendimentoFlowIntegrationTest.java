package br.com.flowpay.atendimentos.integration;

import br.com.flowpay.atendimentos.atendentes.application.service.AtendenteApplicationService;
import br.com.flowpay.atendimentos.atendentes.domain.repository.TimeRepository;
import br.com.flowpay.atendimentos.atendentes.domain.valueobject.TipoTime;
import br.com.flowpay.atendimentos.distribuicao.application.dto.AtendimentoResponseDTO;
import br.com.flowpay.atendimentos.distribuicao.application.dto.CriarAtendimentoDTO;
import br.com.flowpay.atendimentos.distribuicao.application.service.AtendimentoApplicationService;
import br.com.flowpay.atendimentos.distribuicao.domain.valueobject.StatusAtendimento;
import br.com.flowpay.atendimentos.monitoramento.application.service.DashboardApplicationService;
import br.com.flowpay.atendimentos.monitoramento.application.dto.DashboardDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class AtendimentoFlowIntegrationTest {

    @Autowired private AtendenteApplicationService atendenteService;
    @Autowired private AtendimentoApplicationService atendimentoService;
    @Autowired private DashboardApplicationService dashboardService;
    @Autowired private TimeRepository timeRepository;

    private UUID timeCartoesId;
    private UUID timeEmprestimosId;
    private UUID timeOutrosId;

    @BeforeEach
    void setUp() {
        // Times are seeded by DataSeeder, find them
        timeCartoesId = timeRepository.findByTipo(TipoTime.CARTOES).orElseThrow().getId();
        timeEmprestimosId = timeRepository.findByTipo(TipoTime.EMPRESTIMOS).orElseThrow().getId();
        timeOutrosId = timeRepository.findByTipo(TipoTime.OUTROS).orElseThrow().getId();

        // Create 2 agents for each team
        atendenteService.cadastrar("Cartao Agent 1", timeCartoesId, 3);
        atendenteService.cadastrar("Cartao Agent 2", timeCartoesId, 3);
        atendenteService.cadastrar("Emprestimo Agent 1", timeEmprestimosId, 3);
        atendenteService.cadastrar("Outros Agent 1", timeOutrosId, 3);
    }

    @Test
    void criarAtendimentoDeveDistribuirParaAtendenteDisponivel() {
        CriarAtendimentoDTO dto = new CriarAtendimentoDTO();
        dto.setAssunto("Problemas com cartao");
        dto.setDescricao("Cartao bloqueado");

        AtendimentoResponseDTO result = atendimentoService.criar(dto);

        assertNotNull(result.id());
        assertEquals(StatusAtendimento.EM_ATENDIMENTO, result.status());
        assertNotNull(result.atendenteId());
        assertEquals(timeCartoesId, result.timeId());
    }

    @Test
    void assuntoEmprestimoDeveRoteirParaTimeEmprestimos() {
        CriarAtendimentoDTO dto = new CriarAtendimentoDTO();
        dto.setAssunto("Contratacao de emprestimo");

        AtendimentoResponseDTO result = atendimentoService.criar(dto);

        assertEquals(timeEmprestimosId, result.timeId());
        assertEquals(StatusAtendimento.EM_ATENDIMENTO, result.status());
    }

    @Test
    void demaisAssuntosDeveRoteirParaTimeOutros() {
        CriarAtendimentoDTO dto = new CriarAtendimentoDTO();
        dto.setAssunto("Duvida sobre fatura");

        AtendimentoResponseDTO result = atendimentoService.criar(dto);

        assertEquals(timeOutrosId, result.timeId());
    }

    @Test
    void deveEnfileirarQuandoTodosAtendentesOcupados() {
        // Team Outros has 1 agent with capacity 3
        // Fill the agent with 3 attendances
        for (int i = 0; i < 3; i++) {
            CriarAtendimentoDTO dto = new CriarAtendimentoDTO();
            dto.setAssunto("Duvida " + i);
            atendimentoService.criar(dto);
        }

        // 4th attendance should be queued
        CriarAtendimentoDTO dto = new CriarAtendimentoDTO();
        dto.setAssunto("Outra duvida");
        AtendimentoResponseDTO result = atendimentoService.criar(dto);

        assertEquals(StatusAtendimento.EM_FILA, result.status());
        assertNull(result.atendenteId());
    }

    @Test
    void finalizarAtendimentoDeveLiberarAtendenteEReprocessarFila() {
        // Fill the agent (capacity 3 for Outros team)
        AtendimentoResponseDTO[] ativos = new AtendimentoResponseDTO[3];
        for (int i = 0; i < 3; i++) {
            CriarAtendimentoDTO dto = new CriarAtendimentoDTO();
            dto.setAssunto("Duvida " + i);
            ativos[i] = atendimentoService.criar(dto);
        }

        // Queue one more
        CriarAtendimentoDTO dtoFila = new CriarAtendimentoDTO();
        dtoFila.setAssunto("Atendimento enfileirado");
        AtendimentoResponseDTO naFila = atendimentoService.criar(dtoFila);
        assertEquals(StatusAtendimento.EM_FILA, naFila.status());

        // Finalize one active attendance -> should free agent and assign the queued one
        AtendimentoResponseDTO finalizado = atendimentoService.finalizar(ativos[0].id());
        assertEquals(StatusAtendimento.FINALIZADO, finalizado.status());

        // The queued one should now be in EM_ATENDIMENTO
        AtendimentoResponseDTO atualizado = atendimentoService.buscarPorId(naFila.id());
        assertEquals(StatusAtendimento.EM_ATENDIMENTO, atualizado.status());
        assertNotNull(atualizado.atendenteId());
    }

    @Test
    void dashboardDeveRetornarDadosAposAtendimentos() {
        CriarAtendimentoDTO dto = new CriarAtendimentoDTO();
        dto.setAssunto("Problemas com cartao");
        atendimentoService.criar(dto);

        DashboardDTO dashboard = dashboardService.getDashboard();

        assertNotNull(dashboard);
        assertEquals(3, dashboard.times().size());
        assertTrue(dashboard.totalEmAtendimento() >= 1);
    }

    @Test
    void naoDeveFinalizarAtendimentoJaFinalizado() {
        CriarAtendimentoDTO dto = new CriarAtendimentoDTO();
        dto.setAssunto("Problemas com cartao");
        AtendimentoResponseDTO criado = atendimentoService.criar(dto);

        atendimentoService.finalizar(criado.id());

        assertThrows(IllegalStateException.class, () -> atendimentoService.finalizar(criado.id()));
    }
}
