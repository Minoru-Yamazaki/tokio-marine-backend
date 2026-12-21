package br.com.tokiomarine.outbound.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entidade JPA que representa um agendamento de transferência na tabela {@code transfers}.
 *
 * <p>Esta classe é exclusiva da camada de persistência e não deve ser usada
 * fora do pacote {@code outbound}.
 *
 * <p>O valor total ({@code amount + fee}) não é persistido, pois pode ser
 * calculado a partir dos campos armazenados.
 */
@Entity
@Table(name = "transfers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransferJpaEntity {

    /** Identificador UUID armazenado como VARCHAR(36). */
    @Id
    @Column(name = "id", nullable = false, length = 36)
    private String id;

    @Column(name = "source_account", nullable = false, length = 10)
    private String sourceAccount;

    @Column(name = "destination_account", nullable = false, length = 10)
    private String destinationAccount;

    /** Valor original da transferência. */
    @Column(name = "amount", nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    /** Taxa calculada no momento do agendamento. */
    @Column(name = "fee", nullable = false, precision = 19, scale = 2)
    private BigDecimal fee;

    /** Data prevista para a execução da transferência. */
    @Column(name = "transfer_date", nullable = false)
    private LocalDate transferDate;

    /** Data e hora em que o agendamento foi registrado. */
    @Column(name = "scheduled_at", nullable = false)
    private LocalDateTime scheduledAt;
}
