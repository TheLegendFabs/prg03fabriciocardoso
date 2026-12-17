package br.com.ifba.usuario.repository;

import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.entity.Status;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    boolean existsByLogin(String login);
    boolean existsByLoginAndIdNot(String login, Long id);
    boolean existsByPerfilAtivoNomeIgnoreCase(String nome);
    @EntityGraph(attributePaths = {"perfis", "perfilAtivo", "setor"})
    java.util.Optional<Usuario> findByLogin(String login);

    @Override
    @EntityGraph(attributePaths = {"perfis", "perfilAtivo", "setor"})
    Optional<Usuario> findById(Long id);

    @EntityGraph(attributePaths = {"perfis", "perfilAtivo", "setor"})
    List<Usuario> findByNomeContainingIgnoreCaseOrderByNomeAscIdAsc(String nome);

    @EntityGraph(attributePaths = {"perfis", "perfilAtivo", "setor"})
    @Query("select u from Usuario u where u.status = :status and lower(u.nome) like lower(concat('%', :nome, '%')) order by u.nome, u.id")
    List<Usuario> buscarPorStatusENome(@Param("status") Status status, @Param("nome") String nome);
}
