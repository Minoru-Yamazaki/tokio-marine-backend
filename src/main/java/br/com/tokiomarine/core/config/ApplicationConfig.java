package br.com.tokiomarine.core.config;

import br.com.tokiomarine.core.domain.service.TransferFeeCalculator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

/**
 * Configurações da aplicação.
 *
 * <p>Fornece o {@link Clock} para obtenção da data atual, permitindo
 * testes determinísticos, e expõe o serviço de domínio como bean.
 */
@Configuration
public class ApplicationConfig {

    /**
     * Clock utilizado para preencher a data de agendamento.
     */
    @Bean
    public Clock clock() {
        return Clock.systemDefaultZone();
    }

    /**
     * Serviço de cálculo de taxa como bean, sem anotar a própria classe
     * para manter o domínio livre de dependências do Spring.
     */
    @Bean
    public TransferFeeCalculator transferFeeCalculator() {
        return new TransferFeeCalculator();
    }
}
