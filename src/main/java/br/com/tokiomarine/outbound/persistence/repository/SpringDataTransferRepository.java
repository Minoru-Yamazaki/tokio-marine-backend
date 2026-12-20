package br.com.tokiomarine.outbound.persistence.repository;

import br.com.tokiomarine.outbound.persistence.entity.TransferJpaEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

/**
 * Repositório Spring Data para {@link TransferJpaEntity}.
 *
 * <p>Utilizado exclusivamente pelo adaptador de persistência.
 * Os casos de uso não devem referenciar esta interface diretamente.
 */
public interface SpringDataTransferRepository
        extends JpaRepository<TransferJpaEntity, String> {

    /**
     * Busca um agendamento pelo UUID armazenado como string.
     *
     * @param id UUID no formato {@code xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx}
     * @return o agendamento encontrado, ou vazio caso não exista
     */
    Optional<TransferJpaEntity> findById(String id);

    /**
     * Retorna uma página de agendamentos com ordenação fixa:
     * data de agendamento decrescente e identificador decrescente como critério secundário.
     *
     * <p>O {@link Pageable} informado controla apenas o número da página e o tamanho;
     * a ordenação é definida por esta consulta e não pode ser sobrescrita pelo chamador.
     *
     * @param pageable parâmetros de paginação
     * @return página de entidades ordenadas
     */
    @Query("SELECT t FROM TransferJpaEntity t ORDER BY t.scheduledAt DESC, t.id DESC")
    Page<TransferJpaEntity> findAllOrdered(Pageable pageable);
}
