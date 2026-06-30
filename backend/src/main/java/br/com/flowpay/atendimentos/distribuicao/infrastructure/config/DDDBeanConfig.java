package br.com.flowpay.atendimentos.distribuicao.infrastructure.config;

import br.com.flowpay.atendimentos.atendentes.domain.repository.AtendenteRepository;
import br.com.flowpay.atendimentos.distribuicao.domain.service.DistribuicaoService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Registers domain services as Spring beans without polluting the domain layer with annotations. */
@Configuration
public class DDDBeanConfig {

    @Bean
    public DistribuicaoService distribuicaoService(AtendenteRepository atendenteRepository) {
        return new DistribuicaoService(atendenteRepository);
    }
}
