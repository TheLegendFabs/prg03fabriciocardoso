package br.com.ifba.chamado.repository;

import br.com.ifba.chamado.entity.StatusChamado;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StatusChamadoRepository extends JpaRepository<StatusChamado, Long> {
    Optional<StatusChamado> findByNome(String nome);
}
