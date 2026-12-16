package br.com.ifba.chamado.repository;

import br.com.ifba.chamado.entity.PrioridadeChamado;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrioridadeChamadoRepository extends JpaRepository<PrioridadeChamado, Long> {
    List<PrioridadeChamado> findByAtivoTrueOrderById();
}
