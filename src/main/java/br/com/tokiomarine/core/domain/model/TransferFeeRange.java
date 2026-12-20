package br.com.tokiomarine.core.domain.model;

import br.com.tokiomarine.core.domain.exception.DomainException;
import lombok.Getter;

import java.math.BigDecimal;

/**
 * Representa uma faixa de dias e as respectivas taxas aplicáveis a um agendamento.
 *
 * <p>O percentual é armazenado como fração decimal.
 * Exemplo: 8,20% é representado como {@code 0.082}.
 */
@Getter
public final class TransferFeeRange {

    private final Long id;
    private final Integer minimumDays;
    private final Integer maximumDays;
    private final BigDecimal fixedFee;
    private final BigDecimal percentage;

    public TransferFeeRange(Long id,
                            Integer minimumDays,
                            Integer maximumDays,
                            BigDecimal fixedFee,
                            BigDecimal percentage) {

        if (minimumDays == null || minimumDays < 0) {
            throw DomainException.invalidFeeRange(
                    "O limite mínimo de dias deve ser maior ou igual a zero.");
        }
        if (maximumDays == null || maximumDays < minimumDays) {
            throw DomainException.invalidFeeRange(
                    "O limite máximo de dias deve ser maior ou igual ao limite mínimo.");
        }
        if (fixedFee == null || fixedFee.compareTo(BigDecimal.ZERO) < 0) {
            throw DomainException.invalidFeeRange(
                    "A taxa fixa não pode ser negativa.");
        }
        if (percentage == null || percentage.compareTo(BigDecimal.ZERO) < 0) {
            throw DomainException.invalidFeeRange(
                    "O percentual não pode ser negativo.");
        }

        this.id          = id;
        this.minimumDays = minimumDays;
        this.maximumDays = maximumDays;
        this.fixedFee    = fixedFee;
        this.percentage  = percentage;
    }

    /**
     * Verifica se a quantidade de dias informada está dentro desta faixa.
     *
     * <p>Os limites são inclusivos.
     *
     * @param days quantidade de dias entre o agendamento e a transferência
     * @return {@code true} se {@code days} estiver no intervalo {@code [minimumDays, maximumDays]}
     */
    public boolean contains(int days) {
        return days >= minimumDays && days <= maximumDays;
    }
}
