package br.com.ifba.chamado.view;

import br.com.ifba.chamado.controller.ChamadoController;
import br.com.ifba.chamado.entity.Chamado;
import br.com.ifba.chamado.entity.ObservacaoChamado;
import br.com.ifba.login.view.LoginView;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.view.TelaListagemUsuario;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.time.format.DateTimeFormatter;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.WindowConstants;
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
    private final JTextField titulo = new JTextField();
    private final JTextArea descricao = new JTextArea(7, 40);
    private final JComboBox<String> status = new JComboBox<>();
    private final JTextArea observacao = new JTextArea(3, 30);
    private final javax.swing.JTable tabela = new javax.swing.JTable();
    private Usuario usuarioLogado;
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
        JPanel painel = new JPanel(new BorderLayout(8, 8));
        painel.setBorder(BorderFactory.createEmptyBorder(22, 28, 22, 28));
        JPanel campos = new JPanel();
        campos.setLayout(new BoxLayout(campos, BoxLayout.Y_AXIS));
        descricao.setLineWrap(true);
        descricao.setWrapStyleWord(true);
        campos.add(new JLabel("Título:"));
        campos.add(titulo);
        campos.add(Box.createVerticalStrut(12));
        campos.add(new JLabel("Descrição do problema:"));
        JScrollPane rolagemDescricao = new JScrollPane(descricao);
        rolagemDescricao.setPreferredSize(new Dimension(600, 240));
        campos.add(rolagemDescricao);
        painel.add(campos, BorderLayout.CENTER);

        JButton abrir = new JButton("Abrir chamado");
        abrir.addActionListener(e -> abrirChamado());
        painel.add(abrir, BorderLayout.SOUTH);
        return painel;
    }

    private JPanel montarFila() {
        JPanel painel = new JPanel(new BorderLayout(8, 8));
        painel.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));
        tabela.setModel(new DefaultTableModel(new Object[][]{}, new String[]{
            "ID", "Título", "Setor", "Solicitante", "Status"
        }) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        });
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.getColumnModel().getColumn(0).setMinWidth(0);
        tabela.getColumnModel().getColumn(0).setMaxWidth(0);
        tabela.getColumnModel().getColumn(0).setPreferredWidth(0);
        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) ajustarStatusDisponivel();
        });

        painelAtendimento = new JPanel(new GridLayout(0, 2, 8, 6));
        painelAtendimento.setBorder(BorderFactory.createTitledBorder("Atendimento"));
        painelAtendimento.add(new JLabel("Novo status:"));
        painelAtendimento.add(status);
        painelAtendimento.add(new JLabel("Observação:"));
        observacao.setLineWrap(true);
        observacao.setWrapStyleWord(true);
        painelAtendimento.add(new JScrollPane(observacao));

        JButton salvar = new JButton("Salvar atualização");
        salvar.addActionListener(e -> salvarAtualizacao());
        JButton verObservacoes = new JButton("Ver observações");
        verObservacoes.addActionListener(e -> carregarObservacoes());
        painelAtendimento.add(new JLabel());
        JPanel botoes = new JPanel();
        botoes.add(salvar);
        botoes.add(verObservacoes);
        painelAtendimento.add(botoes);

        JButton atualizar = new JButton("Atualizar lista");
        atualizar.addActionListener(e -> atualizarFila());
        JPanel topoFila = new JPanel(new BorderLayout());
        topoFila.add(tituloFila, BorderLayout.WEST);
        topoFila.add(atualizar, BorderLayout.EAST);
        painel.add(topoFila, BorderLayout.NORTH);
        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);
        painel.add(painelAtendimento, BorderLayout.SOUTH);
        return painel;
    }

    public void configurarUsuario(Usuario usuario) {
        usuarioLogado = usuario;
        String perfil = perfilAtual();
        boolean solicitante = perfil.equals("SOLICITANTE");
        btnUsuarios.setVisible(perfil.equals("ADMINISTRADOR"));
        tituloFila.setText(solicitante ? "Meus chamados" : "Fila de atendimento");
        ajustarAbas(solicitante);
        atualizarFila();
    }

    private void ajustarAbas(boolean solicitante) {
        abas.removeAll();
        if (solicitante) {
            abas.addTab("Abrir chamado", painelAbertura);
            abas.addTab("Meus chamados", painelFila);
            painelAtendimento.setVisible(false);
        } else {
            abas.addTab("Fila de atendimento", painelFila);
            painelAtendimento.setVisible(true);
        }
    }

    private String perfilAtual() {
        return usuarioLogado.getPerfilAtivo().getNome().toUpperCase(java.util.Locale.ROOT);
    }

    private void abrirChamado() {
        try {
            controller.abrir(usuarioLogado.getId(), titulo.getText(), descricao.getText());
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
            java.util.List<Chamado> lista = perfilAtual().equals("SOLICITANTE")
                    ? controller.listarDoSolicitante(usuarioLogado.getId())
                    : controller.listar();
            for (Chamado chamado : lista) {
                modelo.addRow(new Object[]{
                    chamado.getId(), chamado.getTitulo(), chamado.getSetor().getNome(),
                    chamado.getSolicitante().getNome(), chamado.getStatus().getNome()
                });
            }
        } catch (RuntimeException erro) {
            mostrarErro(erro);
        }
    }

    private void ajustarStatusDisponivel() {
        status.setModel(new DefaultComboBoxModel<>());
        if (usuarioLogado == null || perfilAtual().equals("SOLICITANTE")) return;
        int linha = tabela.getSelectedRow();
        if (linha < 0) return;
        String atual = String.valueOf(tabela.getValueAt(linha, 4));
        if (atual.equals("ABERTO")) status.addItem("EM_ANDAMENTO");
        if (atual.equals("EM_ANDAMENTO")) status.addItem("RESOLVIDO");
    }

    private void salvarAtualizacao() {
        try {
            Long chamadoId = idChamado();
            String novoStatus = (String) status.getSelectedItem();
            String texto = observacao.getText();
            if (novoStatus == null && texto.isBlank()) {
                throw new IllegalArgumentException("Escolha um status ou escreva uma observação.");
            }
            if (novoStatus != null) {
                controller.atualizarStatus(chamadoId, usuarioLogado.getId(), novoStatus);
            }
            if (!texto.isBlank()) {
                controller.adicionarObservacao(chamadoId, usuarioLogado.getId(), texto);
            }
            observacao.setText("");
            atualizarFila();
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

    private void mostrarErro(RuntimeException erro) {
        log.warn("Operação de chamado não concluída: {}", erro.getMessage());
        JOptionPane.showMessageDialog(this, erro.getMessage(), "Chamados", JOptionPane.ERROR_MESSAGE);
    }
}