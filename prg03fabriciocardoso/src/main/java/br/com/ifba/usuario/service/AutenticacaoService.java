package br.com.ifba.usuario.service;

import lombok.RequiredArgsConstructor;
import lombok.NonNull;
import br.com.ifba.usuario.inteface.Autenticavel;

@RequiredArgsConstructor
public class AutenticacaoService {
    public boolean autenticar(Autenticavel pessoa, String login, String senha) {
        return pessoa.autenticar(login, senha);
    }
}
