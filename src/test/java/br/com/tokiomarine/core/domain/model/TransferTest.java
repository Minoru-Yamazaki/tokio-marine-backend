package br.com.tokiomarine.core.domain.model;

import br.com.tokiomarine.core.domain.exception.DomainException;
import br.com.tokiomarine.core.domain.valueobject.AccountNumber;
import br.com.tokiomarine.core.domain.valueobject.Money;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TransferTest {

    private static final UUID ID = UUID.randomUUID();
    private static final LocalDate HOJE = LocalDate.of(2026, 12, 20);
    private static final LocalDateTime AGORA = LocalDateTime.of(2026, 12, 20, 10, 30, 15);

    private Transfer nova(Money amount, Money fee, LocalDate transferDate,
                         String source, String destination) {
        return new Transfer(ID,
                new AccountNumber(source),
                new AccountNumber(destination),
                amount, fee, transferDate, AGORA);
    }

    @Test
    void deveCriarTransferenciaValida() {
        Transfer t = nova(Money.of(new BigDecimal("1000.00")),
                Money.of(new BigDecimal("28.00")),
                HOJE.plusDays(15),
                "1234567890", "0987654321");
        assertEquals(ID, t.getId());
        assertEquals("1234567890", t.getSourceAccount().getValue());
    }

    @Test
    void valorTotalDeveSerValorSomadoATaxa() {
        Transfer t = nova(Money.of(new BigDecimal("1000.00")),
                Money.of(new BigDecimal("28.00")),
                HOJE, "1234567890", "0987654321");
        assertEquals(new BigDecimal("1028.00"), t.getTotalAmount().getAmount());
    }

    @Test
    void devePermitirTransferenciaParaOMesmoDia() {
        nova(Money.of(new BigDecimal("1000.00")), Money.of(new BigDecimal("28.00")),
                HOJE, "1234567890", "0987654321");
    }

    @Test
    void deveRejeitarContasIguais() {
        assertThrows(DomainException.class, () -> nova(
                Money.of(new BigDecimal("1000.00")), Money.of(new BigDecimal("28.00")),
                HOJE.plusDays(1), "1234567890", "1234567890"));
    }

    @Test
    void deveRejeitarValorOriginalNaoPositivo() {
        assertThrows(DomainException.class, () -> nova(
                Money.of(new BigDecimal("0.00")), Money.of(new BigDecimal("28.00")),
                HOJE.plusDays(1), "1234567890", "0987654321"));
    }

    @Test
    void deveRejeitarTaxaNegativa() {
        assertThrows(DomainException.class, () -> nova(
                Money.of(new BigDecimal("1000.00")), Money.of(new BigDecimal("-0.01")),
                HOJE.plusDays(1), "1234567890", "0987654321"));
    }

    @Test
    void deveRejeitarDataDeTransferenciaAnteriorAoAgendamento() {
        assertThrows(DomainException.class, () -> nova(
                Money.of(new BigDecimal("1000.00")), Money.of(new BigDecimal("28.00")),
                HOJE.minusDays(1), "1234567890", "0987654321"));
    }
}
