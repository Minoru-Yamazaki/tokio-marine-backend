package br.com.tokiomarine.outbound.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import java.math.BigDecimal;

/**
 * Entidade JPA que representa uma faixa de taxa na tabela {@code transfer_fee_ranges}.
 *
 * <p>Esta classe é exclusiva da camada de persistência e não deve ser usada
 * fora do pacote {@code outbound}.
 */
@Entity
@Table(name = "transfer_fee_ranges")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransferFeeRangeJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "minimum_days", nullable = false)
    private Integer minimumDays;

    @Column(name = "maximum_days", nullable = false)
    private Integer maximumDays;

    /** Taxa fixa em reais. */
    @Column(name = "fixed_fee", nullable = false, precision = 19, scale = 2)
    private BigDecimal fixedFee;

    /** Percentual representado como fração decimal (ex.: 8,20% → 0.082000). */
    @Column(name = "percentage", nullable = false, precision = 7, scale = 6)
    private BigDecimal percentage;
}
