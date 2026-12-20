package br.com.tokiomarine.inbound.rest.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Corpo da requisição de agendamento de transferência.
 *
 * <p>Os dados inválidos são identificados pelo Bean Validation antes
 * da execução do caso de uso.
 */
@Getter
public class ScheduleTransferRequest {

    @NotBlank(message = "A conta de origem é obrigatória.")
    @Pattern(regexp = "^\\d{10}$", message = "A conta de origem deve conter exatamente 10 dígitos numéricos.")
    @JsonProperty("sourceAccount")
    private final String sourceAccount;

    @NotBlank(message = "A conta de destino é obrigatória.")
    @Pattern(regexp = "^\\d{10}$", message = "A conta de destino deve conter exatamente 10 dígitos numéricos.")
    @JsonProperty("destinationAccount")
    private final String destinationAccount;

    @NotNull(message = "O valor da transferência é obrigatório.")
    @DecimalMin(value = "0.01", message = "O valor da transferência deve ser maior que zero.")
    @JsonProperty("amount")
    private final BigDecimal amount;

    @NotNull(message = "A data de transferência é obrigatória.")
    @JsonProperty("transferDate")
    private final LocalDate transferDate;

    public ScheduleTransferRequest(String sourceAccount,
                                   String destinationAccount,
                                   BigDecimal amount,
                                   LocalDate transferDate) {
        this.sourceAccount     = sourceAccount;
        this.destinationAccount = destinationAccount;
        this.amount            = amount;
        this.transferDate      = transferDate;
    }
}
