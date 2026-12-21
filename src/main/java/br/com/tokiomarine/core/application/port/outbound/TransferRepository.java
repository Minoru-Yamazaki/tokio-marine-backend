package br.com.tokiomarine.core.application.port.outbound;

import br.com.tokiomarine.core.domain.model.Transfer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

/**
 * Porta de saída para persistência de agendamentos de transferência.
 *
 * <p>Declarada no core; a implementação fica no adaptador outbound.
 * Os casos de uso não acessam diretamente os repositórios Spring Data.
 */
public interface TransferRepository {

    /**
     * Persiste um agendamento.
     *
     * @param transfer agendamento a ser persistido
     * @return agendamento persistido
     */
    Transfer save(Transfer transfer);

    /**
     * Busca um agendamento pelo identificador.
     *
     * @param id identificador do agendamento
     * @return agendamento encontrado, ou vazio caso não exista
     */
    Optional<Transfer> findById(UUID id);

    /**
     * Exclui um agendamento pelo identificador.
     *
     * <p>Não lança erro caso o identificador não exista; a verificação
     * de existência é responsabilidade do caso de uso.
     *
     * @param id identificador do agendamento
     */
    void deleteById(UUID id);

    /**
     * Consulta os agendamentos de forma paginada.
     *
     * <p>A ordenação é fixa: data de agendamento decrescente e
     * identificador decrescente como critério secundário.
     *
     * @param pageable parâmetros de paginação
     * @return página de agendamentos
     */
    Page<Transfer> findAll(Pageable pageable);
}
