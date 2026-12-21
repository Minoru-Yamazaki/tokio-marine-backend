package br.com.tokiomarine.core.application.usecase;

import br.com.tokiomarine.core.application.dto.ScheduleTransferCommand;
import br.com.tokiomarine.core.application.dto.TransferResult;
import br.com.tokiomarine.core.application.port.outbound.TransferFeeRangeRepository;
import br.com.tokiomarine.core.application.port.outbound.TransferRepository;
import br.com.tokiomarine.core.domain.exception.DomainException;
import br.com.tokiomarine.core.domain.model.Transfer;
import br.com.tokiomarine.core.domain.model.TransferFeeRange;
import br.com.tokiomarine.core.domain.service.TransferFeeCalculator;
import br.com.tokiomarine.core.domain.valueobject.AccountNumber;
import br.com.tokiomarine.core.domain.valueobject.Money;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

/**
 * Caso de uso responsável por agendar uma nova transferência.
 */
@Service
@RequiredArgsConstructor
public class ScheduleTransferUseCase {

    private final TransferRepository transferRepository;
    private final TransferFeeRangeRepository feeRangeRepository;
    private final TransferFeeCalculator feeCalculator;
    private final Clock clock;

    /**
     * Agenda uma transferência a partir do comando informado.
     *
     * <p>A data de agendamento é preenchida pelo servidor por meio de {@link Clock}.
     * As faixas de taxa são consultadas no banco a cada agendamento e a taxa
     * calculada é persistida junto ao agendamento.
     *
     * @param command dados do agendamento
     * @return resultado do agendamento registrado
     * @throws DomainException caso alguma regra de negócio seja violada
     */
    @Transactional
    public TransferResult execute(ScheduleTransferCommand command) {
        LocalDateTime scheduledAt = LocalDateTime.now(clock);
        LocalDate transferDate = command.getTransferDate();

        if (transferDate == null) {
            throw DomainException.invalidTransfer("A data de transferência não pode ser nula.");
        }
        if (transferDate.isBefore(scheduledAt.toLocalDate())) {
            throw DomainException.invalidTransfer(
                    "A data de transferência não pode ser anterior à data atual.");
        }

        AccountNumber source = new AccountNumber(command.getSourceAccount());
        AccountNumber destination = new AccountNumber(command.getDestinationAccount());
        Money amount = Money.of(command.getAmount());

        long days = ChronoUnit.DAYS.between(scheduledAt.toLocalDate(), transferDate);
        List<TransferFeeRange> ranges = feeRangeRepository.findAll();
        Money fee = feeCalculator.calculate(amount, (int) days, ranges);

        Transfer transfer = new Transfer(
                UUID.randomUUID(), source, destination, amount, fee, transferDate, scheduledAt);

        Transfer saved = transferRepository.save(transfer);
        return TransferResult.from(saved);
    }
}
