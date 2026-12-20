package br.com.tokiomarine.outbound.persistence.repository;

import br.com.tokiomarine.outbound.persistence.entity.TransferFeeRangeJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repositório Spring Data para {@link TransferFeeRangeJpaEntity}.
 *
 * <p>Utilizado exclusivamente pelo adaptador de persistência.
 * Os casos de uso não devem referenciar esta interface diretamente.
 */
public interface SpringDataTransferFeeRangeRepository
        extends JpaRepository<TransferFeeRangeJpaEntity, Long> {

    /**
     * Retorna todas as faixas de taxa cadastradas.
     *
     * <p>Sobrescreve o {@code findAll} herdado apenas para tornar
     * a intenção explícita na interface.
     */
    List<TransferFeeRangeJpaEntity> findAll();
}
