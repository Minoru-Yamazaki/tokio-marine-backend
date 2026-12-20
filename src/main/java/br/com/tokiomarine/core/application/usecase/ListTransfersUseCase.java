package br.com.tokiomarine.core.application.usecase;

import br.com.tokiomarine.core.application.port.outbound.TransferRepository;
import br.com.tokiomarine.core.domain.model.Transfer;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 * Caso de uso responsável por consultar o extrato paginado de agendamentos.
 */
@Service
@RequiredArgsConstructor
public class ListTransfersUseCase {

    private final TransferRepository transferRepository;

    /**
     * Consulta o extrato paginado de agendamentos.
     *
     * <p>A ordenação é fixa: data de agendamento decrescente e
     * identificador decrescente como critério secundário.
     *
     * @param pageable parâmetros de paginação
     * @return página de agendamentos com os metadados preservados
     */
    public Page<Transfer> execute(Pageable pageable) {
        return transferRepository.findAll(pageable);
    }
}
