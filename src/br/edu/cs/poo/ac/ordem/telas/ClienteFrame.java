package br.edu.cs.poo.ac.ordem.telas;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.text.MaskFormatter;

import br.edu.cs.poo.ac.ordem.entidades.Cliente;
import br.edu.cs.poo.ac.ordem.entidades.Contato;
import br.edu.cs.poo.ac.ordem.mediators.ClienteMediator;
import br.edu.cs.poo.ac.ordem.mediators.ResultadoMediator;
import br.edu.cs.poo.ac.utils.ListaString;

public class ClienteFrame extends JFrame {
    private ClienteMediator mediator = ClienteMediator.getInstancia();

    private JFormattedTextField txtCpfCnpjAcesso;
    private JButton btnBuscar;
    private JButton btnNovo;

    private JTextField txtNome;

    private JTextField txtTelefone;
    private JTextField txtEmail;
    private JCheckBox chkZapAtivo;

    private JTextField txtRua;
    private JTextField txtNumero;
    private JTextField txtComplemento;

    private JButton btnIncluir;
    private JButton btnAlterar;
    private JButton btnExcluir;
    private JButton btnLimpar;
    private JButton btnCancelar;

    private Cliente clienteEmEdicao;

    public ClienteFrame() {
        super("CRUD de Clientes");
        try {
            inicializarComponentes();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao configurar máscara: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
        configurarLayout();
        configurarAcoes();
        limparCampos();

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(null);
    }

    private void inicializarComponentes() throws Exception {
        MaskFormatter mask = new MaskFormatter("##############"); // 14 dígitos
        mask.setPlaceholderCharacter('_');
        txtCpfCnpjAcesso = new JFormattedTextField(mask);
        txtCpfCnpjAcesso.setColumns(15);

        btnBuscar = new JButton("Buscar");
        btnNovo = new JButton("Novo");

        txtNome = new JTextField(30);
        txtTelefone = new JTextField(15);
        txtEmail = new JTextField(20);
        chkZapAtivo = new JCheckBox("WhatsApp Ativo");

        txtRua = new JTextField(20);
        txtNumero = new JTextField(5);
        txtComplemento = new JTextField(10);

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
        pnlAcesso.add(new JLabel("CPF/CNPJ:"));
        pnlAcesso.add(txtCpfCnpjAcesso);
        pnlAcesso.add(btnBuscar);
        pnlAcesso.add(btnNovo);
        this.add(pnlAcesso, BorderLayout.NORTH);

        JPanel pnlDadosPrincipal = new JPanel(new GridLayout(3, 1, 5, 5));
        pnlDadosPrincipal.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5)); // Margem

        JPanel pnlNome = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlNome.add(new JLabel("Nome:"));
        pnlNome.add(txtNome);
        pnlDadosPrincipal.add(pnlNome);

        JPanel pnlContato = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlContato.setBorder(BorderFactory.createTitledBorder("Contato"));
        pnlContato.add(new JLabel("Telefone:"));
        pnlContato.add(txtTelefone);
        pnlContato.add(new JLabel("Email:"));
        pnlContato.add(txtEmail);
        pnlContato.add(chkZapAtivo);
        pnlDadosPrincipal.add(pnlContato);

        JPanel pnlEndereco = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlEndereco.setBorder(BorderFactory.createTitledBorder("Endereço"));
        pnlEndereco.add(new JLabel("Rua:"));
        pnlEndereco.add(txtRua);
        pnlEndereco.add(new JLabel("Nº:"));
        pnlEndereco.add(txtNumero);
        pnlEndereco.add(new JLabel("Complemento:"));
        pnlEndereco.add(txtComplemento);
        pnlDadosPrincipal.add(pnlEndereco);

        this.add(pnlDadosPrincipal, BorderLayout.CENTER);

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

        txtCpfCnpjAcesso.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusLost(java.awt.event.FocusEvent evt) {
                formatarCpfCnpjAoPerderFoco();
            }
        });

        btnBuscar.addActionListener(this::buscarCliente);
        btnIncluir.addActionListener(this::incluirCliente);
        btnAlterar.addActionListener(this::alterarCliente);
        btnExcluir.addActionListener(this::excluirCliente);
    }

    private String apenasNumeros(String texto) {
        if (texto == null) return "";
        return texto.replaceAll("[^0-9]", "");
    }

    private void formatarCpfCnpjAoPerderFoco() {
        String texto = (String) txtCpfCnpjAcesso.getText();
        String numeros = apenasNumeros(texto);

        if (numeros.isEmpty()) {
            return;
        }

        int tamanho = numeros.length();
        String mascara = null;

        if (tamanho == 11) {
            mascara = "###.###.###-##";
        } else if (tamanho == 14) {
            mascara = "##.###.###/####-##";
        }

        try {
            if (mascara != null) {
                MaskFormatter formatter = new MaskFormatter(mascara);
                formatter.setValueContainsLiteralCharacters(false);

                javax.swing.text.DefaultFormatterFactory factory =
                        new javax.swing.text.DefaultFormatterFactory(formatter);
                txtCpfCnpjAcesso.setFormatterFactory(factory);

                txtCpfCnpjAcesso.setText(numeros);

            } else {
                txtCpfCnpjAcesso.setFormatterFactory(null);

                txtCpfCnpjAcesso.setText(numeros);

                JOptionPane.showMessageDialog(this,
                        "Número de dígitos inválido. Digite 11 (CPF) ou 14 (CNPJ).",
                        "Aviso de Formatação", JOptionPane.WARNING_MESSAGE);
            }

            txtCpfCnpjAcesso.revalidate();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro interno na formatação: " + e.getMessage());
        }
    }

    private void limparCampos() {
        txtCpfCnpjAcesso.setValue(null);

        txtNome.setText("");
        txtTelefone.setText("");
        txtEmail.setText("");
        chkZapAtivo.setSelected(false);
        txtRua.setText("");
        txtNumero.setText("");
        txtComplemento.setText("");

        clienteEmEdicao = null;

        txtCpfCnpjAcesso.setEditable(true);
        btnIncluir.setEnabled(true);
        btnAlterar.setEnabled(false);
        btnExcluir.setEnabled(false);
    }

    private Cliente obterClienteDaTela(boolean ehAlteracao) {
        String cpfCnpjLimpo = apenasNumeros(txtCpfCnpjAcesso.getText());

        Contato contato = new Contato(
                txtEmail.getText(),
                txtTelefone.getText(),
                chkZapAtivo.isSelected()
        );

        if (ehAlteracao && clienteEmEdicao != null) {
            clienteEmEdicao.setNome(txtNome.getText());
            clienteEmEdicao.setContato(contato);
            return clienteEmEdicao;
        } else {
            return new Cliente(
                    cpfCnpjLimpo,
                    txtNome.getText(),
                    contato,
                    LocalDate.now()
            );
        }
    }

    private void preencherCampos(Cliente cliente) {
        this.clienteEmEdicao = cliente;

        txtCpfCnpjAcesso.setText(cliente.getCpfCnpj());
        formatarCpfCnpjAoPerderFoco();
        txtCpfCnpjAcesso.setEditable(false);

        txtNome.setText(cliente.getNome());

        if (cliente.getContato() != null) {
            txtTelefone.setText(cliente.getContato().getCelular());
            txtEmail.setText(cliente.getContato().getEmail());
            chkZapAtivo.setSelected(cliente.getContato().isEhZap());
        } else {
            txtTelefone.setText("");
            txtEmail.setText("");
            chkZapAtivo.setSelected(false);
        }

        btnIncluir.setEnabled(false);
        btnAlterar.setEnabled(true);
        btnExcluir.setEnabled(true);
    }

    private void buscarCliente(ActionEvent e) {
        String cpfCnpjLimpo = apenasNumeros(txtCpfCnpjAcesso.getText());

        limparCampos();
        txtCpfCnpjAcesso.setText(cpfCnpjLimpo);

        Cliente cliente = mediator.buscar(cpfCnpjLimpo);

        if (cliente != null) {
            preencherCampos(cliente);
            JOptionPane.showMessageDialog(this, "Cliente encontrado. Modo Alteração/Exclusão.");
        } else {
            JOptionPane.showMessageDialog(this, "Cliente não encontrado. Use 'Novo' para incluir.");
            txtCpfCnpjAcesso.setEditable(true);
        }
    }

    private void incluirCliente(ActionEvent e) {
        Cliente novoCliente = obterClienteDaTela(false);
        ResultadoMediator res = mediator.incluir(novoCliente);
        processarResultado(res, "Inclusão");
    }

    private void alterarCliente(ActionEvent e) {
        if (clienteEmEdicao == null) return;
        Cliente clienteAtualizado = obterClienteDaTela(true);
        ResultadoMediator res = mediator.alterar(clienteAtualizado);
        processarResultado(res, "Alteração");
    }

    private void excluirCliente(ActionEvent e) {
        if (clienteEmEdicao == null) return;

        String cpfCnpjLimpo = apenasNumeros(clienteEmEdicao.getCpfCnpj());
        ResultadoMediator res = mediator.excluir(cpfCnpjLimpo);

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
            new ClienteFrame().setVisible(true);
        });
    }
}