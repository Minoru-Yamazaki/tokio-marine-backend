package br.com.tokiomarine.outbound.persistence.mapper;

import br.com.tokiomarine.core.domain.model.Transfer;
import br.com.tokiomarine.core.domain.valueobject.AccountNumber;
import br.com.tokiomarine.core.domain.valueobject.Money;
import br.com.tokiomarine.outbound.persistence.entity.TransferJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Mapper de persistência para {@link Transfer}.
 *
 * <p>Converte entre o modelo de domínio e a entidade JPA, isolando
 * os detalhes de persistência do núcleo da aplicação.
 * Nenhuma regra de negócio deve ser implementada aqui.
 */
@Mapper(componentModel = "spring")
public interface TransferPersistenceMapper {

    /**
     * Converte uma entidade JPA para o modelo de domínio.
     *
     * @param entity entidade lida do banco de dados
     * @return modelo de domínio correspondente
     */
    @Mapping(target = "id",                 expression = "java(java.util.UUID.fromString(entity.getId()))")
    @Mapping(target = "sourceAccount",      expression = "java(toAccountNumber(entity.getSourceAccount()))")
    @Mapping(target = "destinationAccount", expression = "java(toAccountNumber(entity.getDestinationAccount()))")
    @Mapping(target = "amount",             expression = "java(toMoney(entity.getAmount()))")
    @Mapping(target = "fee",                expression = "java(toMoney(entity.getFee()))")
    Transfer toDomain(TransferJpaEntity entity);

    /**
     * Converte o modelo de domínio para uma entidade JPA.
     *
     * @param domain modelo de domínio
     * @return entidade pronta para persistência
     */
    @Mapping(target = "id",                 expression = "java(domain.getId().toString())")
    @Mapping(target = "sourceAccount",      expression = "java(domain.getSourceAccount().getValue())")
    @Mapping(target = "destinationAccount", expression = "java(domain.getDestinationAccount().getValue())")
    @Mapping(target = "amount",             expression = "java(domain.getAmount().getAmount())")
    @Mapping(target = "fee",                expression = "java(domain.getFee().getAmount())")
    TransferJpaEntity toEntity(Transfer domain);

    /** Converte uma {@link String} para {@link AccountNumber}. */
    default AccountNumber toAccountNumber(String value) {
        return new AccountNumber(value);
    }

    /** Converte um {@link BigDecimal} para {@link Money}. */
    default Money toMoney(BigDecimal value) {
        return Money.of(value);
    }
}
