package br.com.manutencao.service;

import br.com.manutencao.dto.CategoriaRequest;
import br.com.manutencao.dto.CategoriaResponse;
import br.com.manutencao.exception.RecursoNaoEncontradoException;
import br.com.manutencao.model.Categoria;
import br.com.manutencao.repository.CategoriaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public CategoriaResponse cadastrar(CategoriaRequest dados) {
        Categoria categoria = new Categoria(dados.nome(), dados.descricao());
        return CategoriaResponse.de(repository.save(categoria));
    }

    @Transactional(readOnly = true)
    public List<CategoriaResponse> listar() {
        return repository.findAll().stream()
                .map(CategoriaResponse::de)
                .toList();
    }

    public Categoria buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada: " + id));
    }
}
