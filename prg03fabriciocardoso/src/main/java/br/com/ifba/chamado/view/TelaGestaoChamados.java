package br.com.ifba.chamado.view;

import br.com.ifba.chamado.controller.ChamadoController;
import br.com.ifba.chamado.entity.Chamado;
import br.com.ifba.chamado.entity.ObservacaoChamado;
import br.com.ifba.login.view.LoginView;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.view.TelaListagemUsuario;
import java.time.format.DateTimeFormatter;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
@Slf4j
public class TelaGestaoChamados extends javax.swing.JFrame {
    private final ChamadoController controller;
    private final ApplicationContext context;
    private Usuario usuarioLogado;

    public TelaGestaoChamados(ChamadoController controller, ApplicationContext context) {
        this.controller = controller;
        this.context = context;
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lblCabecalho = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        campoTitulo = new javax.swing.JTextField();
        lblDescricao = new javax.swing.JLabel();
        scrollDescricao = new javax.swing.JScrollPane();
        campoDescricao = new javax.swing.JTextArea();
        lblStatus = new javax.swing.JLabel();
        comboStatus = new javax.swing.JComboBox<>();
        lblObservacao = new javax.swing.JLabel();
        scrollObservacao = new javax.swing.JScrollPane();
        campoObservacao = new javax.swing.JTextArea();
        lblLista = new javax.swing.JLabel();
        scrollTabela = new javax.swing.JScrollPane();
        tabelaChamados = new javax.swing.JTable();
        btnUsuarios = new javax.swing.JButton();
        btnSair = new javax.swing.JButton();
        btnAbrir = new javax.swing.JButton();
        btnAtualizar = new javax.swing.JButton();
        btnSalvar = new javax.swing.JButton();
        btnVerObservacoes = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestão de Chamados");

        lblCabecalho.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblCabecalho.setText("Sistema de Chamados");
        lblTitulo.setText("Título:");
        lblDescricao.setText("Descrição do problema:");
        campoDescricao.setColumns(20);
        campoDescricao.setRows(4);
        campoDescricao.setLineWrap(true);
        campoDescricao.setWrapStyleWord(true);
        scrollDescricao.setViewportView(campoDescricao);
        lblStatus.setText("Novo status:");
        comboStatus.setModel(new DefaultComboBoxModel<>());
        lblObservacao.setText("Observação:");
        campoObservacao.setColumns(20);
        campoObservacao.setRows(3);
        campoObservacao.setLineWrap(true);
        campoObservacao.setWrapStyleWord(true);
        scrollObservacao.setViewportView(campoObservacao);
        lblLista.setText("Chamados:");
        tabelaChamados.setModel(new DefaultTableModel(
            new Object [][] {},
            new String [] {"ID", "Título", "Setor", "Solicitante", "Status"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        });
        tabelaChamados.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scrollTabela.setViewportView(tabelaChamados);
        btnUsuarios.setText("Gerenciar usuários");
        btnUsuarios.addActionListener(evt -> btnUsuariosActionPerformed(evt));
        btnSair.setText("Sair");
        btnSair.addActionListener(evt -> btnSairActionPerformed(evt));
        btnAbrir.setText("Abrir chamado");
        btnAbrir.addActionListener(evt -> btnAbrirActionPerformed(evt));
        btnAtualizar.setText("Atualizar lista");
        btnAtualizar.addActionListener(evt -> btnAtualizarActionPerformed(evt));
        btnSalvar.setText("Salvar atualização");
        btnSalvar.addActionListener(evt -> btnSalvarActionPerformed(evt));
        btnVerObservacoes.setText("Ver observações");
        btnVerObservacoes.addActionListener(evt -> btnVerObservacoesActionPerformed(evt));
        tabelaChamados.getSelectionModel().addListSelectionListener(evt -> {
            if (!evt.getValueIsAdjusting()) ajustarStatusDisponivel();
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addGap(24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup().addComponent(lblCabecalho).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(btnUsuarios).addGap(8).addComponent(btnSair))
                    .addComponent(lblTitulo)
                    .addComponent(campoTitulo)
                    .addComponent(lblDescricao)
                    .addComponent(scrollDescricao, javax.swing.GroupLayout.DEFAULT_SIZE, 820, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup().addComponent(lblStatus).addGap(12).addComponent(comboStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblObservacao)
                    .addComponent(scrollObservacao, javax.swing.GroupLayout.DEFAULT_SIZE, 820, Short.MAX_VALUE)
                    .addComponent(lblLista)
                    .addComponent(scrollTabela, javax.swing.GroupLayout.DEFAULT_SIZE, 820, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup().addComponent(btnAbrir).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(btnAtualizar).addGap(8).addComponent(btnSalvar).addGap(8).addComponent(btnVerObservacoes)))
                .addGap(24)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addGap(18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(lblCabecalho).addComponent(btnUsuarios).addComponent(btnSair))
                .addGap(14).addComponent(lblTitulo)
                .addGap(4).addComponent(campoTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8).addComponent(lblDescricao)
                .addGap(4).addComponent(scrollDescricao, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(lblStatus).addComponent(comboStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8).addComponent(lblObservacao)
                .addGap(4).addComponent(scrollObservacao, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8).addComponent(lblLista)
                .addGap(4).addComponent(scrollTabela, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                .addGap(10).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(btnAbrir).addComponent(btnAtualizar).addComponent(btnSalvar).addComponent(btnVerObservacoes))
                .addGap(18)));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnUsuariosActionPerformed(java.awt.event.ActionEvent evt) {
        context.getBean(TelaListagemUsuario.class).setVisible(true);
    }

    private void btnSairActionPerformed(java.awt.event.ActionEvent evt) {
        context.getBean(LoginView.class).setVisible(true);
        dispose();
    }

    private void btnAbrirActionPerformed(java.awt.event.ActionEvent evt) {
        abrirChamado();
    }

    private void btnAtualizarActionPerformed(java.awt.event.ActionEvent evt) {
        atualizarFila();
    }

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {
        salvarAtualizacao();
    }

    private void btnVerObservacoesActionPerformed(java.awt.event.ActionEvent evt) {
        carregarObservacoes();
    }

    public void configurarUsuario(Usuario usuario) {
        usuarioLogado = usuario;
        boolean solicitante = perfilAtual().equals("SOLICITANTE");
        lblTitulo.setVisible(solicitante);
        campoTitulo.setVisible(solicitante);
        lblDescricao.setVisible(solicitante);
        scrollDescricao.setVisible(solicitante);
        btnAbrir.setVisible(solicitante);
        lblStatus.setVisible(!solicitante);
        comboStatus.setVisible(!solicitante);
        lblObservacao.setVisible(!solicitante);
        scrollObservacao.setVisible(!solicitante);
        btnSalvar.setVisible(!solicitante);
        btnVerObservacoes.setVisible(!solicitante);
        btnUsuarios.setVisible(perfilAtual().equals("ADMINISTRADOR"));
        lblLista.setText(solicitante ? "Meus chamados:" : "Fila de atendimento:");
        tabelaChamados.getColumnModel().getColumn(0).setMinWidth(0);
        tabelaChamados.getColumnModel().getColumn(0).setMaxWidth(0);
        tabelaChamados.getColumnModel().getColumn(0).setPreferredWidth(0);
        atualizarFila();
    }

    private String perfilAtual() {
        return usuarioLogado.getPerfilAtivo().getNome().toUpperCase(java.util.Locale.ROOT);
    }

    private void abrirChamado() {
        try {
            controller.abrir(usuarioLogado.getId(), campoTitulo.getText(), campoDescricao.getText());
            campoTitulo.setText("");
            campoDescricao.setText("");
            atualizarFila();
            JOptionPane.showMessageDialog(this, "Chamado aberto com sucesso.");
        } catch (RuntimeException erro) {
            mostrarErro(erro);
        }
    }

    private void atualizarFila() {
        if (usuarioLogado == null) return;
        try {
            DefaultTableModel modelo = (DefaultTableModel) tabelaChamados.getModel();
            modelo.setRowCount(0);
            java.util.List<Chamado> lista = perfilAtual().equals("SOLICITANTE")
                    ? controller.listarDoSolicitante(usuarioLogado.getId())
                    : controller.listar();
            for (Chamado chamado : lista) {
                modelo.addRow(new Object[]{chamado.getId(), chamado.getTitulo(),
                    chamado.getSetor().getNome(), chamado.getSolicitante().getNome(),
                    chamado.getStatus().getNome()});
            }
        } catch (RuntimeException erro) {
            mostrarErro(erro);
        }
    }

    private void ajustarStatusDisponivel() {
        comboStatus.setModel(new DefaultComboBoxModel<>());
        if (usuarioLogado == null || perfilAtual().equals("SOLICITANTE")) return;
        int linha = tabelaChamados.getSelectedRow();
        if (linha < 0) return;
        String atual = String.valueOf(tabelaChamados.getValueAt(linha, 4));
        if (atual.equals("ABERTO")) comboStatus.addItem("Em andamento");
        if (atual.equals("EM_ANDAMENTO")) comboStatus.addItem("Resolvido");
    }

    private void salvarAtualizacao() {
        try {
            Long chamadoId = idChamado();
            String novoStatus = (String) comboStatus.getSelectedItem();
            String texto = campoObservacao.getText();
            if (novoStatus == null && texto.isBlank()) {
                throw new IllegalArgumentException("Escolha um status ou escreva uma observação.");
            }
            if (novoStatus != null) controller.atualizarStatus(chamadoId, usuarioLogado.getId(), novoStatus.toUpperCase(java.util.Locale.ROOT).replace(" ", "_"));
            if (!texto.isBlank()) controller.adicionarObservacao(chamadoId, usuarioLogado.getId(), texto);
            campoObservacao.setText("");
            atualizarFila();
        } catch (RuntimeException erro) {
            mostrarErro(erro);
        }
    }

    private void carregarObservacoes() {
        try {
            Long chamadoId = idChamado();
            java.util.List<ObservacaoChamado> itens = controller.listarObservacoes(chamadoId);
            StringBuilder texto = new StringBuilder("Descrição do solicitante:")
                    .append(System.lineSeparator())
                    .append(controller.buscarDescricao(chamadoId))
                    .append(System.lineSeparator()).append(System.lineSeparator())
                    .append("Observações do atendimento:")
                    .append(System.lineSeparator());
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            if (itens.isEmpty()) texto.append("Nenhuma observação adicional.");
            for (ObservacaoChamado item : itens) {
                texto.append(item.getDataRegistro().format(formato)).append(" - ")
                        .append(item.getUsuario().getNome()).append(": ")
                        .append(item.getTexto()).append(System.lineSeparator());
            }
            JOptionPane.showMessageDialog(this,
                    texto.toString(), "Detalhes do chamado", JOptionPane.INFORMATION_MESSAGE);
        } catch (RuntimeException erro) {
            mostrarErro(erro);
        }
    }

    private Long idChamado() {
        int linha = tabelaChamados.getSelectedRow();
        if (linha < 0) throw new IllegalArgumentException("Selecione um chamado na lista.");
        return ((Number) tabelaChamados.getValueAt(linha, 0)).longValue();
    }

    private void mostrarErro(RuntimeException erro) {
        log.warn("Operação de chamado não concluída: {}", erro.getMessage());
        JOptionPane.showMessageDialog(this, erro.getMessage(), "Chamados", JOptionPane.ERROR_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAbrir;
    private javax.swing.JButton btnAtualizar;
    private javax.swing.JButton btnSair;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JButton btnUsuarios;
    private javax.swing.JButton btnVerObservacoes;
    private javax.swing.JTextArea campoDescricao;
    private javax.swing.JTextField campoTitulo;
    private javax.swing.JTextArea campoObservacao;
    private javax.swing.JComboBox<String> comboStatus;
    private javax.swing.JLabel lblCabecalho;
    private javax.swing.JLabel lblDescricao;
    private javax.swing.JLabel lblLista;
    private javax.swing.JLabel lblObservacao;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JScrollPane scrollDescricao;
    private javax.swing.JScrollPane scrollObservacao;
    private javax.swing.JScrollPane scrollTabela;
    private javax.swing.JTable tabelaChamados;
    // End of variables declaration//GEN-END:variables
}
