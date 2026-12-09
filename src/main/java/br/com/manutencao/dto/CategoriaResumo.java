package br.com.manutencao.dto;

import br.com.manutencao.model.Categoria;

public record CategoriaResumo(Long id, String nome) {

    public static CategoriaResumo de(Categoria categoria) {
        return new CategoriaResumo(categoria.getId(), categoria.getNome());
    }
}
