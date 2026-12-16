package br.com.ifba.chamado.controller;

import br.com.ifba.chamado.entity.*;
import br.com.ifba.chamado.service.ChamadoService;
import br.com.ifba.setor.entity.Setor;
import br.com.ifba.usuario.entity.Usuario;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChamadoController {
    private final ChamadoService service;

    public List<Chamado> listar() { return service.listar(); }
    public List<Chamado> listarDoSolicitante(Long id) { return service.listarDoSolicitante(id); }
    public List<Usuario> listarUsuariosAtivos() { return service.listarUsuariosAtivos(); }
    public List<Setor> listarSetores() { return service.listarSetores(); }
    public List<CategoriaChamado> listarCategorias() { return service.listarCategorias(); }
    public List<PrioridadeChamado> listarPrioridades() { return service.listarPrioridades(); }
    public List<ObservacaoChamado> listarObservacoes(Long id) { return service.listarObservacoes(id); }
    public Chamado abrir(Long usuario, Long categoria, Long prioridade, String titulo, String descricao) {
        return service.abrir(usuario, categoria, prioridade, titulo, descricao);
    }
    public void atualizarStatus(Long chamado, Long usuario, String status, String parecer) {
        service.atualizarStatus(chamado, usuario, status, parecer);
    }
    public void adicionarObservacao(Long chamado, Long usuario, String texto) {
        service.adicionarObservacao(chamado, usuario, texto);
    }
}
