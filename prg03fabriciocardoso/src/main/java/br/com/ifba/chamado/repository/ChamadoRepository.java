package br.com.ifba.chamado.repository;

import br.com.ifba.chamado.entity.Chamado;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {
    @EntityGraph(attributePaths = {"solicitante", "setor", "status"})
    List<Chamado> findAllByOrderByDataAberturaDesc();

    @EntityGraph(attributePaths = {"solicitante", "setor", "status"})
    List<Chamado> findBySolicitanteIdOrderByDataAberturaDesc(Long solicitanteId);
}