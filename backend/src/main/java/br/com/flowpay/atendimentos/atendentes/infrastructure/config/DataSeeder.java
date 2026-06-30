package br.com.flowpay.atendimentos.atendentes.infrastructure.config;

import br.com.flowpay.atendimentos.atendentes.domain.entity.Time;
import br.com.flowpay.atendimentos.atendentes.domain.repository.TimeRepository;
import br.com.flowpay.atendimentos.atendentes.domain.valueobject.TipoTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Seeds the 3 default teams on startup if they don't exist. */
@Configuration
public class DataSeeder {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    @Bean
    ApplicationRunner seedTeams(TimeRepository timeRepository) {
        return args -> {
            for (TipoTime tipo : TipoTime.values()) {
                if (!timeRepository.existsByTipo(tipo)) {
                    Time time = Time.novo(tipo.getNome(), tipo);
                    timeRepository.save(time);
                    log.info("Time criado: {} ({})", time.getNome(), time.getTipo());
                }
            }
        };
    }
}
