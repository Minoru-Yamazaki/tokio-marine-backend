package br.com.tokiomarine.core.application.dto;

import br.com.tokiomarine.core.domain.model.Transfer;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Resultado devolvido pelos casos de uso ao adaptador inbound.
 *
 * <p>Expõe apenas tipos primitivos e de biblioteca, mantendo os modelos
 * de domínio encapsulados no core.
 */
@Getter
@Builder
public class TransferResult {

    private final UUID id;
    private final String sourceAccount;
    private final String destinationAccount;
    private final BigDecimal amount;
    private final BigDecimal fee;
    private final BigDecimal totalAmount;
    private final LocalDate transferDate;
    private final LocalDateTime scheduledAt;

    /**
     * Converte um modelo de domínio para o resultado.
     *
     * @param transfer agendamento de domínio
     * @return resultado correspondente
     */
    public static TransferResult from(Transfer transfer) {
        return TransferResult.builder()
                .id(transfer.getId())
                .sourceAccount(transfer.getSourceAccount().getValue())
                .destinationAccount(transfer.getDestinationAccount().getValue())
                .amount(transfer.getAmount().getAmount())
                .fee(transfer.getFee().getAmount())
                .totalAmount(transfer.getTotalAmount().getAmount())
                .transferDate(transfer.getTransferDate())
                .scheduledAt(transfer.getScheduledAt())
                .build();
    }
}
