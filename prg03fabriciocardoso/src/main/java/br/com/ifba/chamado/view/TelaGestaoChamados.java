package br.com.ifba.chamado.view;

import br.com.ifba.chamado.controller.ChamadoController;
import br.com.ifba.chamado.entity.Chamado;
import br.com.ifba.chamado.entity.CategoriaChamado;
import br.com.ifba.chamado.entity.PrioridadeChamado;
import br.com.ifba.chamado.entity.StatusChamado;
import br.com.ifba.chamado.entity.ObservacaoChamado;
import br.com.ifba.setor.entity.Setor;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.view.TelaListagemUsuario;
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
    private final JComboBox<Usuario> solicitantes = new JComboBox<>();
    private final JComboBox<Setor> setores = new JComboBox<>();
    private final JComboBox<CategoriaChamado> categorias = new JComboBox<>();
    private final JComboBox<PrioridadeChamado> prioridades = new JComboBox<>();
    private final JComboBox<Usuario> responsaveis = new JComboBox<>();
    private final JComboBox<String> status = new JComboBox<>(new String[]{"EM_ANDAMENTO", "RESOLVIDO", "FECHADO"});
    private final JTextField titulo = new JTextField();
    private final JTextArea descricao = new JTextArea(3, 30);
    private final JTextArea parecer = new JTextArea(2, 30);
    private final JTextArea observacao = new JTextArea(2, 30);
    private final JTable tabela = new JTable();
    private final JTable tabelaObservacoes = new JTable();

    public TelaGestaoChamados(ChamadoController controller, ApplicationContext context) {
        this.controller = controller;
        this.context = context;
        setTitle("Gestão de Chamados");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        montarTela();
        carregarOpcoes();
        atualizarFila();
    }

    private void montarTela() {
        JPanel abertura = new JPanel(new GridLayout(0, 2, 8, 6));
        abertura.setBorder(BorderFactory.createTitledBorder("Abrir chamado"));
        descricao.setLineWrap(true);
        descricao.setWrapStyleWord(true);
        abertura.add(new JLabel("Solicitante"));
        abertura.add(solicitantes);
        abertura.add(new JLabel("Setor"));
        abertura.add(setores);
        abertura.add(new JLabel("Categoria"));
        abertura.add(categorias);
        abertura.add(new JLabel("Prioridade"));
        abertura.add(prioridades);
        abertura.add(new JLabel("Título"));
        abertura.add(titulo);
        abertura.add(new JLabel("Descrição"));
        abertura.add(new JScrollPane(descricao));
        JButton abrir = new JButton("Abrir chamado");
        abrir.addActionListener(e -> abrirChamado());
        JButton usuarios = new JButton("Gerenciar usuários");
        usuarios.addActionListener(e -> context.getBean(TelaListagemUsuario.class).setVisible(true));
        JButton atualizar = new JButton("Atualizar fila");
        atualizar.addActionListener(e -> atualizarFila());
        JPanel botoes = new JPanel();
        botoes.add(abrir);
        botoes.add(usuarios);
        botoes.add(atualizar);
        abertura.add(new JLabel());
        abertura.add(botoes);

        tabela.setModel(new DefaultTableModel(new Object[][]{}, new String[]{"Protocolo", "Título", "Solicitante", "Setor", "Categoria", "Prioridade", "Status", "Técnico", "Abertura"}) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        });
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel atendimento = new JPanel(new GridLayout(0, 2, 8, 6));
        atendimento.setBorder(BorderFactory.createTitledBorder("Atendimento do chamado selecionado"));
        atendimento.add(new JLabel("Responsável"));
        atendimento.add(responsaveis);
        atendimento.add(new JLabel("Novo status"));
        atendimento.add(status);
        parecer.setLineWrap(true);
        parecer.setWrapStyleWord(true);
        atendimento.add(new JLabel("Parecer da solução (mínimo de 10 caracteres)"));
        atendimento.add(new JScrollPane(parecer));
        JButton atualizarStatus = new JButton("Atualizar status");
        atualizarStatus.addActionListener(e -> atualizarStatus());
        atendimento.add(new JLabel());
        atendimento.add(atualizarStatus);
        observacao.setLineWrap(true);
        observacao.setWrapStyleWord(true);
        atendimento.add(new JLabel("Observação"));
        atendimento.add(new JScrollPane(observacao));
        JButton salvarObservacao = new JButton("Salvar observação");
        salvarObservacao.addActionListener(e -> salvarObservacao());
        JButton verObservacoes = new JButton("Ver observações");
        verObservacoes.addActionListener(e -> carregarObservacoes());
        JPanel botoesObservacao = new JPanel();
        botoesObservacao.add(salvarObservacao);
        botoesObservacao.add(verObservacoes);
        atendimento.add(new JLabel());
        atendimento.add(botoesObservacao);

        tabelaObservacoes.setModel(new DefaultTableModel(new Object[][]{}, new String[]{"Data", "Autor", "Observação"}) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        });
        JPanel rodape = new JPanel(new BorderLayout());
        rodape.add(atendimento, BorderLayout.CENTER);
        rodape.add(new JScrollPane(tabelaObservacoes), BorderLayout.SOUTH);

        getContentPane().setLayout(new BorderLayout(8, 8));
        getContentPane().add(abertura, BorderLayout.NORTH);
        getContentPane().add(new JScrollPane(tabela), BorderLayout.CENTER);
        getContentPane().add(rodape, BorderLayout.SOUTH);
    }

    private void carregarOpcoes() {
        try {
            preencher(solicitantes, controller.listarUsuariosAtivos());
            preencher(responsaveis, controller.listarUsuariosAtivos());
            preencher(setores, controller.listarSetores());
            preencher(categorias, controller.listarCategorias());
            preencher(prioridades, controller.listarPrioridades());
        } catch (RuntimeException erro) {
            mostrarErro(erro);
        }
    }

    private <T> void preencher(JComboBox<T> combo, java.util.List<T> itens) {
        combo.removeAllItems();
        for (T item : itens) combo.addItem(item);
    }

    private void abrirChamado() {
        try {
            controller.abrir(id(solicitantes), id(setores), id(categorias), id(prioridades),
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
        try {
            DefaultTableModel modelo = (DefaultTableModel) tabela.getModel();
            modelo.setRowCount(0);
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            for (Chamado chamado : controller.listar()) {
                modelo.addRow(new Object[]{
                    chamado.getId(), chamado.getTitulo(), chamado.getSolicitante().getNome(),
                    chamado.getSetor().getNome(), chamado.getCategoria().getNome(),
                    chamado.getPrioridade().getNome(), chamado.getStatus().getNome(),
                    chamado.getTecnico() == null ? "" : chamado.getTecnico().getNome(),
                    chamado.getDataAbertura().format(formato)
                });
            }
        } catch (RuntimeException erro) {
            mostrarErro(erro);
        }
    }

    private void atualizarStatus() {
        try {
            controller.atualizarStatus(idChamado(), id(responsaveis),
                    (String) status.getSelectedItem(), parecer.getText());
            parecer.setText("");
            atualizarFila();
        } catch (RuntimeException erro) {
            mostrarErro(erro);
        }
    }

    private void salvarObservacao() {
        try {
            controller.adicionarObservacao(idChamado(), id(responsaveis), observacao.getText());
            observacao.setText("");
            carregarObservacoes();
        } catch (RuntimeException erro) {
            mostrarErro(erro);
        }
    }

    private void carregarObservacoes() {
        try {
            Long chamadoId = idChamado();
            DefaultTableModel modelo = (DefaultTableModel) tabelaObservacoes.getModel();
            modelo.setRowCount(0);
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            for (ObservacaoChamado item : controller.listarObservacoes(chamadoId)) {
                modelo.addRow(new Object[]{item.getDataRegistro().format(formato),
                    item.getUsuario().getNome(), item.getTexto()});
            }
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
        if (item == null) throw new IllegalArgumentException("Cadastre e ative um usuário e confira os dados do chamado.");
        return ((br.com.ifba.infrastructure.entity.PersistenceEntity) item).getId();
    }

    private void mostrarErro(RuntimeException erro) {
        log.warn("Operação de chamado não concluída: {}", erro.getMessage());
        JOptionPane.showMessageDialog(this, erro.getMessage(), "Chamados", JOptionPane.ERROR_MESSAGE);
    }
}
