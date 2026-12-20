package br.com.tokiomarine.core.domain.model;

import br.com.tokiomarine.core.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TransferFeeRangeTest {

    private TransferFeeRange faixa(int min, int max, String fixa, String percentual) {
        return new TransferFeeRange(1L, min, max,
                new BigDecimal(fixa), new BigDecimal(percentual));
    }

    @Test
    void deveCriarFaixaValida() {
        TransferFeeRange faixa = faixa(11, 20, "0.00", "0.082");
        assertTrue(faixa.contains(15));
    }

    @Test
    void limitesDevemSerInclusivos() {
        TransferFeeRange faixa = faixa(11, 20, "0.00", "0.082");
        assertTrue(faixa.contains(11));
        assertTrue(faixa.contains(20));
        assertFalse(faixa.contains(10));
        assertFalse(faixa.contains(21));
    }

    @Test
    void deveRejeitarLimiteMinimoNegativo() {
        assertThrows(DomainException.class, () -> faixa(-1, 10, "3.00", "0.025"));
    }

    @Test
    void deveRejeitarLimiteMaximoMenorQueOMinimo() {
        assertThrows(DomainException.class, () -> faixa(20, 11, "3.00", "0.025"));
    }

    @Test
    void deveRejeitarTaxaFixaNegativa() {
        assertThrows(DomainException.class, () -> faixa(1, 10, "-1.00", "0.0"));
    }

    @Test
    void deveRejeitarPercentualNegativo() {
        assertThrows(DomainException.class, () -> faixa(1, 10, "12.00", "-0.01"));
    }

    @Test
    void deveRejeitarLimitesNulos() {
        assertThrows(DomainException.class,
                () -> new TransferFeeRange(1L, null, 10,
                        new BigDecimal("0.00"), new BigDecimal("0.0")));
        assertThrows(DomainException.class,
                () -> new TransferFeeRange(1L, 0, null,
                        new BigDecimal("0.00"), new BigDecimal("0.0")));
    }
}
