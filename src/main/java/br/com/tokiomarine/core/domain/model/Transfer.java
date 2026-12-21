package br.com.tokiomarine.core.domain.model;

import br.com.tokiomarine.core.domain.exception.DomainException;
import br.com.tokiomarine.core.domain.valueobject.AccountNumber;
import br.com.tokiomarine.core.domain.valueobject.Money;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Representa um agendamento de transferência financeira.
 *
 * <p>As regras de negócio são aplicadas no construtor:
 * <ul>
 *   <li>Conta de origem diferente da conta de destino.</li>
 *   <li>Valor original maior que zero.</li>
 *   <li>Taxa não negativa.</li>
 *   <li>Data de transferência igual ou posterior à data de agendamento.</li>
 * </ul>
 *
 * <p>O valor total ({@code amount + fee}) é calculado sob demanda e não é persistido.
 */
@Getter
public final class Transfer {

    private final UUID          id;
    private final AccountNumber sourceAccount;
    private final AccountNumber destinationAccount;
    private final Money         amount;
    private final Money         fee;
    private final LocalDate     transferDate;
    private final LocalDateTime scheduledAt;

    public Transfer(UUID id,
                    AccountNumber sourceAccount,
                    AccountNumber destinationAccount,
                    Money amount,
                    Money fee,
                    LocalDate transferDate,
                    LocalDateTime scheduledAt) {

        if (sourceAccount == null) {
            throw DomainException.invalidTransfer("A conta de origem não pode ser nula.");
        }
        if (destinationAccount == null) {
            throw DomainException.invalidTransfer("A conta de destino não pode ser nula.");
        }
        if (sourceAccount.equals(destinationAccount)) {
            throw DomainException.invalidTransfer(
                    "A conta de origem e a conta de destino devem ser diferentes.");
        }
        if (amount == null || !amount.isPositive()) {
            throw DomainException.invalidTransfer(
                    "O valor da transferência deve ser maior que zero.");
        }
        if (fee == null || !fee.isNonNegative()) {
            throw DomainException.invalidTransfer("A taxa não pode ser negativa.");
        }
        if (transferDate == null) {
            throw DomainException.invalidTransfer("A data de transferência não pode ser nula.");
        }
        if (scheduledAt == null) {
            throw DomainException.invalidTransfer("A data de agendamento não pode ser nula.");
        }
        if (transferDate.isBefore(scheduledAt.toLocalDate())) {
            throw DomainException.invalidTransfer(
                    "A data de transferência deve ser igual ou posterior à data de agendamento.");
        }

        this.id                 = id;
        this.sourceAccount      = sourceAccount;
        this.destinationAccount = destinationAccount;
        this.amount             = amount;
        this.fee                = fee;
        this.transferDate       = transferDate;
        this.scheduledAt        = scheduledAt;
    }

    /**
     * Retorna o valor total da operação: valor original somado à taxa.
     */
    public Money getTotalAmount() {
        return amount.add(fee);
    }
}
