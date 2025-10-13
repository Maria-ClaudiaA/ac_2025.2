package br.edu.cs.poo.ac.ordem.telas;

import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;

// VERIFIQUE SE ESTES IMPORTS BATERM COM SEUS PACOTES
import br.edu.cs.poo.ac.ordem.entidades.Desktop;
import br.edu.cs.poo.ac.ordem.entidades.Equipamento;
import br.edu.cs.poo.ac.ordem.entidades.Notebook;
import br.edu.cs.poo.ac.ordem.mediators.DadosEquipamento;
import br.edu.cs.poo.ac.ordem.mediators.EquipamentoMediator;
import br.edu.cs.poo.ac.ordem.mediators.ResultadoMediator;
import br.edu.cs.poo.ac.utils.ListaString;

public class EquipamentoFrame extends JFrame {

    // 1. ATRIBUTOS
    // Mediator (Item 5 da especificação)
    private EquipamentoMediator mediator = EquipamentoMediator.getInstancia();

    // Área de ACESSO (Busca)
    private JComboBox<String> cmbTipoEquipamento;
    private JTextField txtSerialAcesso;
    private JButton btnBuscar;
    private JButton btnNovo;

    // Área de DADOS
    private JTextField txtSerialDados;
    private JTextField txtDescricao;
    private JComboBox<String> cmbEhNovo;
    private JTextField txtValorEstimado;
    private JLabel lblPropriedadeEspecifica; // Rótulo que muda (É Servidor? / Carrega Dados Sensíveis?)
    private JComboBox<String> cmbPropriedadeEspecifica; // Sim/Não

    // Área de AÇÕES
    private JButton btnIncluir;
    private JButton btnAlterar;
    private JButton btnExcluir;
    private JButton btnLimpar;
    private JButton btnCancelar;

    // Estado da Tela
    private Equipamento equipamentoEmEdicao;

    // CONSTRUTOR
    public EquipamentoFrame() {
        super("CRUD de Equipamentos");
        inicializarComponentes();
        configurarLayout();
        configurarAcoes();
        limparCampos();

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack(); // Ajusta o tamanho da janela
        this.setLocationRelativeTo(null);
    }

    // --- MÉTODOS DE CONFIGURAÇÃO ---

    private void inicializarComponentes() {
        // Área de Acesso
        cmbTipoEquipamento = new JComboBox<>(new String[]{"DE - Desktop", "NO - Notebook"});
        txtSerialAcesso = new JTextField(10);
        btnBuscar = new JButton("Buscar");
        btnNovo = new JButton("Novo");

        // Área de Dados
        txtSerialDados = new JTextField(10);
        txtDescricao = new JTextField(20);
        cmbEhNovo = new JComboBox<>(new String[]{"Sim", "Não"});
        txtValorEstimado = new JTextField(10);
        lblPropriedadeEspecifica = new JLabel("Propriedade Específica:");
        cmbPropriedadeEspecifica = new JComboBox<>(new String[]{"Sim", "Não"});

        // Área de Ações
        btnIncluir = new JButton("Incluir");
        btnAlterar = new JButton("Alterar");
        btnExcluir = new JButton("Excluir");
        btnLimpar = new JButton("Limpar");
        btnCancelar = new JButton("Cancelar");
    }

    private void configurarLayout() {
        this.setLayout(new BorderLayout(5, 5));

        // PAINEL NORTE (Acesso)
        JPanel pnlAcesso = new JPanel(new FlowLayout(FlowLayout.CENTER));
        pnlAcesso.setBorder(BorderFactory.createTitledBorder("Acesso"));
        pnlAcesso.add(new JLabel("Tipo:"));
        pnlAcesso.add(cmbTipoEquipamento);
        pnlAcesso.add(new JLabel("Serial:"));
        pnlAcesso.add(txtSerialAcesso);
        pnlAcesso.add(btnBuscar);
        pnlAcesso.add(btnNovo);
        this.add(pnlAcesso, BorderLayout.NORTH);

        // PAINEL CENTRAL (Dados)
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

        // PAINEL SUL (Ações)
        JPanel pnlAcoes = new JPanel(new FlowLayout(FlowLayout.CENTER));
        pnlAcoes.add(btnIncluir);
        pnlAcoes.add(btnAlterar);
        pnlAcoes.add(btnExcluir);
        pnlAcoes.add(btnLimpar);
        pnlAcoes.add(btnCancelar);
        this.add(pnlAcoes, BorderLayout.SOUTH);
    }

    private void configurarAcoes() {
        // Ações de Estado
        btnNovo.addActionListener(e -> limparCampos());
        btnLimpar.addActionListener(e -> limparCampos());
        btnCancelar.addActionListener(e -> this.dispose());

        // Ação para mudar o rótulo da propriedade específica
        cmbTipoEquipamento.addActionListener(this::ajustarPropriedadeEspecifica);
        ajustarPropriedadeEspecifica(null);

        // LIGANDO OS BOTÕES DE CRUD AO MEDIATOR
        btnBuscar.addActionListener(this::buscarEquipamento);
        btnIncluir.addActionListener(this::incluirEquipamento);
        btnAlterar.addActionListener(this::alterarEquipamento);
        btnExcluir.addActionListener(this::excluirEquipamento);
    }

    // Altera o Rótulo baseado na seleção do ComboBox
    private void ajustarPropriedadeEspecifica(ActionEvent e) {
        String selecao = (String) cmbTipoEquipamento.getSelectedItem();
        // Assume que a string é "DE - Desktop" ou "NO - Notebook"
        String tipo = selecao.substring(0, 2);

        if ("DE".equals(tipo)) {
            lblPropriedadeEspecifica.setText("É Servidor (Desktop)?");
        } else { // "NO"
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

        // Configura o estado para NOVO
        txtSerialDados.setEditable(true);
        btnIncluir.setEnabled(true);
        btnAlterar.setEnabled(false);
        btnExcluir.setEnabled(false);
    }

    // --- LÓGICA DE DADOS E CRUD ---

    // 3.1. Coleta dados da tela e cria o DTO (usando o construtor de 6 argumentos)
    private DadosEquipamento obterDadosDaTela() {
        String tipo = cmbTipoEquipamento.getSelectedItem().toString().substring(0, 2);
        boolean ehNovo = "Sim".equals(cmbEhNovo.getSelectedItem());
        boolean propEspec = "Sim".equals(cmbPropriedadeEspecifica.getSelectedItem());

        double valorEstimado = 0.0;
        try {
            // Importante: substitui vírgula por ponto para o Double.parseDouble funcionar
            valorEstimado = Double.parseDouble(txtValorEstimado.getText().replace(",", "."));
        } catch (NumberFormatException ex) {
            // Deixa 0.0, a validação de valor fica no Mediator
        }

        // CHAMA O CONSTRUTOR DE 6 ARGUMENTOS DO DADOS EQUIPAMENTO
        return new DadosEquipamento(
                txtSerialDados.getText(),
                txtDescricao.getText(),
                ehNovo,
                valorEstimado,
                tipo,
                propEspec
        );
    }

    // Preenche a tela com os dados de um Equipamento encontrado
    private void preencherCampos(Equipamento equipamento) {
        this.equipamentoEmEdicao = equipamento;

        txtSerialDados.setText(equipamento.getSerial());
        txtSerialDados.setEditable(false); // Não permite alterar o Serial no modo Edição
        txtDescricao.setText(equipamento.getDescricao());
        cmbEhNovo.setSelectedItem(equipamento.isEhNovo() ? "Sim" : "Não");
        txtValorEstimado.setText(String.valueOf(equipamento.getValorEstimado()));

        // Determina o tipo e a propriedade específica para preencher a tela corretamente
        if (equipamento instanceof Desktop) {
            cmbTipoEquipamento.setSelectedItem("DE - Desktop");
            Desktop desk = (Desktop) equipamento;
            cmbPropriedadeEspecifica.setSelectedItem(desk.isEhServidor() ? "Sim" : "Não");
        } else if (equipamento instanceof Notebook) {
            cmbTipoEquipamento.setSelectedItem("NO - Notebook");
            Notebook note = (Notebook) equipamento;
            cmbPropriedadeEspecifica.setSelectedItem(note.isCarregaDadosSensiveis() ? "Sim" : "Não");
        }

        // Configura o estado para EDIÇÃO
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
            txtSerialAcesso.setText(serialAcesso); // Mantém o serial na busca para nova tentativa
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

    // 3.2. Processa o Resultado (Item 8 e 9 da especificação)
    private void processarResultado(ResultadoMediator res, String operacao) {
        if (res.isValidado() && res.isOperacaoRealizada()) {
            JOptionPane.showMessageDialog(this, operacao + " realizada com sucesso.");
            limparCampos();
        } else if (!res.isValidado()) {
            exibirMensagensErro(res.getMensagensErro());
        } else {
            // Validado, mas não Realizada (Ex: Exclusão falhou porque o ID não existe, mas já foi checado no buscar)
            JOptionPane.showMessageDialog(this, operacao + " não pôde ser realizada.", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    // Exibe os erros
    private void exibirMensagensErro(ListaString mensagens) {
        StringBuilder sb = new StringBuilder();
        // Itera sobre a ListaString e monta a mensagem
        for (int i = 0; i < mensagens.tamanho(); i++) {
            sb.append("- ").append(mensagens.buscar(i)).append("\n");
        }

        JOptionPane.showMessageDialog(this,
                "Foram encontrados os seguintes problemas:\n\n" + sb.toString(),
                "Erros de Validação",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        // Inicia a aplicação na Thread de Eventos do Swing
        javax.swing.SwingUtilities.invokeLater(() -> {
            new EquipamentoFrame().setVisible(true);
        });
    }
}