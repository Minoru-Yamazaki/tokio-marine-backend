package br.com.tokiomarine.core.domain.valueobject;

import br.com.tokiomarine.core.domain.exception.DomainException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AccountNumberTest {

    @Test
    void deveCriarContaValida() {
        AccountNumber conta = new AccountNumber("1234567890");
        assertEquals("1234567890", conta.getValue());
    }

    @Test
    void devePreservarZerosAEsquerda() {
        AccountNumber conta = new AccountNumber("0000000001");
        assertEquals("0000000001", conta.getValue());
    }

    @Test
    void contasComMesmoValorDevemSerIguais() {
        assertEquals(new AccountNumber("1234567890"), new AccountNumber("1234567890"));
        assertEquals(new AccountNumber("1234567890").hashCode(),
                     new AccountNumber("1234567890").hashCode());
    }

    @Test
    void contasComValoresDiferentesNaoDevemSerIguais() {
        assertNotEquals(new AccountNumber("1234567890"), new AccountNumber("0987654321"));
    }

    @Test
    void deveRejeitarValorNuloOuEmBranco() {
        assertThrows(DomainException.class, () -> new AccountNumber(null));
        assertThrows(DomainException.class, () -> new AccountNumber("   "));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "123456789",   /* menos de 10 dígitos */
            "12345678901", /* mais de 10 dígitos  */
            "",            /* vazio                */
            "12345678a",   /* caractere alfabético */
            "12345-6789",  /* hífen                */
            "123 456789"   /* espaço               */
    })
    void deveRejeitarFormatosInvalidos(String valor) {
        assertThrows(DomainException.class, () -> new AccountNumber(valor));
    }

    @Test
    void naoDeveLancarParaFormatoValido() {
        assertDoesNotThrow(() -> new AccountNumber("0000000000"));
    }
}
