package br.com.ifba.usuario.controller;

import lombok.RequiredArgsConstructor;
import lombok.NonNull;
import br.com.ifba.usuario.entity.Perfil;
import br.com.ifba.usuario.service.PerfilIService;
import java.util.List;

@RequiredArgsConstructor
public class PerfilController implements PerfilIController {
    @NonNull
    private final PerfilIService service;
    public void save(Perfil objeto) { service.save(objeto); }
    public void update(Perfil objeto) { service.update(objeto); }
    public void delete(Long id) { service.delete(id); }
    public Perfil findById(Long id) { return service.findById(id); }
    public List<Perfil> findAll() { return service.findAll(); }
    public List<Perfil> findByNome(String nome) { return service.findByNome(nome); }
}
