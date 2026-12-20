package br.com.tokiomarine.core.domain.valueobject;

import br.com.tokiomarine.core.domain.exception.DomainException;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Value Object que representa um valor monetário com precisão de duas casas decimais.
 *
 * <p>Utiliza {@link BigDecimal} com arredondamento {@code HALF_UP}.
 * Nunca utilize {@code float} ou {@code double} para construir instâncias.
 */
@Getter
@EqualsAndHashCode
public final class Money {

    private static final int SCALE = 2;
    private static final RoundingMode ARREDONDAMENTO = RoundingMode.HALF_UP;

    private final BigDecimal amount;

    private Money(BigDecimal amount) {
        this.amount = amount.setScale(SCALE, ARREDONDAMENTO);
    }

    /**
     * Cria um {@code Money} a partir de um {@link BigDecimal}.
     *
     * @param amount valor monetário; não pode ser nulo
     */
    public static Money of(BigDecimal amount) {
        if (amount == null) {
            throw DomainException.invalidMoney("O valor monetário não pode ser nulo.");
        }
        return new Money(amount);
    }

    /**
     * Retorna a soma deste valor com {@code outro}.
     *
     * @param outro parcela a somar; não pode ser nulo
     */
    public Money add(Money outro) {
        if (outro == null) {
            throw DomainException.invalidMoney("O valor a somar não pode ser nulo.");
        }
        return new Money(this.amount.add(outro.amount));
    }

    /**
     * Multiplica este valor por um percentual representado como fração decimal.
     *
     * <p>Exemplo: para 8,20% passar {@code new BigDecimal("0.082")}.
     *
     * @param percentual percentual na forma decimal; não pode ser nulo
     */
    public Money multiplyByPercentage(BigDecimal percentual) {
        if (percentual == null) {
            throw DomainException.invalidMoney("O percentual não pode ser nulo.");
        }
        return new Money(this.amount.multiply(percentual));
    }

    /** Retorna {@code true} se o valor for maior que zero. */
    public boolean isPositive() {
        return amount.compareTo(BigDecimal.ZERO) > 0;
    }

    /** Retorna {@code true} se o valor for maior ou igual a zero. */
    public boolean isNonNegative() {
        return amount.compareTo(BigDecimal.ZERO) >= 0;
    }

    @Override
    public String toString() {
        return amount.toPlainString();
    }
}
