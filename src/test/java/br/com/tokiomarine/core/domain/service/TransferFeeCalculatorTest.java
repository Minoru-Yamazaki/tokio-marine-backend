package br.com.tokiomarine.core.domain.service;

import br.com.tokiomarine.core.domain.exception.DomainException;
import br.com.tokiomarine.core.domain.model.TransferFeeRange;
import br.com.tokiomarine.core.domain.valueobject.Money;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TransferFeeCalculatorTest {

    private TransferFeeCalculator calculator;
    private List<TransferFeeRange> faixas;

    @BeforeEach
    void setUp() {
        calculator = new TransferFeeCalculator();
        faixas = Arrays.asList(
                faixa(0, 0, "3.00", "0.025"),
                faixa(1, 10, "12.00", "0.0"),
                faixa(11, 20, "0.00", "0.082"),
                faixa(21, 30, "0.00", "0.069"),
                faixa(31, 40, "0.00", "0.047"),
                faixa(41, 50, "0.00", "0.017"));
    }

    private TransferFeeRange faixa(int min, int max, String fixa, String percentual) {
        return new TransferFeeRange(1L, min, max,
                new BigDecimal(fixa), new BigDecimal(percentual));
    }

    private Money taxa(int dias) {
        return calculator.calculate(Money.of(new BigDecimal("1000.00")), dias, faixas);
    }

    @Test
    void mesmoDiaDeveAplicarTaxaFixaMaisPercentual() {
        /* 3.00 + 2.5% de 1000 = 28.00 */
        assertEquals(new BigDecimal("28.00"), taxa(0).getAmount());
    }

    @Test
    void faixaDe1A10DiasDeveAplicarApenasTaxaFixa() {
        assertEquals(new BigDecimal("12.00"), taxa(1).getAmount());
        assertEquals(new BigDecimal("12.00"), taxa(10).getAmount());
    }

    @Test
    void faixaDe11A20DiasDeveAplicarApenasPercentual() {
        assertEquals(new BigDecimal("82.00"), taxa(11).getAmount());
        assertEquals(new BigDecimal("82.00"), taxa(20).getAmount());
    }

    @Test
    void faixaDe21A30DiasDeveAplicarApenasPercentual() {
        assertEquals(new BigDecimal("69.00"), taxa(21).getAmount());
    }

    @Test
    void faixaDe31A40DiasDeveAplicarApenasPercentual() {
        assertEquals(new BigDecimal("47.00"), taxa(31).getAmount());
    }

    @Test
    void faixaDe41A50DiasDeveAplicarApenasPercentual() {
        assertEquals(new BigDecimal("17.00"), taxa(41).getAmount());
        assertEquals(new BigDecimal("17.00"), taxa(50).getAmount());
    }

    @Test
    void percentualDeveSerCalculadoSobreOValorOriginal() {
        Money taxa = calculator.calculate(
                Money.of(new BigDecimal("200.00")), 15, faixas);
        /* 8.2% de 200 = 16.40 */
        assertEquals(new BigDecimal("16.40"), taxa.getAmount());
    }

    @Test
    void deveLancarExcecaoQuandoNaoHouverFaixaAplicavel() {
        DomainException ex = assertThrows(DomainException.class, () -> taxa(60));
        assertEquals(422, ex.getStatusCode());
    }

    @Test
    void deveLancarExcecaoQuandoAListaDeFaixasForVazia() {
        assertThrows(DomainException.class,
                () -> calculator.calculate(Money.of(new BigDecimal("1000.00")), 0,
                        Collections.emptyList()));
    }

    @Test
    void deveLancarExcecaoQuandoOValorForNulo() {
        assertThrows(DomainException.class,
                () -> calculator.calculate(null, 0, faixas));
    }
}
