package br.com.ifba.usuario.controller;

import lombok.RequiredArgsConstructor;
import lombok.NonNull;
import br.com.ifba.usuario.entity.Solicitante;
import br.com.ifba.usuario.service.SolicitanteIService;
import java.util.List;

@RequiredArgsConstructor
public class SolicitanteController implements SolicitanteIController {
    @NonNull
    private final SolicitanteIService service;
    public void save(Solicitante objeto) { service.save(objeto); }
    public void update(Solicitante objeto) { service.update(objeto); }
    public void delete(Long id) { service.delete(id); }
    public Solicitante findById(Long id) { return service.findById(id); }
    public List<Solicitante> findAll() { return service.findAll(); }
    public List<Solicitante> findByNome(String nome) { return service.findByNome(nome); }
    public void save(Solicitante objeto, String confirmacao) { service.save(objeto, confirmacao); }
    public void update(Solicitante objeto, String confirmacao) { service.update(objeto, confirmacao); }
}
