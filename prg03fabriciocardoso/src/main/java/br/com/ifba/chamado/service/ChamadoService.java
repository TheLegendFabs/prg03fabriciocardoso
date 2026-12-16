package br.com.ifba.chamado.service;

import br.com.ifba.chamado.entity.*;
import br.com.ifba.chamado.repository.*;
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
    private final CategoriaChamadoRepository categorias;
    private final PrioridadeChamadoRepository prioridades;
    private final StatusChamadoRepository statusChamado;

    @Transactional(readOnly = true)
    public List<Chamado> listar() {
        return chamados.findAllByOrderByDataAberturaDesc();
    }

    @Transactional(readOnly = true)
    public List<Usuario> listarUsuariosAtivos() {
        return usuarios.buscarPorStatusENome(Status.ATIVO, "");
    }

    @Transactional(readOnly = true)
    public List<Setor> listarSetores() { return setores.findByAtivoTrueOrderByNome(); }

    @Transactional(readOnly = true)
    public List<CategoriaChamado> listarCategorias() { return categorias.findByAtivoTrueOrderByNome(); }

    @Transactional(readOnly = true)
    public List<PrioridadeChamado> listarPrioridades() { return prioridades.findByAtivoTrueOrderById(); }

    @Transactional
    public Chamado abrir(Long solicitanteId, Long setorId, Long categoriaId, Long prioridadeId,
                         String titulo, String descricao) {
        if (titulo == null || titulo.isBlank() || titulo.length() > 120) {
            throw new IllegalArgumentException("Informe um título com até 120 caracteres.");
        }
        if (descricao == null || descricao.isBlank() || descricao.length() > 2000) {
            throw new IllegalArgumentException("Informe a descrição do problema.");
        }

        Chamado chamado = new Chamado();
        Usuario solicitante = usuarioAtivo(solicitanteId);
        exigirPerfil(solicitante, "SOLICITANTE");
        chamado.setSolicitante(solicitante);
        Setor setorSelecionado = setores.findById(setorId).orElseThrow(() -> new IllegalArgumentException("Selecione um setor."));
        if (solicitante.getSetor() == null || !solicitante.getSetor().getId().equals(setorSelecionado.getId())) {
            throw new IllegalArgumentException("O setor selecionado precisa ser o setor do solicitante.");
        }
        chamado.setSetor(setorSelecionado);
        chamado.setCategoria(categorias.findById(categoriaId).orElseThrow(() -> new IllegalArgumentException("Selecione uma categoria.")));
        chamado.setPrioridade(prioridades.findById(prioridadeId).orElseThrow(() -> new IllegalArgumentException("Selecione a prioridade.")));
        chamado.setStatus(statusChamado.findByNome("ABERTO").orElseThrow(() -> new IllegalStateException("Status inicial não cadastrado.")));
        chamado.setTitulo(titulo.trim());
        chamado.setDescricao(descricao.trim());
        return chamados.save(chamado);
    }

    @Transactional
    public void atualizarStatus(Long chamadoId, Long usuarioId, String novoStatus, String parecer) {
        Chamado chamado = chamados.findById(chamadoId).orElseThrow(() -> new IllegalArgumentException("Chamado não encontrado."));
        Usuario tecnico = usuarioAtivo(usuarioId);
        exigirPerfil(tecnico, "TECNICO", "ADMINISTRADOR");
        String atual = chamado.getStatus().getNome();

        boolean transicaoValida =
                atual.equals("ABERTO") && novoStatus.equals("EM_ANDAMENTO")
                || atual.equals("EM_ANDAMENTO") && novoStatus.equals("RESOLVIDO")
                || atual.equals("RESOLVIDO") && novoStatus.equals("FECHADO");
        if (!transicaoValida) {
            throw new IllegalArgumentException("Essa mudança de status não é permitida.");
        }
        if (novoStatus.equals("RESOLVIDO") && (parecer == null || parecer.trim().length() < 10)) {
            throw new IllegalArgumentException("O parecer da solução deve ter pelo menos 10 caracteres.");
        }

        chamado.setTecnico(tecnico);
        if (novoStatus.equals("RESOLVIDO")) chamado.setParecerTecnico(parecer.trim());
        chamado.setStatus(statusChamado.findByNome(novoStatus)
                .orElseThrow(() -> new IllegalStateException("Status não cadastrado.")));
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

