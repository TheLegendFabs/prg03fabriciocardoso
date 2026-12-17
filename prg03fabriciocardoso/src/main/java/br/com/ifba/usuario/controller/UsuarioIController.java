package br.com.ifba.usuario.controller;

import br.com.ifba.usuario.entity.Usuario;
import java.util.List;

public interface UsuarioIController {
    void save(Usuario objeto);
    void update(Usuario objeto);
    void delete(Long id);
    Usuario findById(Long id);
    List<Usuario> findAll();
    List<Usuario> findByNome(String nome);
    List<br.com.ifba.setor.entity.Setor> listarSetores();
    List<br.com.ifba.usuario.entity.Perfil> listarPerfis();
    void atualizarAcesso(Long usuarioId, Long setorId, Long perfilId);
    Usuario autenticar(String login, String senha);
    boolean existeAdministrador();
    void criarPrimeiroAdministrador(Usuario usuario, String confirmacao);
    void save(Usuario objeto, String confirmacao);
    void update(Usuario objeto, String confirmacao);
}
