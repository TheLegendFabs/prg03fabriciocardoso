package br.com.ifba.usuario.controller;

import lombok.RequiredArgsConstructor;
import lombok.NonNull;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.service.UsuarioIService;
import java.util.List;

@org.springframework.stereotype.Controller
@RequiredArgsConstructor
public class UsuarioController implements UsuarioIController {
    @NonNull
    private final UsuarioIService service;
    public void save(Usuario objeto) { service.save(objeto); }
    public void update(Usuario objeto) { service.update(objeto); }
    public void delete(Long id) { service.delete(id); }
    public Usuario findById(Long id) { return service.findById(id); }
    public List<Usuario> findAll() { return service.findAll(); }
    public List<Usuario> findByNome(String nome) { return service.findByNome(nome); }
    public List<br.com.ifba.setor.entity.Setor> listarSetores() { return service.listarSetores(); }
    public List<br.com.ifba.usuario.entity.Perfil> listarPerfis() { return service.listarPerfis(); }
    public void atualizarAcesso(Long usuarioId, Long setorId, Long perfilId) { service.atualizarAcesso(usuarioId, setorId, perfilId); }
    public Usuario autenticar(String login, String senha) { return service.autenticar(login, senha); }
    public boolean existeAdministrador() { return service.existeAdministrador(); }
    public void criarPrimeiroAdministrador(Usuario usuario, String confirmacao) { service.criarPrimeiroAdministrador(usuario, confirmacao); }
    public void save(Usuario objeto, String confirmacao) { service.save(objeto, confirmacao); }
    public void update(Usuario objeto, String confirmacao) { service.update(objeto, confirmacao); }
}
