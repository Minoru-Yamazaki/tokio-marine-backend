package br.com.tokiomarine.outbound.persistence.mapper;

import br.com.tokiomarine.core.domain.model.TransferFeeRange;
import br.com.tokiomarine.outbound.persistence.entity.TransferFeeRangeJpaEntity;
import org.mapstruct.Mapper;

/**
 * Mapper de persistência para {@link TransferFeeRange}.
 *
 * <p>Converte entre o modelo de domínio e a entidade JPA.
 * Nenhuma regra de negócio deve ser implementada aqui.
 */
@Mapper(componentModel = "spring")
public interface TransferFeeRangePersistenceMapper {

    /**
     * Converte uma entidade JPA para o modelo de domínio.
     *
     * @param entity entidade lida do banco de dados
     * @return modelo de domínio correspondente
     */
    TransferFeeRange toDomain(TransferFeeRangeJpaEntity entity);

    /**
     * Converte o modelo de domínio para uma entidade JPA.
     *
     * @param domain modelo de domínio
     * @return entidade pronta para persistência
     */
    TransferFeeRangeJpaEntity toEntity(TransferFeeRange domain);
}
