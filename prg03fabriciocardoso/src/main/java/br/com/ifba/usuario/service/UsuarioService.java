package br.com.ifba.usuario.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lombok.NonNull;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.entity.Status;
import br.com.ifba.usuario.seguranca.Senhas;
import br.com.ifba.usuario.repository.UsuarioRepository;
import br.com.ifba.usuario.repository.PerfilRepository;
import br.com.ifba.setor.repository.SetorRepository;
import br.com.ifba.usuario.entity.Perfil;
import br.com.ifba.setor.entity.Setor;
import org.springframework.transaction.annotation.Transactional;
import br.com.ifba.usuario.exception.PersistenciaUsuarioException;
import br.com.ifba.usuario.exception.UsuarioNaoEncontradoException;
import java.util.List;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class UsuarioService implements UsuarioIService {
    @NonNull
    private final UsuarioRepository repository;
    private final PerfilRepository perfilRepository;
    private final SetorRepository setorRepository;


    public Usuario autenticar(String login, String senha) {
        if (login == null || senha == null) {
            throw new IllegalArgumentException("Informe login e senha.");
        }
        Usuario usuario = repository.findByLogin(login.trim())
                .orElseThrow(() -> new IllegalArgumentException("Login ou senha incorretos."));
        if (usuario.getStatus() != Status.ATIVO || !Senhas.confere(senha, usuario.getSenha())) {
            throw new IllegalArgumentException("Login ou senha incorretos, ou usuário inativo.");
        }
        if (usuario.getPerfilAtivo() == null) {
            throw new IllegalArgumentException("Peça ao administrador para atribuir um perfil.");
        }
        return usuario;
    }

    public boolean existeAdministrador() {
        return repository.existsByPerfilAtivoNomeIgnoreCase("ADMINISTRADOR");
    }

    @Transactional
    public void criarPrimeiroAdministrador(Usuario usuario, String confirmacao) {
        if (existeAdministrador()) {
            throw new IllegalArgumentException("O administrador inicial já foi cadastrado.");
        }
        RegrasUsuario.validar(usuario, confirmacao);
        if (repository.existsByLogin(usuario.getLogin())) {
            throw new IllegalArgumentException("Já existe um usuário com esse login.");
        }
        Perfil perfil = perfilRepository.findByNomeContainingIgnoreCaseOrderByNomeAscIdAsc("ADMINISTRADOR")
                .stream().findFirst().orElseThrow(() -> new IllegalStateException("Perfil administrador não cadastrado."));
        usuario.setStatus(Status.ATIVO);
        usuario.setPerfilAtivo(perfil);
        usuario.adicionarPerfil(perfil);
        usuario.protegerSenha();
        repository.saveAndFlush(usuario);
    }
    public List<Setor> listarSetores() {
        return setorRepository.findByAtivoTrueOrderByNome();
    }

    public List<Perfil> listarPerfis() {
        return perfilRepository.findAll();
    }

    @Transactional
    public void atualizarAcesso(Long usuarioId, Long setorId, Long perfilId) {
        Usuario usuario = findById(usuarioId);
        Setor setor = setorRepository.findById(setorId)
                .orElseThrow(() -> new IllegalArgumentException("Selecione um setor."));
        Perfil perfil = perfilRepository.findById(perfilId)
                .orElseThrow(() -> new IllegalArgumentException("Selecione um perfil."));
        usuario.setSetor(setor);
        usuario.setPerfilAtivo(perfil);
        usuario.adicionarPerfil(perfil);
        repository.saveAndFlush(usuario);
    }
    public void delete(Long id) {
        Usuario usuario = findById(id);
        try {
            repository.delete(usuario);
            log.info("Usuário excluído: ID {}.", id);
        } catch (DataAccessException erro) {
            log.error("Falha ao excluir usuário ({}).", erro.getClass().getSimpleName());
            throw new PersistenciaUsuarioException("Não foi possível excluir o usuário.", erro);
        }
    }

    public Usuario findById(Long id) {
        if (id == null) { throw new UsuarioNaoEncontradoException("null"); }
        try {
            return repository.findById(id)
                    .orElseThrow(() -> usuarioNaoEncontrado(id));
        } catch (DataAccessException erro) {
            log.error("Falha ao consultar usuário ({}).", erro.getClass().getSimpleName());
            throw new PersistenciaUsuarioException("Não foi possível consultar o usuário.", erro);
        }
    }

    private UsuarioNaoEncontradoException usuarioNaoEncontrado(Long id) {
        log.warn("Usuário não encontrado: ID {}.", id);
        return new UsuarioNaoEncontradoException(String.valueOf(id));
    }

    public List<Usuario> findAll() {
        try {
            return repository.findAll();
        } catch (DataAccessException erro) {
            log.error("Falha ao listar usuário ({}).", erro.getClass().getSimpleName());
            throw new PersistenciaUsuarioException("Não foi possível listar os usuários.", erro);
        }
    }

    public List<Usuario> findByNome(String nome) {
        try {
            return repository.findByNomeContainingIgnoreCaseOrderByNomeAscIdAsc(nome == null ? "" : nome.trim());
        } catch (DataAccessException erro) {
            log.error("Falha ao buscar usuário ({}).", erro.getClass().getSimpleName());
            throw new PersistenciaUsuarioException("Não foi possível buscar os usuários.", erro);
        }
    }

    public void save(Usuario usuario) { save(usuario, usuario == null ? null : usuario.getSenha()); }
    public void update(Usuario usuario) { update(usuario, usuario == null ? null : usuario.getSenha()); }

    public void save(Usuario usuario, String confirmacao) {
        RegrasUsuario.validar(usuario, confirmacao);
        try {
            if (repository.existsByLogin(usuario.getLogin())) {
                log.warn("Cadastro recusado: login já utilizado.");
                throw new IllegalArgumentException("Já existe um usuário com esse login.");
            }
            usuario.protegerSenha();
            repository.saveAndFlush(usuario);
            log.info("Usuário salvo: ID {}.", usuario.getId());
        } catch (DataAccessException erro) {
            log.error("Falha ao salvar usuário ({}).", erro.getClass().getSimpleName());
            throw new PersistenciaUsuarioException("Não foi possível salvar o usuário.", erro);
        }
    }

    public void update(Usuario usuario, String confirmacao) {
        if (usuario == null || usuario.getId() == null) {
            throw new IllegalArgumentException("Selecione um usuário para editar.");
        }
        Usuario anterior = findById(usuario.getId());
        if ((usuario.getSenha() == null || usuario.getSenha().isEmpty()) && (confirmacao == null || confirmacao.isEmpty())) {
            usuario.setSenha(anterior.getSenha());
            confirmacao = usuario.getSenha();
        }
        RegrasUsuario.validar(usuario, confirmacao);
        try {
            if (repository.existsByLoginAndIdNot(usuario.getLogin(), usuario.getId())) {
                log.warn("Alteração recusada: login já utilizado.");
                throw new IllegalArgumentException("Já existe um usuário com esse login.");
            }
            usuario.protegerSenha();
            repository.saveAndFlush(usuario);
            log.info("Usuário salvo: ID {}.", usuario.getId());
        } catch (DataAccessException erro) {
            log.error("Falha ao alterar usuário ({}).", erro.getClass().getSimpleName());
            throw new PersistenciaUsuarioException("Não foi possível alterar o usuário.", erro);
        }
    }
}
