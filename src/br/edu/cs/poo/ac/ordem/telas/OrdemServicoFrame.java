package br.edu.cs.poo.ac.ordem.telas;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.*;

import br.edu.cs.poo.ac.excecoes.ExcecaoNegocio;
import br.edu.cs.poo.ac.ordem.entidades.FechamentoOrdemServico;
import br.edu.cs.poo.ac.ordem.entidades.OrdemServico;
import br.edu.cs.poo.ac.ordem.entidades.PrecoBase;
import br.edu.cs.poo.ac.ordem.mediators.DadosOrdemServico;
import br.edu.cs.poo.ac.ordem.mediators.OrdemServicoMediator;
import br.edu.cs.poo.ac.ordem.mediators.ResultadoMediator;
import br.edu.cs.poo.ac.utils.ListaString;

public class OrdemServicoFrame extends JFrame {
    private OrdemServicoMediator mediator = OrdemServicoMediator.getInstancia();

    // Componentes Aba Incluir
    private JTextField txtCpfCnpjCliente;
    private JComboBox<String> cmbPrecoBase;
    private JTextField txtIdEquipamento;
    private JTextField txtVendedor;
    private JButton btnIncluir;
    private JButton btnLimparIncluir;

    // Componentes Aba Cancelar
    private JTextField txtNumeroOrdemCancelar;
    private JButton btnBuscarCancelar;
    private JTextArea txtInfoOrdemCancelar;
    private JTextField txtMotivoCancelamento;
    private JButton btnCancelar;
    private JButton btnLimparCancelar;
    private OrdemServico ordemParaCancelar;

    // Componentes Aba Fechar
    private JTextField txtNumeroOrdemFechar;
    private JButton btnBuscarFechar;
    private JTextArea txtInfoOrdemFechar;
    private JTextArea txtRelatorioFinal;
    private JCheckBox chkPago;
    private JButton btnFechar;
    private JButton btnLimparFechar;
    private OrdemServico ordemParaFechar;

    public OrdemServicoFrame() {
        super("Gerenciamento de Ordens de Serviço");
        inicializarComponentes();
        configurarLayout();
        configurarAcoes();

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(700, 500);
        this.setLocationRelativeTo(null);
    }

    private void inicializarComponentes() {
        // Aba Incluir
        txtCpfCnpjCliente = new JTextField(15);
        cmbPrecoBase = new JComboBox<>(new String[]{
                "1 - Manutenção Normal",
                "2 - Manutenção Emergencial",
                "3 - Revisão",
                "4 - Limpeza"
        });
        txtIdEquipamento = new JTextField(15);
        txtVendedor = new JTextField(20);
        btnIncluir = new JButton("Incluir Ordem");
        btnLimparIncluir = new JButton("Limpar");

        // Aba Cancelar
        txtNumeroOrdemCancelar = new JTextField(30);
        btnBuscarCancelar = new JButton("Buscar");
        txtInfoOrdemCancelar = new JTextArea(5, 40);
        txtInfoOrdemCancelar.setEditable(false);
        txtInfoOrdemCancelar.setBackground(new Color(245, 245, 245));
        txtMotivoCancelamento = new JTextField(30);
        btnCancelar = new JButton("Cancelar Ordem");
        btnCancelar.setEnabled(false);
        btnLimparCancelar = new JButton("Limpar");

        // Aba Fechar
        txtNumeroOrdemFechar = new JTextField(30);
        btnBuscarFechar = new JButton("Buscar");
        txtInfoOrdemFechar = new JTextArea(5, 40);
        txtInfoOrdemFechar.setEditable(false);
        txtInfoOrdemFechar.setBackground(new Color(245, 245, 245));
        txtRelatorioFinal = new JTextArea(5, 40);
        chkPago = new JCheckBox("Ordem Paga");
        btnFechar = new JButton("Fechar Ordem");
        btnFechar.setEnabled(false);
        btnLimparFechar = new JButton("Limpar");
    }

    private void configurarLayout() {
        JTabbedPane tabbedPane = new JTabbedPane();

        // Aba Incluir
        JPanel pnlIncluir = criarPainelIncluir();
        tabbedPane.addTab("Incluir Ordem", pnlIncluir);

        // Aba Cancelar
        JPanel pnlCancelar = criarPainelCancelar();
        tabbedPane.addTab("Cancelar Ordem", pnlCancelar);

        // Aba Fechar
        JPanel pnlFechar = criarPainelFechar();
        tabbedPane.addTab("Fechar Ordem", pnlFechar);

        this.add(tabbedPane);
    }

    private JPanel criarPainelIncluir() {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel pnlDados = new JPanel(new GridLayout(4, 2, 10, 10));
        pnlDados.setBorder(BorderFactory.createTitledBorder("Dados da Ordem"));

        pnlDados.add(new JLabel("CPF/CNPJ Cliente:"));
        pnlDados.add(txtCpfCnpjCliente);

        pnlDados.add(new JLabel("Preço Base:"));
        pnlDados.add(cmbPrecoBase);

        pnlDados.add(new JLabel("ID Equipamento (Ex: DE001, NO002):"));
        pnlDados.add(txtIdEquipamento);

        pnlDados.add(new JLabel("Vendedor:"));
        pnlDados.add(txtVendedor);

        painel.add(pnlDados, BorderLayout.CENTER);

        JPanel pnlBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER));
        pnlBotoes.add(btnIncluir);
        pnlBotoes.add(btnLimparIncluir);

        painel.add(pnlBotoes, BorderLayout.SOUTH);

        return painel;
    }

    private JPanel criarPainelCancelar() {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Painel de busca
        JPanel pnlBusca = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlBusca.setBorder(BorderFactory.createTitledBorder("Buscar Ordem"));
        pnlBusca.add(new JLabel("Número da Ordem:"));
        pnlBusca.add(txtNumeroOrdemCancelar);
        pnlBusca.add(btnBuscarCancelar);

        painel.add(pnlBusca, BorderLayout.NORTH);

        // Painel central com informações
        JPanel pnlCentro = new JPanel(new BorderLayout(10, 10));

        JPanel pnlInfo = new JPanel(new BorderLayout());
        pnlInfo.setBorder(BorderFactory.createTitledBorder("Informações da Ordem"));
        JScrollPane scrollInfo = new JScrollPane(txtInfoOrdemCancelar);
        pnlInfo.add(scrollInfo);
        pnlCentro.add(pnlInfo, BorderLayout.NORTH);

        JPanel pnlMotivo = new JPanel(new BorderLayout());
        pnlMotivo.setBorder(BorderFactory.createTitledBorder("Cancelamento"));
        JPanel pnlMotivoInput = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlMotivoInput.add(new JLabel("Motivo:"));
        pnlMotivoInput.add(txtMotivoCancelamento);
        pnlMotivo.add(pnlMotivoInput);
        pnlCentro.add(pnlMotivo, BorderLayout.CENTER);

        painel.add(pnlCentro, BorderLayout.CENTER);

        // Botões
        JPanel pnlBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER));
        pnlBotoes.add(btnCancelar);
        pnlBotoes.add(btnLimparCancelar);

        painel.add(pnlBotoes, BorderLayout.SOUTH);

        return painel;
    }

    private JPanel criarPainelFechar() {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Painel de busca
        JPanel pnlBusca = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlBusca.setBorder(BorderFactory.createTitledBorder("Buscar Ordem"));
        pnlBusca.add(new JLabel("Número da Ordem:"));
        pnlBusca.add(txtNumeroOrdemFechar);
        pnlBusca.add(btnBuscarFechar);

        painel.add(pnlBusca, BorderLayout.NORTH);

        // Painel central
        JPanel pnlCentro = new JPanel(new BorderLayout(10, 10));

        JPanel pnlInfo = new JPanel(new BorderLayout());
        pnlInfo.setBorder(BorderFactory.createTitledBorder("Informações da Ordem"));
        JScrollPane scrollInfo = new JScrollPane(txtInfoOrdemFechar);
        pnlInfo.add(scrollInfo);
        pnlCentro.add(pnlInfo, BorderLayout.NORTH);

        JPanel pnlFechamento = new JPanel(new BorderLayout(5, 5));
        pnlFechamento.setBorder(BorderFactory.createTitledBorder("Fechamento"));

        JPanel pnlRelatorio = new JPanel(new BorderLayout());
        pnlRelatorio.add(new JLabel("Relatório Final:"), BorderLayout.NORTH);
        JScrollPane scrollRelatorio = new JScrollPane(txtRelatorioFinal);
        pnlRelatorio.add(scrollRelatorio, BorderLayout.CENTER);

        pnlFechamento.add(pnlRelatorio, BorderLayout.CENTER);
        pnlFechamento.add(chkPago, BorderLayout.SOUTH);

        pnlCentro.add(pnlFechamento, BorderLayout.CENTER);

        painel.add(pnlCentro, BorderLayout.CENTER);

        // Botões
        JPanel pnlBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER));
        pnlBotoes.add(btnFechar);
        pnlBotoes.add(btnLimparFechar);

        painel.add(pnlBotoes, BorderLayout.SOUTH);

        return painel;
    }

    private void configurarAcoes() {
        // Aba Incluir
        btnIncluir.addActionListener(this::incluirOrdem);
        btnLimparIncluir.addActionListener(e -> limparCamposIncluir());

        // Aba Cancelar
        btnBuscarCancelar.addActionListener(this::buscarOrdemParaCancelar);
        btnCancelar.addActionListener(this::cancelarOrdem);
        btnLimparCancelar.addActionListener(e -> limparCamposCancelar());

        // Aba Fechar
        btnBuscarFechar.addActionListener(this::buscarOrdemParaFechar);
        btnFechar.addActionListener(this::fecharOrdem);
        btnLimparFechar.addActionListener(e -> limparCamposFechar());
    }

    // ===== MÉTODOS ABA INCLUIR =====
    private void incluirOrdem(ActionEvent e) {
        String cpfCnpj = txtCpfCnpjCliente.getText().replaceAll("[^0-9]", "");
        String precoStr = cmbPrecoBase.getSelectedItem().toString();
        int codigoPreco = Integer.parseInt(precoStr.substring(0, 1));
        String idEquipamento = txtIdEquipamento.getText().trim();
        String vendedor = txtVendedor.getText().trim();

        DadosOrdemServico dados = new DadosOrdemServico(cpfCnpj, codigoPreco, idEquipamento, vendedor);

        try {
            mediator.incluir(dados);
            JOptionPane.showMessageDialog(this,
                    "Ordem de serviço incluída com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE);
            limparCamposIncluir();
        } catch (ExcecaoNegocio ex) {
            exibirMensagensErro(ex.getRes().getMensagensErro());
        }
    }

    private void limparCamposIncluir() {
        txtCpfCnpjCliente.setText("");
        cmbPrecoBase.setSelectedIndex(0);
        txtIdEquipamento.setText("");
        txtVendedor.setText("");
    }

    // ===== MÉTODOS ABA CANCELAR =====
    private void buscarOrdemParaCancelar(ActionEvent e) {
        String numeroOrdem = txtNumeroOrdemCancelar.getText().trim();

        if (numeroOrdem.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Informe o número da ordem!",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        OrdemServico ordem = mediator.buscar(numeroOrdem);

        if (ordem == null) {
            JOptionPane.showMessageDialog(this,
                    "Ordem não encontrada!",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            txtInfoOrdemCancelar.setText("");
            btnCancelar.setEnabled(false);
            ordemParaCancelar = null;
            return;
        }

        ordemParaCancelar = ordem;
        exibirInformacoesOrdem(ordem, txtInfoOrdemCancelar);
        btnCancelar.setEnabled(true);
    }

    private void cancelarOrdem(ActionEvent e) {
        if (ordemParaCancelar == null) {
            JOptionPane.showMessageDialog(this,
                    "Busque uma ordem primeiro!",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String motivo = txtMotivoCancelamento.getText().trim();

        if (motivo.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Informe o motivo do cancelamento!",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            mediator.cancelar(ordemParaCancelar.getNumero(), motivo, LocalDateTime.now());
            JOptionPane.showMessageDialog(this,
                    "Ordem cancelada com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE);
            limparCamposCancelar();
        } catch (ExcecaoNegocio ex) {
            exibirMensagensErro(ex.getRes().getMensagensErro());
        }
    }

    private void limparCamposCancelar() {
        txtNumeroOrdemCancelar.setText("");
        txtInfoOrdemCancelar.setText("");
        txtMotivoCancelamento.setText("");
        btnCancelar.setEnabled(false);
        ordemParaCancelar = null;
    }

    // ===== MÉTODOS ABA FECHAR =====
    private void buscarOrdemParaFechar(ActionEvent e) {
        String numeroOrdem = txtNumeroOrdemFechar.getText().trim();

        if (numeroOrdem.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Informe o número da ordem!",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        OrdemServico ordem = mediator.buscar(numeroOrdem);

        if (ordem == null) {
            JOptionPane.showMessageDialog(this,
                    "Ordem não encontrada!",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            txtInfoOrdemFechar.setText("");
            btnFechar.setEnabled(false);
            ordemParaFechar = null;
            return;
        }

        ordemParaFechar = ordem;
        exibirInformacoesOrdem(ordem, txtInfoOrdemFechar);
        btnFechar.setEnabled(true);
    }

    private void fecharOrdem(ActionEvent e) {
        if (ordemParaFechar == null) {
            JOptionPane.showMessageDialog(this,
                    "Busque uma ordem primeiro!",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String relatorio = txtRelatorioFinal.getText().trim();

        if (relatorio.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Informe o relatório final!",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        FechamentoOrdemServico fechamento = new FechamentoOrdemServico(
                ordemParaFechar.getNumero(),
                LocalDate.now(),
                chkPago.isSelected(),
                relatorio
        );

        try {
            mediator.fechar(fechamento);
            JOptionPane.showMessageDialog(this,
                    "Ordem fechada com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE);
            limparCamposFechar();
        } catch (ExcecaoNegocio ex) {
            exibirMensagensErro(ex.getRes().getMensagensErro());
        }
    }

    private void limparCamposFechar() {
        txtNumeroOrdemFechar.setText("");
        txtInfoOrdemFechar.setText("");
        txtRelatorioFinal.setText("");
        chkPago.setSelected(false);
        btnFechar.setEnabled(false);
        ordemParaFechar = null;
    }

    // ===== MÉTODOS AUXILIARES =====
    private void exibirInformacoesOrdem(OrdemServico ordem, JTextArea textArea) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        StringBuilder sb = new StringBuilder();
        sb.append("Número: ").append(ordem.getNumero()).append("\n");
        sb.append("Cliente: ").append(ordem.getCliente().getNome()).append("\n");
        sb.append("CPF/CNPJ: ").append(ordem.getCliente().getCpfCnpj()).append("\n");
        sb.append("Preço Base: ").append(ordem.getPrecoBase().getDescricao()).append("\n");
        sb.append("Equipamento: ").append(ordem.getEquipamento().getDescricao()).append("\n");
        sb.append("Abertura: ").append(ordem.getDataHoraAbertura().format(formatter)).append("\n");
        sb.append("Prazo: ").append(ordem.getPrazoEmDias()).append(" dias\n");
        sb.append("Valor: R$ ").append(String.format("%.2f", ordem.getValor())).append("\n");
        sb.append("Status: ").append(ordem.getStatus().getDescricao()).append("\n");

        if (ordem.getVendedor() != null) {
            sb.append("Vendedor: ").append(ordem.getVendedor()).append("\n");
        }

        textArea.setText(sb.toString());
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
        SwingUtilities.invokeLater(() -> {
            new OrdemServicoFrame().setVisible(true);
        });
    }
}