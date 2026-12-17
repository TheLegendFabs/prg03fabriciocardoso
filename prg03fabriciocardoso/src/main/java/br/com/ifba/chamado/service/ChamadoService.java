package br.com.ifba.chamado.service;

import br.com.ifba.chamado.entity.Chamado;
import br.com.ifba.chamado.entity.ObservacaoChamado;
import br.com.ifba.chamado.entity.StatusChamado;
import br.com.ifba.chamado.repository.ChamadoRepository;
import br.com.ifba.chamado.repository.ObservacaoChamadoRepository;
import br.com.ifba.chamado.repository.StatusChamadoRepository;
import br.com.ifba.setor.entity.Setor;
import br.com.ifba.setor.repository.SetorRepository;
import br.com.ifba.usuario.entity.Status;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.repository.UsuarioRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ChamadoService {
    private final ChamadoRepository chamados;
    private final ObservacaoChamadoRepository observacoes;
    private final UsuarioRepository usuarios;
    private final SetorRepository setores;
    private final StatusChamadoRepository statusChamado;

    @Transactional(readOnly = true)
    public List<Chamado> listar() {
        return chamados.findAllByOrderByDataAberturaDesc();
    }

    @Transactional(readOnly = true)
    public List<Chamado> listarDoSolicitante(Long id) {
        return chamados.findBySolicitanteIdOrderByDataAberturaDesc(id);
    }

    @Transactional(readOnly = true)
    public List<Setor> listarSetores() {
        return setores.findByAtivoTrueOrderByNome();
    }

    @Transactional
    public Chamado abrir(Long solicitanteId, String titulo, String descricao) {
        if (titulo == null || titulo.isBlank() || titulo.length() > 120) {
            throw new IllegalArgumentException("Informe um título com até 120 caracteres.");
        }
        if (descricao == null || descricao.isBlank() || descricao.length() > 2000) {
            throw new IllegalArgumentException("Informe a descrição do problema.");
        }

        Usuario solicitante = usuarioAtivo(solicitanteId);
        exigirPerfil(solicitante, "SOLICITANTE");
        if (solicitante.getSetor() == null) {
            throw new IllegalArgumentException("Peça ao administrador para vincular um setor ao seu usuário.");
        }

        Chamado chamado = new Chamado();
        chamado.setSolicitante(solicitante);
        chamado.setSetor(solicitante.getSetor());
        chamado.setStatus(buscarStatus("ABERTO"));
        chamado.setTitulo(titulo.trim());
        chamado.setDescricao(descricao.trim());
        return chamados.save(chamado);
    }

    @Transactional
    public void atualizarStatus(Long chamadoId, Long usuarioId, String novoStatus) {
        Chamado chamado = chamados.findById(chamadoId)
                .orElseThrow(() -> new IllegalArgumentException("Chamado não encontrado."));
        Usuario tecnico = usuarioAtivo(usuarioId);
        exigirPerfil(tecnico, "TECNICO", "ADMINISTRADOR");

        String atual = chamado.getStatus().getNome();
        boolean transicaoValida = atual.equals("ABERTO") && novoStatus.equals("EM_ANDAMENTO")
                || atual.equals("EM_ANDAMENTO") && novoStatus.equals("RESOLVIDO");
        if (!transicaoValida) {
            throw new IllegalArgumentException("Essa mudança de status não é permitida.");
        }
        chamado.setStatus(buscarStatus(novoStatus));
        chamados.save(chamado);
    }

    @Transactional
    public void adicionarObservacao(Long chamadoId, Long usuarioId, String texto) {
        if (texto == null || texto.isBlank() || texto.trim().length() > 1000) {
            throw new IllegalArgumentException("Digite uma observação com até 1000 caracteres.");
        }
        ObservacaoChamado observacao = new ObservacaoChamado();
        observacao.setChamado(chamados.findById(chamadoId)
                .orElseThrow(() -> new IllegalArgumentException("Chamado não encontrado.")));
        observacao.setUsuario(usuarioAtivo(usuarioId));
        observacao.setTexto(texto.trim());
        observacoes.save(observacao);
    }

    @Transactional(readOnly = true)
    public List<ObservacaoChamado> listarObservacoes(Long chamadoId) {
        return observacoes.findByChamadoIdOrderByDataRegistroAsc(chamadoId);
    }

    @Transactional(readOnly = true)
    public String buscarDescricao(Long chamadoId) {
        return chamados.findById(chamadoId)
                .orElseThrow(() -> new IllegalArgumentException("Chamado não encontrado."))
                .getDescricao();
    }

    private StatusChamado buscarStatus(String nome) {
        return statusChamado.findByNome(nome)
                .orElseThrow(() -> new IllegalStateException("Status não cadastrado."));
    }

    private void exigirPerfil(Usuario usuario, String... permitidos) {
        String perfil = usuario.getPerfilAtivo() == null ? "" : usuario.getPerfilAtivo().getNome();
        for (String permitido : permitidos) {
            if (permitido.equalsIgnoreCase(perfil)) return;
        }
        throw new IllegalArgumentException("Seu perfil não permite essa ação.");
    }

    private Usuario usuarioAtivo(Long id) {
        Usuario usuario = usuarios.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Selecione um usuário."));
        if (usuario.getStatus() != Status.ATIVO) {
            throw new IllegalArgumentException("O usuário precisa estar ativo.");
        }
        return usuario;
    }
}
