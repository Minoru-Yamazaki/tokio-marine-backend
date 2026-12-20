package br.com.tokiomarine.core.domain.service;

import br.com.tokiomarine.core.domain.exception.DomainException;
import br.com.tokiomarine.core.domain.model.TransferFeeRange;
import br.com.tokiomarine.core.domain.valueobject.Money;

import java.math.BigDecimal;
import java.util.List;

/**
 * Serviço de domínio responsável pelo cálculo da taxa de agendamento.
 *
 * <p>Não possui dependência com banco de dados ou com o Spring Framework.
 *
 * <p>Fórmula aplicada: {@code taxa = taxaFixa + (valorOriginal × percentual)}
 */
public class TransferFeeCalculator {

    /**
     * Calcula a taxa de agendamento para o valor e a quantidade de dias informados.
     *
     * @param amount valor original da transferência
     * @param days   quantidade de dias entre o agendamento e a data de transferência
     * @param ranges lista de faixas de taxa consultadas do banco de dados
     * @return {@link Money} com o valor da taxa calculada e arredondada para duas casas decimais
     * @throws DomainException caso não exista faixa aplicável para a quantidade de dias informada
     */
    public Money calculate(Money amount, int days, List<TransferFeeRange> ranges) {
        if (amount == null) {
            throw DomainException.invalidMoney("O valor da transferência não pode ser nulo.");
        }
        if (ranges == null || ranges.isEmpty()) {
            throw DomainException.feeNotApplicable(days);
        }

        TransferFeeRange faixa = ranges.stream()
                .filter(r -> r.contains(days))
                .findFirst()
                .orElseThrow(() -> DomainException.feeNotApplicable(days));

        /* taxa = taxaFixa + (valorOriginal × percentual) */
        Money taxaPercentual = amount.multiplyByPercentage(faixa.getPercentage());
        Money taxaFixa       = Money.of(faixa.getFixedFee());

        return taxaFixa.add(taxaPercentual);
    }
}
