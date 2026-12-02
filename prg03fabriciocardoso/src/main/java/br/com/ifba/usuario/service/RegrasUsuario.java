package br.com.ifba.usuario.service;

import br.com.ifba.usuario.entity.Usuario;
import lombok.extern.slf4j.Slf4j;
import br.com.ifba.usuario.validar.ValidarUsuario;

@Slf4j
final class RegrasUsuario {
    private RegrasUsuario() { }
    static void validar(Usuario usuario, String confirmacao) {
        if (usuario == null || vazio(usuario.getNome()) || vazio(usuario.getCpf()) || vazio(usuario.getLogin()) || vazio(usuario.getSenha())) {
            log.warn("Validação do cadastro recusada.");
            throw new IllegalArgumentException("Preencha nome, CPF, login e senha.");
        }
        if (!usuario.getSenha().equals(confirmacao)) {
            log.warn("Validação do cadastro recusada.");
            throw new IllegalArgumentException("As senhas não coincidem.");
        }
        if (usuario.getSenha().length() < 6) {
            log.warn("Validação do cadastro recusada.");
            throw new IllegalArgumentException("A senha deve ter pelo menos 6 caracteres.");
        }
        if (ValidarUsuario.contemPalavraProibida(usuario.getLogin())) {
            log.warn("Validação do cadastro recusada.");
            throw new IllegalArgumentException("O login contém uma palavra não permitida.");
        }
        log.debug("Campos e confirmação de senha validados, sem registrar credenciais.");
    }
    private static boolean vazio(String valor) { return valor == null || valor.isBlank(); }
}
