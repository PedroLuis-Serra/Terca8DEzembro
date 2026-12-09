package br.com.manutencao.service;

import br.com.manutencao.dto.ChamadoRequest;
import br.com.manutencao.dto.ChamadoResponse;
import br.com.manutencao.exception.RecursoNaoEncontradoException;
import br.com.manutencao.model.Categoria;
import br.com.manutencao.model.Chamado;
import br.com.manutencao.model.Status;
import br.com.manutencao.repository.ChamadoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChamadoService {

    private final ChamadoRepository repository;
    private final CategoriaService categoriaService;

    public ChamadoService(ChamadoRepository repository, CategoriaService categoriaService) {
        this.repository = repository;
        this.categoriaService = categoriaService;
    }

    @Transactional
    public ChamadoResponse cadastrar(ChamadoRequest dados) {
        Categoria categoria = categoriaService.buscarEntidade(dados.categoriaId());

        Chamado chamado = new Chamado();
        preencher(chamado, dados, categoria);
        chamado.setStatus(Status.ABERTO);
        chamado.setDataAbertura(LocalDateTime.now());

        return ChamadoResponse.de(repository.save(chamado));
    }

    @Transactional(readOnly = true)
    public List<ChamadoResponse> listar() {
        return repository.findAllByOrderByIdAsc().stream()
                .map(ChamadoResponse::de)
                .toList();
    }

    @Transactional(readOnly = true)
    public ChamadoResponse buscarPorId(Long id) {
        return ChamadoResponse.de(buscarEntidade(id));
    }

    @Transactional
    public ChamadoResponse atualizar(Long id, ChamadoRequest dados) {
        Chamado chamado = buscarEntidade(id);
        Categoria categoria = categoriaService.buscarEntidade(dados.categoriaId());

        preencher(chamado, dados, categoria);
        chamado.setStatus(dados.status());

        return ChamadoResponse.de(repository.saveAndFlush(chamado));
    }

    @Transactional
    public void excluir(Long id) {
        Chamado chamado = buscarEntidade(id);
        repository.delete(chamado);
    }

    private Chamado buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Chamado não encontrado: " + id));
    }

    private void preencher(Chamado chamado, ChamadoRequest dados, Categoria categoria) {
        chamado.setTitulo(dados.titulo());
        chamado.setDescricao(dados.descricao());
        chamado.setLocal(dados.local());
        chamado.setPrioridade(dados.prioridade());
        chamado.setCategoria(categoria);
    }
}
