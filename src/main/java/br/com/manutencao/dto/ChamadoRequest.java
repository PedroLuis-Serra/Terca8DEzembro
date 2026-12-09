package br.com.manutencao.dto;

import br.com.manutencao.model.Prioridade;
import br.com.manutencao.model.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ChamadoRequest(
        @NotBlank String titulo,
        String descricao,
        @NotBlank String local,
        @NotNull Prioridade prioridade,
        Status status,
        @NotNull Long categoriaId
) {
}
