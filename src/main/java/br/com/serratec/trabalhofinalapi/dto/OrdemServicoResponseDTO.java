package br.com.serratec.trabalhofinalapi.dto;

import java.math.BigDecimal;
import java.util.List;

import br.com.serratec.trabalhofinalapi.enums.StatusOrdemServico;
import br.com.serratec.trabalhofinalapi.model.OrdemServico;

public record OrdemServicoResponseDTO(
        Long id,
        StatusOrdemServico status,
        BigDecimal valorTotal,
        ClienteResponseDto cliente,
        VeiculoResponseDTO veiculo,
        List<ItemOrdemServicoResponseDTO> itens,
        List<ItemPecaOrdemServicoResponseDTO> itensPeca,
        AvaliacaoResponseDTO avaliacao
) {

    public OrdemServicoResponseDTO(
            Long id,
            StatusOrdemServico status,
            BigDecimal valorTotal,
            ClienteResponseDto cliente,
            VeiculoResponseDTO veiculo,
            List<ItemOrdemServicoResponseDTO> itens,
            List<ItemPecaOrdemServicoResponseDTO> itensPeca
    ) {
        this(id, status, valorTotal, cliente, veiculo, itens, itensPeca, null);
    }

    public static OrdemServicoResponseDTO toDTO(OrdemServico ordemServico) {
        AvaliacaoResponseDTO avaliacaoDTO = null;

        if (ordemServico.getAvaliacao() != null) {
            avaliacaoDTO = new AvaliacaoResponseDTO(
                    ordemServico.getAvaliacao().getId(),
                    ordemServico.getAvaliacao().getNota(),
                    ordemServico.getAvaliacao().getComentario()
            );
        }

        List<ItemOrdemServicoResponseDTO> itensDTO = ordemServico.getItens() == null
                ? List.of()
                : ordemServico.getItens()
                        .stream()
                        .map(item -> new ItemOrdemServicoResponseDTO(
                                item.getId(),
                                item.getServico().getId(),
                                item.getQuantidade(),
                                item.getDesconto(),
                                item.getSubtotal()
                        ))
                        .toList();

        List<ItemPecaOrdemServicoResponseDTO> itensPecaDTO = ordemServico.getItensPeca() == null
                ? List.of()
                : ordemServico.getItensPeca()
                        .stream()
                        .map(item -> new ItemPecaOrdemServicoResponseDTO(
                                item.getId(),
                                item.getPeca().getId(),
                                item.getPeca().getNome(),
                                item.getQuantidade(),
                                item.getDesconto(),
                                item.getSubtotal()
                        ))
                        .toList();

        ClienteResponseDto clienteDTO = new ClienteResponseDto(ordemServico.getCliente());

        VeiculoResponseDTO veiculoDTO = new VeiculoResponseDTO(
                ordemServico.getVeiculo().getId(),
                ordemServico.getVeiculo().getPlaca(),
                ordemServico.getVeiculo().getMarca(),
                ordemServico.getVeiculo().getModelo(),
                ordemServico.getVeiculo().getAno(),
                ordemServico.getVeiculo().getCor(),
                ordemServico.getCliente().getId(),
                ordemServico.getCliente().getNome(),
                ordemServico.getCliente().getEmail(),
                ordemServico.getCliente().getTelefone()
        );

        return new OrdemServicoResponseDTO(
                ordemServico.getId(),
                ordemServico.getStatus(),
                ordemServico.getValorTotal(),
                clienteDTO,
                veiculoDTO,
                itensDTO,
                itensPecaDTO,
                avaliacaoDTO
        );
    }
}