package br.com.ifba.chamado.repository;

import br.com.ifba.chamado.entity.ObservacaoChamado;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ObservacaoChamadoRepository extends JpaRepository<ObservacaoChamado, Long> {
    @EntityGraph(attributePaths = "usuario")
    List<ObservacaoChamado> findByChamadoIdOrderByDataRegistroAsc(Long chamadoId);
}
