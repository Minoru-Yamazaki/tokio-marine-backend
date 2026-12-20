package br.com.tokiomarine.core.application.port.outbound;

import br.com.tokiomarine.core.domain.model.TransferFeeRange;

import java.util.List;

/**
 * Porta de saída para consulta das faixas de taxa cadastradas.
 *
 * <p>Declarada no core; a implementação fica no adaptador outbound.
 */
public interface TransferFeeRangeRepository {

    /**
     * Retorna todas as faixas de taxa cadastradas.
     *
     * @return lista de faixas
     */
    List<TransferFeeRange> findAll();
}
