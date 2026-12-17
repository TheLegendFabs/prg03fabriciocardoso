package br.com.ifba.chamado.repository;

import br.com.ifba.chamado.entity.CategoriaChamado;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaChamadoRepository extends JpaRepository<CategoriaChamado, Long> {
    List<CategoriaChamado> findByAtivoTrueOrderByNome();
}
