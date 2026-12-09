package br.com.manutencao.repository;

import br.com.manutencao.model.Chamado;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {

    @EntityGraph(attributePaths = "categoria")
    List<Chamado> findAllByOrderByIdAsc();
}
