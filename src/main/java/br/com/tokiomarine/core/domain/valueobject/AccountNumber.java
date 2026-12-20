package br.com.tokiomarine.core.domain.valueobject;

import br.com.tokiomarine.core.domain.exception.DomainException;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.regex.Pattern;

@Getter
@ToString
@EqualsAndHashCode
public final class AccountNumber {

    private static final Pattern TEN_DIGITS = Pattern.compile("^\\d{10}$");

    private final String value;

    public AccountNumber(String value) {
        if (value == null || value.isBlank()) {
            throw DomainException.invalidAccountNumber("Número da conta não pode ser nulo ou em branco.");
        }
        if (!TEN_DIGITS.matcher(value).matches()) {
            throw DomainException.invalidAccountNumber(
                    "Número da conta de conter exatamente 10 dígitos, mas foi: " + value + ".");
        }
        this.value = value;
    }

}
