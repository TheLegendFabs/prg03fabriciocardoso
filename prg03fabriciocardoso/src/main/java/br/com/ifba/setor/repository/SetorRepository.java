package br.com.ifba.setor.repository;

import br.com.ifba.setor.entity.Setor;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SetorRepository extends JpaRepository<Setor, Long> {
    List<Setor> findByAtivoTrueOrderByNome();
}
