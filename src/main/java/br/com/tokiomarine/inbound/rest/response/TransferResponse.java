package br.com.tokiomarine.inbound.rest.response;

import br.com.tokiomarine.core.application.dto.TransferResult;
import br.com.tokiomarine.core.domain.model.Transfer;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Resposta REST que representa um agendamento de transferência.
 *
 * <p>O contrato HTTP não expõe entidades JPA nem modelos de domínio.
 */
@Getter
@Builder
public class TransferResponse {

    private final UUID id;
    private final String sourceAccount;
    private final String destinationAccount;
    private final BigDecimal amount;
    private final BigDecimal fee;
    private final BigDecimal totalAmount;
    private final LocalDate transferDate;

    /** Data e hora do agendamento, no formato {@code yyyy-MM-dd HH:mm:ss}. */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private final LocalDateTime scheduledAt;

    /**
     * Converte um resultado de caso de uso para a resposta REST.
     */
    public static TransferResponse from(TransferResult result) {
        return TransferResponse.builder()
                .id(result.getId())
                .sourceAccount(result.getSourceAccount())
                .destinationAccount(result.getDestinationAccount())
                .amount(result.getAmount())
                .fee(result.getFee())
                .totalAmount(result.getTotalAmount())
                .transferDate(result.getTransferDate())
                .scheduledAt(result.getScheduledAt())
                .build();
    }

    /**
     * Converte diretamente um modelo de domínio para a resposta REST.
     */
    public static TransferResponse from(Transfer transfer) {
        return from(TransferResult.from(transfer));
    }
}
