package br.com.tokiomarine.core.domain.exception;

import lombok.Getter;
import java.util.UUID;

/**
 * Exceção de domínio única com um código de erro e o status HTTP
 * que a camada REST deve retornar.
 * Utilize os factory methods estáticos em vez de construir diretamente.
 */
@Getter
public final class DomainException extends RuntimeException {

    private final String code;
    private final int    statusCode;

    private DomainException(String code, int statusCode, String message) {
        super(message);
        this.code       = code;
        this.statusCode = statusCode;
    }

    /** 422 - nenhuma faixa de taxa cobre a quantidade de dias informada. */
    public static DomainException feeNotApplicable(int days) {
        return new DomainException("CODE-001",
                422, "Não existe faixa de taxa aplicável para uma transferência agendada com " + days + " dia(s) de antecedência.");
    }

    /** 404 - agendamento não encontrado. */
    public static DomainException transferNotFound(UUID id) {
        return new DomainException("CODE-002", 404,
                "Agendamento não encontrado: " + id);
    }

    /** 400 - formato do número de conta inválido. */
    public static DomainException invalidAccountNumber(String reason) {
        return new DomainException("CODE-003",
                400, reason);
    }
}
