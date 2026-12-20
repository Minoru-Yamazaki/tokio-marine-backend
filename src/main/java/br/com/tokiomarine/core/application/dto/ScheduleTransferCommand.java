package br.com.tokiomarine.core.application.dto;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Comando de entrada para o caso de agendamento de transferência.
 */
@Getter
@Builder
public class ScheduleTransferCommand {

    /** Conta de origem com 10 dígitos numéricos. */
    private final String sourceAccount;

    /** Conta de destino com 10 dígitos numéricos. */
    private final String destinationAccount;

    /** Valor original da transferência. */
    private final BigDecimal amount;

    /** Data prevista para a transferência. */
    private final LocalDate transferDate;
}
