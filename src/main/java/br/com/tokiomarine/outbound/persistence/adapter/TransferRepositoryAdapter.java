package br.com.tokiomarine.outbound.persistence.adapter;

import br.com.tokiomarine.core.application.port.outbound.TransferRepository;
import br.com.tokiomarine.core.domain.model.Transfer;
import br.com.tokiomarine.outbound.persistence.entity.TransferJpaEntity;
import br.com.tokiomarine.outbound.persistence.mapper.TransferPersistenceMapper;
import br.com.tokiomarine.outbound.persistence.repository.SpringDataTransferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * Adaptador de persistência que implementa a porta {@link TransferRepository}
 * utilizando Spring Data JPA.
 */
@Repository
@RequiredArgsConstructor
public class TransferRepositoryAdapter implements TransferRepository {

    private final SpringDataTransferRepository springDataRepository;
    private final TransferPersistenceMapper mapper;

    @Override
    public Transfer save(Transfer transfer) {
        TransferJpaEntity entity = mapper.toEntity(transfer);
        TransferJpaEntity saved = springDataRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Transfer> findById(UUID id) {
        return springDataRepository.findById(id.toString())
                .map(mapper::toDomain);
    }

    @Override
    public void deleteById(UUID id) {
        springDataRepository.deleteById(id.toString());
    }

    @Override
    public Page<Transfer> findAll(Pageable pageable) {
        Page<TransferJpaEntity> page = springDataRepository.findAllOrdered(pageable);
        return page.map(mapper::toDomain);
    }
}
