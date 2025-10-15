package br.edu.cs.poo.ac.ordem.telas;

import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;

import br.edu.cs.poo.ac.ordem.entidades.Desktop;
import br.edu.cs.poo.ac.ordem.entidades.Equipamento;
import br.edu.cs.poo.ac.ordem.entidades.Notebook;
import br.edu.cs.poo.ac.ordem.mediators.DadosEquipamento;
import br.edu.cs.poo.ac.ordem.mediators.EquipamentoMediator;
import br.edu.cs.poo.ac.ordem.mediators.ResultadoMediator;
import br.edu.cs.poo.ac.utils.ListaString;

public class EquipamentoFrame extends JFrame {

    private EquipamentoMediator mediator = EquipamentoMediator.getInstancia();

    private JComboBox<String> cmbTipoEquipamento;
    private JTextField txtSerialAcesso;
    private JButton btnBuscar;
    private JButton btnNovo;

    private JTextField txtSerialDados;
    private JTextField txtDescricao;
    private JComboBox<String> cmbEhNovo;
    private JTextField txtValorEstimado;
    private JLabel lblPropriedadeEspecifica;
    private JComboBox<String> cmbPropriedadeEspecifica; // Sim/Não

    private JButton btnIncluir;
    private JButton btnAlterar;
    private JButton btnExcluir;
    private JButton btnLimpar;
    private JButton btnCancelar;

    private Equipamento equipamentoEmEdicao;

    public EquipamentoFrame() {
        super("CRUD de Equipamentos");
        inicializarComponentes();
        configurarLayout();
        configurarAcoes();
        limparCampos();

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(null);
    }

    private void inicializarComponentes() {
        cmbTipoEquipamento = new JComboBox<>(new String[]{"DE - Desktop", "NO - Notebook"});
        txtSerialAcesso = new JTextField(10);
        btnBuscar = new JButton("Buscar");
        btnNovo = new JButton("Novo");

        txtSerialDados = new JTextField(10);
        txtDescricao = new JTextField(20);
        cmbEhNovo = new JComboBox<>(new String[]{"Sim", "Não"});
        txtValorEstimado = new JTextField(10);
        lblPropriedadeEspecifica = new JLabel("Propriedade Específica:");
        cmbPropriedadeEspecifica = new JComboBox<>(new String[]{"Sim", "Não"});

        btnIncluir = new JButton("Incluir");
        btnAlterar = new JButton("Alterar");
        btnExcluir = new JButton("Excluir");
        btnLimpar = new JButton("Limpar");
        btnCancelar = new JButton("Cancelar");
    }

    private void configurarLayout() {
        this.setLayout(new BorderLayout(5, 5));

        JPanel pnlAcesso = new JPanel(new FlowLayout(FlowLayout.CENTER));
        pnlAcesso.setBorder(BorderFactory.createTitledBorder("Acesso"));
        pnlAcesso.add(new JLabel("Tipo:"));
        pnlAcesso.add(cmbTipoEquipamento);
        pnlAcesso.add(new JLabel("Serial:"));
        pnlAcesso.add(txtSerialAcesso);
        pnlAcesso.add(btnBuscar);
        pnlAcesso.add(btnNovo);
        this.add(pnlAcesso, BorderLayout.NORTH);

        JPanel pnlDados = new JPanel(new GridLayout(5, 2, 5, 5));
        pnlDados.setBorder(BorderFactory.createTitledBorder("Dados do Equipamento"));
        pnlDados.add(new JLabel("Serial:"));
        pnlDados.add(txtSerialDados);
        pnlDados.add(new JLabel("Descrição:"));
        pnlDados.add(txtDescricao);
        pnlDados.add(new JLabel("É Novo:"));
        pnlDados.add(cmbEhNovo);
        pnlDados.add(new JLabel("Valor Estimado:"));
        pnlDados.add(txtValorEstimado);
        pnlDados.add(lblPropriedadeEspecifica);
        pnlDados.add(cmbPropriedadeEspecifica);
        this.add(pnlDados, BorderLayout.CENTER);

        JPanel pnlAcoes = new JPanel(new FlowLayout(FlowLayout.CENTER));
        pnlAcoes.add(btnIncluir);
        pnlAcoes.add(btnAlterar);
        pnlAcoes.add(btnExcluir);
        pnlAcoes.add(btnLimpar);
        pnlAcoes.add(btnCancelar);
        this.add(pnlAcoes, BorderLayout.SOUTH);
    }

    private void configurarAcoes() {
        btnNovo.addActionListener(e -> limparCampos());
        btnLimpar.addActionListener(e -> limparCampos());
        btnCancelar.addActionListener(e -> this.dispose());

        cmbTipoEquipamento.addActionListener(this::ajustarPropriedadeEspecifica);
        ajustarPropriedadeEspecifica(null);

        btnBuscar.addActionListener(this::buscarEquipamento);
        btnIncluir.addActionListener(this::incluirEquipamento);
        btnAlterar.addActionListener(this::alterarEquipamento);
        btnExcluir.addActionListener(this::excluirEquipamento);
    }

    private void ajustarPropriedadeEspecifica(ActionEvent e) {
        String selecao = (String) cmbTipoEquipamento.getSelectedItem();
        String tipo = selecao.substring(0, 2);

        if ("DE".equals(tipo)) {
            lblPropriedadeEspecifica.setText("É Servidor (Desktop)?");
        } else {
            lblPropriedadeEspecifica.setText("Carrega Dados Sensíveis (Notebook)?");
        }
    }

    private void limparCampos() {
        equipamentoEmEdicao = null;
        txtSerialAcesso.setText("");
        txtSerialDados.setText("");
        txtDescricao.setText("");
        cmbEhNovo.setSelectedIndex(0);
        txtValorEstimado.setText("");
        cmbPropriedadeEspecifica.setSelectedIndex(0);

        txtSerialDados.setEditable(true);
        btnIncluir.setEnabled(true);
        btnAlterar.setEnabled(false);
        btnExcluir.setEnabled(false);
    }

    private DadosEquipamento obterDadosDaTela() {
        String tipo = cmbTipoEquipamento.getSelectedItem().toString().substring(0, 2);
        boolean ehNovo = "Sim".equals(cmbEhNovo.getSelectedItem());
        boolean propEspec = "Sim".equals(cmbPropriedadeEspecifica.getSelectedItem());

        double valorEstimado = 0.0;
        try {
            valorEstimado = Double.parseDouble(txtValorEstimado.getText().replace(",", "."));
        } catch (NumberFormatException ex) {
            // Deixa 0.0, a validação de valor fica no Mediator
        }

        return new DadosEquipamento(
                txtSerialDados.getText(),
                txtDescricao.getText(),
                ehNovo,
                valorEstimado,
                tipo,
                propEspec
        );
    }

    private void preencherCampos(Equipamento equipamento) {
        this.equipamentoEmEdicao = equipamento;

        txtSerialDados.setText(equipamento.getSerial());
        txtSerialDados.setEditable(false);
        txtDescricao.setText(equipamento.getDescricao());
        cmbEhNovo.setSelectedItem(equipamento.isEhNovo() ? "Sim" : "Não");
        txtValorEstimado.setText(String.valueOf(equipamento.getValorEstimado()));

        if (equipamento instanceof Desktop) {
            cmbTipoEquipamento.setSelectedItem("DE - Desktop");
            Desktop desk = (Desktop) equipamento;
            cmbPropriedadeEspecifica.setSelectedItem(desk.isEhServidor() ? "Sim" : "Não");
        } else if (equipamento instanceof Notebook) {
            cmbTipoEquipamento.setSelectedItem("NO - Notebook");
            Notebook note = (Notebook) equipamento;
            cmbPropriedadeEspecifica.setSelectedItem(note.isCarregaDadosSensiveis() ? "Sim" : "Não");
        }

        btnIncluir.setEnabled(false);
        btnAlterar.setEnabled(true);
        btnExcluir.setEnabled(true);
    }

    private void buscarEquipamento(ActionEvent e) {
        String serialAcesso = txtSerialAcesso.getText();
        String tipo = cmbTipoEquipamento.getSelectedItem().toString().substring(0, 2);
        String idTipoSerial = tipo + serialAcesso;

        limparCampos();

        Equipamento equipamento = null;
        if ("DE".equals(tipo)) {
            equipamento = mediator.buscarDesktop(idTipoSerial);
        } else if ("NO".equals(tipo)) {
            equipamento = mediator.buscarNotebook(idTipoSerial);
        }

        if (equipamento != null) {
            preencherCampos(equipamento);
            JOptionPane.showMessageDialog(this, "Equipamento encontrado. Modo Alteração/Exclusão.");
        } else {
            JOptionPane.showMessageDialog(this, "Equipamento não encontrado. Limpe a tela ou use 'Novo'.");
            txtSerialAcesso.setText(serialAcesso);
        }
    }

    private void incluirEquipamento(ActionEvent e) {
        DadosEquipamento dados = obterDadosDaTela();
        ResultadoMediator res = mediator.incluirEquipamento(dados);
        processarResultado(res, "Inclusão");
    }

    private void alterarEquipamento(ActionEvent e) {
        if (equipamentoEmEdicao == null) return;
        DadosEquipamento dados = obterDadosDaTela();
        ResultadoMediator res = mediator.alterarEquipamento(dados);
        processarResultado(res, "Alteração");
    }

    private void excluirEquipamento(ActionEvent e) {
        if (equipamentoEmEdicao == null) return;

        String tipo = cmbTipoEquipamento.getSelectedItem().toString().substring(0, 2);
        String idTipoSerial = tipo + equipamentoEmEdicao.getSerial();

        ResultadoMediator res = null;
        if ("DE".equals(tipo)) {
            res = mediator.excluirDesktop(idTipoSerial);
        } else if ("NO".equals(tipo)) {
            res = mediator.excluirNotebook(idTipoSerial);
        }

        processarResultado(res, "Exclusão");
    }

    private void processarResultado(ResultadoMediator res, String operacao) {
        if (res.isValidado() && res.isOperacaoRealizada()) {
            JOptionPane.showMessageDialog(this, operacao + " realizada com sucesso.");
            limparCampos();
        } else if (!res.isValidado()) {
            exibirMensagensErro(res.getMensagensErro());
        } else {
            JOptionPane.showMessageDialog(this, operacao + " não pôde ser realizada.", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void exibirMensagensErro(ListaString mensagens) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < mensagens.tamanho(); i++) {
            sb.append("- ").append(mensagens.buscar(i)).append("\n");
        }

        JOptionPane.showMessageDialog(this,
                "Foram encontrados os seguintes problemas:\n\n" + sb.toString(),
                "Erros de Validação",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new EquipamentoFrame().setVisible(true);
        });
    }
}