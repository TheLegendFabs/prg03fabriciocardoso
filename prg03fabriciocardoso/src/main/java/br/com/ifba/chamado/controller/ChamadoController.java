package br.com.ifba.chamado.controller;

import br.com.ifba.chamado.entity.Chamado;
import br.com.ifba.chamado.entity.ObservacaoChamado;
import br.com.ifba.chamado.service.ChamadoService;
import br.com.ifba.setor.entity.Setor;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChamadoController {
    private final ChamadoService service;

    public List<Chamado> listar() { return service.listar(); }
    public List<Chamado> listarDoSolicitante(Long id) { return service.listarDoSolicitante(id); }
    public List<Setor> listarSetores() { return service.listarSetores(); }
    public List<ObservacaoChamado> listarObservacoes(Long id) { return service.listarObservacoes(id); }
    public String buscarDescricao(Long id) { return service.buscarDescricao(id); }
    public Chamado abrir(Long solicitante, String titulo, String descricao) {
        return service.abrir(solicitante, titulo, descricao);
    }
    public void atualizarStatus(Long chamado, Long usuario, String status) {
        service.atualizarStatus(chamado, usuario, status);
    }
    public void adicionarObservacao(Long chamado, Long usuario, String texto) {
        service.adicionarObservacao(chamado, usuario, texto);
    }
}
