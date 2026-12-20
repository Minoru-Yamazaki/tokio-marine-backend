package br.com.tokiomarine.outbound.persistence.adapter;

import br.com.tokiomarine.core.application.port.outbound.TransferFeeRangeRepository;
import br.com.tokiomarine.core.domain.model.TransferFeeRange;
import br.com.tokiomarine.outbound.persistence.mapper.TransferFeeRangePersistenceMapper;
import br.com.tokiomarine.outbound.persistence.repository.SpringDataTransferFeeRangeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Adaptador de persistência que implementa a porta {@link TransferFeeRangeRepository}
 * utilizando Spring Data JPA.
 */
@Repository
@RequiredArgsConstructor
public class TransferFeeRangeRepositoryAdapter implements TransferFeeRangeRepository {

    private final SpringDataTransferFeeRangeRepository springDataRepository;
    private final TransferFeeRangePersistenceMapper mapper;

    @Override
    public List<TransferFeeRange> findAll() {
        return springDataRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}
