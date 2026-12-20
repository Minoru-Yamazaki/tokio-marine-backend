package br.com.tokiomarine.inbound.rest.response;

import br.com.tokiomarine.core.domain.model.Transfer;
import lombok.Builder;
import lombok.Getter;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Resposta REST que representa o extrato paginado de agendamentos.
 */
@Getter
@Builder
public class TransferPageResponse {

    private final List<TransferResponse> content;
    private final int page;
    private final int size;
    private final long totalElements;
    private final int totalPages;
    private final boolean first;
    private final boolean last;

    /**
     * Converte a página de domínio recebida do caso de uso para o contrato REST.
     */
    public static TransferPageResponse from(Page<Transfer> page) {
        return TransferPageResponse.builder()
                .content(page.getContent().stream()
                        .map(TransferResponse::from)
                        .collect(Collectors.toList()))
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .first(page.isFirst())
                .last(page.isLast())
                .build();
    }
}
