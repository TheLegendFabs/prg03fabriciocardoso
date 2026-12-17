package br.com.ifba.chamado.view;

import br.com.ifba.chamado.controller.ChamadoController;
import br.com.ifba.chamado.entity.Chamado;
import br.com.ifba.chamado.entity.CategoriaChamado;
import br.com.ifba.chamado.entity.ObservacaoChamado;
import br.com.ifba.chamado.entity.PrioridadeChamado;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.view.TelaListagemUsuario;
import br.com.ifba.login.view.LoginView;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
@Slf4j
public class TelaGestaoChamados extends JFrame {
    private final ChamadoController controller;
    private final ApplicationContext context;
    private Usuario usuarioLogado;

    private final JComboBox<CategoriaChamado> categorias = new JComboBox<>();
    private final JComboBox<PrioridadeChamado> prioridades = new JComboBox<>();
    private final JTextField titulo = new JTextField();
    private final JTextArea descricao = new JTextArea(4, 30);
    private final JComboBox<String> status = new JComboBox<>();
    private final JTextArea parecer = new JTextArea(3, 30);
    private final JTextArea observacao = new JTextArea(2, 30);
    private final JTable tabela = new JTable();
    private JTabbedPane abas;
    private JPanel painelAbertura;
    private JPanel painelFila;
    private JPanel painelAtendimento;
    private final JLabel tituloFila = new JLabel("Chamados");
    private final JButton btnUsuarios = new JButton("Gerenciar usuários");

    public TelaGestaoChamados(ChamadoController controller, ApplicationContext context) {
        this.controller = controller;
        this.context = context;
        setTitle("Gestão de Chamados");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(900, 650);
        setLocationRelativeTo(null);
        montarTela();
        carregarCatalogos();
    }

    private void montarTela() {
        JLabel cabecalho = new JLabel("Sistema de Chamados");
        cabecalho.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        JButton sair = new JButton("Sair");
        sair.addActionListener(e -> {
            context.getBean(LoginView.class).setVisible(true);
            dispose();
        });
        btnUsuarios.addActionListener(e -> context.getBean(TelaListagemUsuario.class).setVisible(true));
        JPanel topo = new JPanel(new BorderLayout());
        topo.setBorder(BorderFactory.createEmptyBorder(12, 18, 6, 18));
        topo.add(cabecalho, BorderLayout.WEST);
        JPanel acoesTopo = new JPanel();
        acoesTopo.add(btnUsuarios);
        acoesTopo.add(sair);
        topo.add(acoesTopo, BorderLayout.EAST);

        abas = new JTabbedPane();
        painelAbertura = montarAbertura();
        painelFila = montarFila();
        abas.addTab("Abrir chamado", painelAbertura);
        abas.addTab("Meus chamados", painelFila);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(topo, BorderLayout.NORTH);
        getContentPane().add(abas, BorderLayout.CENTER);
    }

    private JPanel montarAbertura() {
        JPanel painel = new JPanel();
        painel.setBorder(BorderFactory.createEmptyBorder(22, 28, 22, 28));
        JLabel lblTitulo = new JLabel("Título:");
        JLabel lblCategoria = new JLabel("Categoria:");
        JLabel lblPrioridade = new JLabel("Prioridade:");
        JLabel lblDescricao = new JLabel("Descrição do problema:");
        descricao.setLineWrap(true);
        descricao.setWrapStyleWord(true);
        JButton abrir = new JButton("Abrir chamado");
        abrir.addActionListener(e -> abrirChamado());

        GroupLayout layout = new GroupLayout(painel);
        painel.setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo).addComponent(lblCategoria).addComponent(lblPrioridade).addComponent(lblDescricao))
                .addGap(18)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(titulo).addComponent(categorias).addComponent(prioridades)
                    .addComponent(new JScrollPane(descricao)).addComponent(abrir, GroupLayout.Alignment.TRAILING))));
        layout.setVerticalGroup(layout.createSequentialGroup()
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(lblTitulo).addComponent(titulo, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(lblCategoria).addComponent(categorias, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(lblPrioridade).addComponent(prioridades, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(lblDescricao).addComponent(new JScrollPane(descricao), GroupLayout.PREFERRED_SIZE, 180, GroupLayout.PREFERRED_SIZE))
            .addComponent(abrir));
        return painel;
    }

    private JPanel montarFila() {
        JPanel painel = new JPanel(new BorderLayout(8, 8));
        painel.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));
        tabela.setModel(new DefaultTableModel(new Object[][]{}, new String[]{
            "Protocolo", "Título", "Setor", "Categoria", "Prioridade", "Status", "Técnico", "Abertura"
        }) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        });
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) ajustarStatusDisponivel();
        });

        JPanel atendimento = new JPanel(new GridLayout(0, 2, 8, 6));
        painelAtendimento = atendimento;
        atendimento.setBorder(BorderFactory.createTitledBorder("Atendimento"));
        atendimento.add(new JLabel("Novo status:"));
        atendimento.add(status);
        atendimento.add(new JLabel("Parecer da solução (mínimo de 10 caracteres):"));
        parecer.setLineWrap(true);
        parecer.setWrapStyleWord(true);
        atendimento.add(new JScrollPane(parecer));
        JButton salvarStatus = new JButton("Atualizar status");
        salvarStatus.addActionListener(e -> atualizarStatus());
        atendimento.add(new JLabel());
        atendimento.add(salvarStatus);
        atendimento.add(new JLabel("Observação:"));
        observacao.setLineWrap(true);
        observacao.setWrapStyleWord(true);
        atendimento.add(new JScrollPane(observacao));
        JButton salvarObservacao = new JButton("Registrar observação");
        salvarObservacao.addActionListener(e -> salvarObservacao());
        JButton verObservacoes = new JButton("Ver observações");
        verObservacoes.addActionListener(e -> carregarObservacoes());
        JPanel botoesObs = new JPanel();
        botoesObs.add(salvarObservacao);
        botoesObs.add(verObservacoes);
        atendimento.add(new JLabel());
        atendimento.add(botoesObs);

        JButton atualizar = new JButton("Atualizar lista");
        atualizar.addActionListener(e -> atualizarFila());
        JPanel topoFila = new JPanel(new BorderLayout());
        topoFila.add(tituloFila, BorderLayout.WEST);
        topoFila.add(atualizar, BorderLayout.EAST);
        painel.add(topoFila, BorderLayout.NORTH);
        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);
        painel.add(atendimento, BorderLayout.SOUTH);
        return painel;
    }

    public void configurarUsuario(Usuario usuario) {
        this.usuarioLogado = usuario;
        String perfil = perfilAtual();
        boolean solicitante = perfil.equals("SOLICITANTE");
        boolean admin = perfil.equals("ADMINISTRADOR");
        btnUsuarios.setVisible(admin);
        tituloFila.setText(solicitante ? "Meus chamados" : "Fila de atendimento");
        getRootPane().putClientProperty("perfilSolicitante", solicitante);
        if (solicitante) {
            getRootPane().putClientProperty("esconderAtendimento", true);
            getRootPane().putClientProperty("esconderAbertura", false);
        } else {
            getRootPane().putClientProperty("esconderAtendimento", false);
            getRootPane().putClientProperty("esconderAbertura", true);
        }
        ajustarAbas(solicitante);
        atualizarFila();
    }

    private void ajustarAbas(boolean solicitante) {
        abas.removeAll();
        if (solicitante) {
            abas.addTab("Abrir chamado", painelAbertura);
            abas.addTab("Meus chamados", painelFila);
            habilitarAtendimento(false);
        } else {
            abas.addTab("Fila de atendimento", painelFila);
            habilitarAtendimento(true);
        }
    }

    private void habilitarAtendimento(boolean habilitado) {
        painelAtendimento.setVisible(habilitado);
        painelFila.revalidate();
        painelFila.repaint();
    }
    private String perfilAtual() {
        return usuarioLogado.getPerfilAtivo().getNome().toUpperCase(java.util.Locale.ROOT);
    }

    private void carregarCatalogos() {
        try {
            for (CategoriaChamado item : controller.listarCategorias()) categorias.addItem(item);
            for (PrioridadeChamado item : controller.listarPrioridades()) prioridades.addItem(item);
        } catch (RuntimeException erro) {
            mostrarErro(erro);
        }
    }

    private void abrirChamado() {
        try {
            controller.abrir(usuarioLogado.getId(), id(categorias), id(prioridades),
                    titulo.getText(), descricao.getText());
            titulo.setText("");
            descricao.setText("");
            atualizarFila();
            JOptionPane.showMessageDialog(this, "Chamado aberto com sucesso.");
        } catch (RuntimeException erro) {
            mostrarErro(erro);
        }
    }

    private void atualizarFila() {
        if (usuarioLogado == null) return;
        try {
            DefaultTableModel modelo = (DefaultTableModel) tabela.getModel();
            modelo.setRowCount(0);
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            java.util.List<Chamado> lista = perfilAtual().equals("SOLICITANTE")
                    ? controller.listarDoSolicitante(usuarioLogado.getId())
                    : controller.listar();
            for (Chamado chamado : lista) {
                modelo.addRow(new Object[]{
                    chamado.getId(), chamado.getTitulo(), chamado.getSetor().getNome(),
                    chamado.getCategoria().getNome(), chamado.getPrioridade().getNome(),
                    chamado.getStatus().getNome(),
                    chamado.getTecnico() == null ? "" : chamado.getTecnico().getNome(),
                    chamado.getDataAbertura().format(formato)
                });
            }
        } catch (RuntimeException erro) {
            mostrarErro(erro);
        }
    }

    private void ajustarStatusDisponivel() {
        if (usuarioLogado == null || perfilAtual().equals("SOLICITANTE")) return;
        int linha = tabela.getSelectedRow();
        status.removeAllItems();
        if (linha < 0) return;
        String atual = String.valueOf(tabela.getValueAt(linha, 5));
        if (atual.equals("ABERTO")) status.addItem("EM_ANDAMENTO");
        if (atual.equals("EM_ANDAMENTO")) status.addItem("RESOLVIDO");
        if (atual.equals("RESOLVIDO")) status.addItem("FECHADO");
    }

    private void atualizarStatus() {
        try {
            if (status.getSelectedItem() == null) throw new IllegalArgumentException("Selecione um chamado e uma mudança de status.");
            controller.atualizarStatus(idChamado(), usuarioLogado.getId(),
                    (String) status.getSelectedItem(), parecer.getText());
            parecer.setText("");
            atualizarFila();
        } catch (RuntimeException erro) {
            mostrarErro(erro);
        }
    }

    private void salvarObservacao() {
        try {
            controller.adicionarObservacao(idChamado(), usuarioLogado.getId(), observacao.getText());
            observacao.setText("");
            carregarObservacoes();
        } catch (RuntimeException erro) {
            mostrarErro(erro);
        }
    }

    private void carregarObservacoes() {
        try {
            java.util.List<ObservacaoChamado> itens = controller.listarObservacoes(idChamado());
            StringBuilder texto = new StringBuilder();
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            for (ObservacaoChamado item : itens) {
                texto.append(item.getDataRegistro().format(formato)).append(" - ")
                        .append(item.getUsuario().getNome()).append(": ")
                        .append(item.getTexto()).append(System.lineSeparator());
            }
            JOptionPane.showMessageDialog(this,
                    texto.isEmpty() ? "Ainda não há observações." : texto.toString(),
                    "Observações do chamado", JOptionPane.INFORMATION_MESSAGE);
        } catch (RuntimeException erro) {
            mostrarErro(erro);
        }
    }

    private Long idChamado() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) throw new IllegalArgumentException("Selecione um chamado na fila.");
        return ((Number) tabela.getValueAt(linha, 0)).longValue();
    }

    private Long id(JComboBox<?> combo) {
        Object item = combo.getSelectedItem();
        if (item == null) throw new IllegalArgumentException("Confira as categorias e prioridades cadastradas.");
        return ((br.com.ifba.infrastructure.entity.PersistenceEntity) item).getId();
    }

    private void mostrarErro(RuntimeException erro) {
        log.warn("Operação de chamado não concluída: {}", erro.getMessage());
        JOptionPane.showMessageDialog(this, erro.getMessage(), "Chamados", JOptionPane.ERROR_MESSAGE);
    }
}
