package br.com.tokiomarine.core.application.usecase;

import br.com.tokiomarine.core.application.dto.TransferResult;
import br.com.tokiomarine.core.application.port.outbound.TransferRepository;
import br.com.tokiomarine.core.domain.exception.DomainException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * Caso de uso responsável por consultar um agendamento pelo identificador.
 */
@Service
@RequiredArgsConstructor
public class GetTransferUseCase {

    private final TransferRepository transferRepository;

    /**
     * Consulta um agendamento pelo identificador.
     *
     * @param id identificador do agendamento
     * @return resultado do agendamento encontrado
     * @throws DomainException caso o agendamento não exista (HTTP 404)
     */
    public TransferResult execute(UUID id) {
        return transferRepository.findById(id)
                .map(TransferResult::from)
                .orElseThrow(() -> DomainException.transferNotFound(id));
    }
}
