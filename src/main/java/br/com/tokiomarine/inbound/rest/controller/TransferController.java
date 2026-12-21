package br.com.tokiomarine.inbound.rest.controller;

import br.com.tokiomarine.core.application.dto.ScheduleTransferCommand;
import br.com.tokiomarine.core.application.dto.TransferResult;
import br.com.tokiomarine.core.application.usecase.DeleteTransferUseCase;
import br.com.tokiomarine.core.application.usecase.GetTransferUseCase;
import br.com.tokiomarine.core.application.usecase.ListTransfersUseCase;
import br.com.tokiomarine.core.application.usecase.ScheduleTransferUseCase;
import br.com.tokiomarine.inbound.rest.request.ScheduleTransferRequest;
import br.com.tokiomarine.inbound.rest.response.TransferPageResponse;
import br.com.tokiomarine.inbound.rest.response.TransferResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.validation.annotation.Validated;

import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import java.util.UUID;

/**
 * Controller REST que expõe os endpoints de agendamento e consulta
 * de transferências.
 */
@Validated
@RestController
@RequestMapping("/api/transfers")
@RequiredArgsConstructor
public class TransferController {

    private final ScheduleTransferUseCase scheduleTransferUseCase;
    private final GetTransferUseCase getTransferUseCase;
    private final ListTransfersUseCase listTransfersUseCase;
    private final DeleteTransferUseCase deleteTransferUseCase;

    /**
     * Agenda uma nova transferência.
     *
     * @return HTTP 201 com os dados do agendamento registrado
     */
    @PostMapping
    public ResponseEntity<TransferResponse> schedule(@Valid @RequestBody ScheduleTransferRequest request) {
        ScheduleTransferCommand command = ScheduleTransferCommand.builder()
                .sourceAccount(request.getSourceAccount())
                .destinationAccount(request.getDestinationAccount())
                .amount(request.getAmount())
                .transferDate(request.getTransferDate())
                .build();

        TransferResult result = scheduleTransferUseCase.execute(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(TransferResponse.from(result));
    }

    /**
     * Consulta o extrato paginado de agendamentos.
     *
     * @return HTTP 200 com o conteúdo da página e os metadados de paginação
     */
    @GetMapping
    public TransferPageResponse list(
            @RequestParam(defaultValue = "0") @Min(value = 0, message = "O parâmetro page não pode ser negativo.") int page,
            @RequestParam(defaultValue = "10") @Min(value = 1, message = "O parâmetro size deve ser no mínimo 1.")
                                                @Max(value = 100, message = "O parâmetro size deve ser no máximo 100.") int size) {
        return TransferPageResponse.from(
                listTransfersUseCase.execute(PageRequest.of(page, size)));
    }

    /**
     * Consulta um agendamento pelo identificador.
     *
     * @return HTTP 200 com o agendamento encontrado, ou HTTP 404 caso não exista
     */
    @GetMapping("/{id}")
    public TransferResponse get(@PathVariable UUID id) {
        return TransferResponse.from(getTransferUseCase.execute(id));
    }

    /**
     * Exclui um agendamento pelo identificador.
     *
     * @return HTTP 204 em caso de sucesso, ou HTTP 404 caso não exista
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        deleteTransferUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
