package br.com.ifba.usuario.service;

import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.seguranca.Senhas;
import br.com.ifba.usuario.repository.PerfilRepository;
import br.com.ifba.setor.repository.SetorRepository;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;
import static org.junit.jupiter.api.Assertions.*;

class SenhaProtegidaTest {
    private Usuario usuario(String login) {
        Usuario usuario = new Usuario("Maria", login, "segura123");
        usuario.setCpf("12345678901");
        return usuario;
    }

    @Test
    void cadastroGravaHashComSaltDiferenteParaCadaUsuario() {
        FakeDao dao = new FakeDao();
        UsuarioService service = new UsuarioService(dao.repository, mock(PerfilRepository.class), mock(SetorRepository.class));
        Usuario primeiro = usuario("maria"), segundo = usuario("outra.maria");
        service.save(primeiro, "segura123");
        service.save(segundo, "segura123");
        assertTrue(Senhas.protegida(primeiro.getSenha()));
        assertNotEquals("segura123", primeiro.getSenha());
        assertNotEquals(primeiro.getSenha(), segundo.getSenha());
        assertTrue(primeiro.autenticar("maria", "segura123"));
        assertFalse(primeiro.autenticar("maria", primeiro.getSenha()));
    }

    @Test
    void novaSenhaSubstituiAAnteriorSemGravarTextoPuro() {
        FakeDao dao = new FakeDao();
        UsuarioService service = new UsuarioService(dao.repository, mock(PerfilRepository.class), mock(SetorRepository.class));
        Usuario original = usuario("maria");
        service.save(original, "segura123");
        String hashAnterior = original.getSenha();
        Usuario editado = usuario("maria");
        editado.setId(original.getId());
        editado.setSenha("nova456");
        service.update(editado, "nova456");
        assertNotEquals(hashAnterior, editado.getSenha());
        assertNotEquals("nova456", editado.getSenha());
        assertTrue(editado.autenticar("maria", "nova456"));
        assertFalse(editado.autenticar("maria", "segura123"));
    }

    @Test
    void hashNaoEhRefeitoENaoAceitaValoresAusentesOuInvalidos() {
        String hash = Senhas.proteger("ação segura 🔑");
        assertEquals(hash, Senhas.proteger(hash));
        assertTrue(Senhas.confere("ação segura 🔑", hash));
        assertFalse(Senhas.confere(null, hash));
        assertFalse(Senhas.confere("senha", null));
        assertFalse(Senhas.confere("senha", "{pbkdf2-sha256-600000}invalido"));
    }
}
