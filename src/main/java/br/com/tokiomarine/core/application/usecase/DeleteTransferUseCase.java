package br.com.tokiomarine.core.application.usecase;

import br.com.tokiomarine.core.application.port.outbound.TransferRepository;
import br.com.tokiomarine.core.domain.exception.DomainException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * Caso de uso responsável por excluir um agendamento pelo identificador.
 */
@Service
@RequiredArgsConstructor
public class DeleteTransferUseCase {

    private final TransferRepository transferRepository;

    /**
     * Exclui um agendamento pelo identificador.
     *
     * @param id identificador do agendamento
     * @throws DomainException caso o agendamento não exista (HTTP 404)
     */
    public void execute(UUID id) {
        transferRepository.findById(id)
                .orElseThrow(() -> DomainException.transferNotFound(id));
        transferRepository.deleteById(id);
    }
}
