package br.com.manutencao.dto;

import br.com.manutencao.model.Chamado;
import br.com.manutencao.model.Prioridade;
import br.com.manutencao.model.Status;

import java.time.LocalDateTime;

public record ChamadoResponse(
        Long id,
        String titulo,
        String descricao,
        String local,
        Prioridade prioridade,
        Status status,
        LocalDateTime dataAbertura,
        CategoriaResumo categoria
) {

    public static ChamadoResponse de(Chamado chamado) {
        return new ChamadoResponse(
                chamado.getId(),
                chamado.getTitulo(),
                chamado.getDescricao(),
                chamado.getLocal(),
                chamado.getPrioridade(),
                chamado.getStatus(),
                chamado.getDataAbertura(),
                CategoriaResumo.de(chamado.getCategoria())
        );
    }
}
