package br.com.tokiomarine.core.domain.valueobject;

import br.com.tokiomarine.core.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MoneyTest {

    @Test
    void deveNormalizarParaDuasCasasDecimais() {
        assertEquals(new BigDecimal("10.13"), Money.of(new BigDecimal("10.129")).getAmount());
        assertEquals(new BigDecimal("10.12"), Money.of(new BigDecimal("10.12")).getAmount());
    }

    @Test
    void deveAplicarArredondamentoHalfUp() {
        /* 0.005 deve subir para 0.01 (HALF_UP) */
        assertEquals(new BigDecimal("0.01"), Money.of(new BigDecimal("0.005")).getAmount());
        /* 2.345 deve subir para 2.35 */
        assertEquals(new BigDecimal("2.35"), Money.of(new BigDecimal("2.345")).getAmount());
    }

    @Test
    void deveRejeitarValorNulo() {
        assertThrows(DomainException.class, () -> Money.of((BigDecimal) null));
    }

    @Test
    void deveSomarValores() {
        Money a = Money.of(new BigDecimal("10.10"));
        Money b = Money.of(new BigDecimal("5.55"));
        assertEquals(new BigDecimal("15.65"), a.add(b).getAmount());
    }

    @Test
    void deveMultiplicarPorPercentual() {
        Money valor = Money.of(new BigDecimal("1000.00"));
        Money taxa = valor.multiplyByPercentage(new BigDecimal("0.082"));
        assertEquals(new BigDecimal("82.00"), taxa.getAmount());
    }

    @Test
    void igualdadeDeveConsiderarValorNormalizado() {
        assertEquals(Money.of(new BigDecimal("1.0")), Money.of(new BigDecimal("1.00")));
        assertEquals(Money.of(new BigDecimal("2")),   Money.of(new BigDecimal("2.00")));
    }

    @Test
    void predicadosDevemDistinguirZeroEValoresPositivos() {
        assertTrue(Money.of(new BigDecimal("0.01")).isPositive());
        assertFalse(Money.of(new BigDecimal("0.00")).isPositive());
        assertTrue(Money.of(new BigDecimal("0.00")).isNonNegative());
        assertFalse(Money.of(new BigDecimal("-0.01")).isNonNegative());
    }
}
