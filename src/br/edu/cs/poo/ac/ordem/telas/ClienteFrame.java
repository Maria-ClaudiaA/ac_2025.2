package br.edu.cs.poo.ac.ordem.telas;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.text.MaskFormatter;

// Imports de seus pacotes
import br.edu.cs.poo.ac.ordem.entidades.Cliente;
import br.edu.cs.poo.ac.ordem.entidades.Contato;
import br.edu.cs.poo.ac.ordem.mediators.ClienteMediator;
import br.edu.cs.poo.ac.ordem.mediators.ResultadoMediator;
import br.edu.cs.poo.ac.utils.ListaString;

public class ClienteFrame extends JFrame {

    // 1. ATRIBUTOS
    private ClienteMediator mediator = ClienteMediator.getInstancia();

    // Área de ACESSO (Onde está o desafio do CPF/CNPJ)
    private JFormattedTextField txtCpfCnpjAcesso;
    private JButton btnBuscar;
    private JButton btnNovo;

    // Área de DADOS do Cliente
    private JTextField txtNome;
    // Campos de Contato
    private JTextField txtTelefone;
    private JTextField txtEmail;
    private JCheckBox chkZapAtivo;

    // Campos de Endereço (Assumindo que Endereco tem esses atributos ou são parte do DTO/Cliente)
    private JTextField txtRua;
    private JTextField txtNumero;
    private JTextField txtComplemento;

    // Área de AÇÕES
    private JButton btnIncluir;
    private JButton btnAlterar;
    private JButton btnExcluir;
    private JButton btnLimpar;
    private JButton btnCancelar;

    // Estado da Tela
    private Cliente clienteEmEdicao;

    // CONSTRUTOR
    public ClienteFrame() {
        super("CRUD de Clientes");
        try {
            inicializarComponentes();
        } catch (Exception e) {
            // Trata erro na criação do MaskFormatter
            JOptionPane.showMessageDialog(this, "Erro ao configurar máscara: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
        configurarLayout();
        configurarAcoes();
        limparCampos();

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(null);
    }

    // --- MÉTODOS DE CONFIGURAÇÃO ---

    private void inicializarComponentes() throws Exception {
        // ÁREA DE ACESSO: Implementação do Campo CPF/CNPJ com MÁSCARA
        // A máscara permite no MÁXIMO 14 dígitos.
        MaskFormatter mask = new MaskFormatter("##############"); // 14 dígitos
        mask.setPlaceholderCharacter('_');
        txtCpfCnpjAcesso = new JFormattedTextField(mask);
        txtCpfCnpjAcesso.setColumns(15);

        btnBuscar = new JButton("Buscar");
        btnNovo = new JButton("Novo");

        // ÁREA DE DADOS
        txtNome = new JTextField(30);
        txtTelefone = new JTextField(15);
        txtEmail = new JTextField(20);
        chkZapAtivo = new JCheckBox("WhatsApp Ativo");

        // Endereço
        txtRua = new JTextField(20);
        txtNumero = new JTextField(5);
        txtComplemento = new JTextField(10);

        // ÁREA DE AÇÕES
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
        pnlAcesso.add(new JLabel("CPF/CNPJ:"));
        pnlAcesso.add(txtCpfCnpjAcesso);
        pnlAcesso.add(btnBuscar);
        pnlAcesso.add(btnNovo);
        this.add(pnlAcesso, BorderLayout.NORTH);

        // PAINEL CENTRAL (Dados + Contato + Endereço)
        JPanel pnlDadosPrincipal = new JPanel(new GridLayout(3, 1, 5, 5));
        pnlDadosPrincipal.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5)); // Margem

        // Sub-Painel 1: Dados Básicos (Nome)
        JPanel pnlNome = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlNome.add(new JLabel("Nome:"));
        pnlNome.add(txtNome);
        pnlDadosPrincipal.add(pnlNome);

        // Sub-Painel 2: Contato
        JPanel pnlContato = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlContato.setBorder(BorderFactory.createTitledBorder("Contato"));
        pnlContato.add(new JLabel("Telefone:"));
        pnlContato.add(txtTelefone);
        pnlContato.add(new JLabel("Email:"));
        pnlContato.add(txtEmail);
        pnlContato.add(chkZapAtivo);
        pnlDadosPrincipal.add(pnlContato);

        // Sub-Painel 3: Endereço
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

        // LÓGICA DO CPF/CNPJ (A mais complexa)
        txtCpfCnpjAcesso.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusLost(java.awt.event.FocusEvent evt) {
                formatarCpfCnpjAoPerderFoco();
            }
        });

        // LIGANDO OS BOTÕES DE CRUD AO MEDIATOR
        btnBuscar.addActionListener(this::buscarCliente);
        btnIncluir.addActionListener(this::incluirCliente);
        btnAlterar.addActionListener(this::alterarCliente);
        btnExcluir.addActionListener(this::excluirCliente);
    }

    // --- LÓGICA DO CPF/CNPJ ---

    private String apenasNumeros(String texto) {
        if (texto == null) return "";
        return texto.replaceAll("[^0-9]", ""); // Remove tudo que não for número
    }

    // Método que implementa a regra de formatação exigida
    private void formatarCpfCnpjAoPerderFoco() {
        // 1. Obtém o texto do campo
        String texto = (String) txtCpfCnpjAcesso.getText(); // Usamos getText() para ter a string com ou sem máscara
        String numeros = apenasNumeros(texto);

        if (numeros.isEmpty()) {
            return; // Não faz nada se o campo estiver vazio
        }

        int tamanho = numeros.length();
        String mascara = null;

        if (tamanho == 11) {
            // CPF: XXX.XXX.XXX-XX
            mascara = "###.###.###-##";
        } else if (tamanho == 14) {
            // CNPJ: XX.XXX.XXX/XXXX-XX
            mascara = "##.###.###/####-##";
        }

        try {
            if (mascara != null) {
                // É CPF ou CNPJ (aplica a máscara)
                MaskFormatter formatter = new MaskFormatter(mascara);
                formatter.setValueContainsLiteralCharacters(false); // Diz que o valor que vamos setar é SÓ números

                // 2. Aplica o novo formatador via Factory
                javax.swing.text.DefaultFormatterFactory factory =
                        new javax.swing.text.DefaultFormatterFactory(formatter);
                txtCpfCnpjAcesso.setFormatterFactory(factory);

                // 3. Força o campo a aceitar a nova máscara
                // É necessário setar o texto PURO (só números) para que o formatador o converta
                txtCpfCnpjAcesso.setText(numeros);

            } else {
                // Não é CPF nem CNPJ (remove a máscara)

                // 1. Reseta o formatador para um padrão de texto livre (ou número)
                // Usar um DefaultFormatterFactory sem argumentos reseta o campo.
                txtCpfCnpjAcesso.setFormatterFactory(null);

                // 2. Garante que o texto seja exibido como digitado (sem formatação)
                txtCpfCnpjAcesso.setText(numeros);

                JOptionPane.showMessageDialog(this,
                        "Número de dígitos inválido. Digite 11 (CPF) ou 14 (CNPJ).",
                        "Aviso de Formatação", JOptionPane.WARNING_MESSAGE);
            }

            // Força a revalidação da interface gráfica (ajuda a evitar o problema do "clicar duas vezes")
            txtCpfCnpjAcesso.revalidate();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro interno na formatação: " + e.getMessage());
        }
    }


    // --- LÓGICA DE DADOS E CRUD ---

    private void limparCampos() {
        // Limpar o campo de acesso
        txtCpfCnpjAcesso.setValue(null);

        // Limpar campos de dados
        txtNome.setText("");
        txtTelefone.setText("");
        txtEmail.setText("");
        chkZapAtivo.setSelected(false);
        txtRua.setText("");
        txtNumero.setText("");
        txtComplemento.setText("");

        clienteEmEdicao = null;

        // Configura o estado para NOVO
        txtCpfCnpjAcesso.setEditable(true);
        btnIncluir.setEnabled(true);
        btnAlterar.setEnabled(false);
        btnExcluir.setEnabled(false);
    }

    // 2. Coleta dados da tela e cria a entidade Cliente (para inclusão)
    private Cliente obterClienteDaTela(boolean ehAlteracao) {
        // O CPF/CNPJ é sempre o valor formatado, precisamos limpá-lo
        String cpfCnpjLimpo = apenasNumeros(txtCpfCnpjAcesso.getText());

        Contato contato = new Contato(
                txtEmail.getText(),
                txtTelefone.getText(),
                chkZapAtivo.isSelected()
                // Se você tiver Endereco, ele deveria ser criado aqui também
        );

        if (ehAlteracao && clienteEmEdicao != null) {
            // No modo alteração, o ID e data de cadastro não mudam.
            clienteEmEdicao.setNome(txtNome.getText());
            clienteEmEdicao.setContato(contato);
            // ... setar campos de endereço aqui se Endereco for parte do Cliente ...
            return clienteEmEdicao;
        } else {
            // No modo inclusão, criamos um novo
            // Assumimos que o construtor é Cliente(String cpfCnpj, String nome, Contato contato, LocalDate dataCadastro)
            return new Cliente(
                    cpfCnpjLimpo,
                    txtNome.getText(),
                    contato,
                    LocalDate.now() // Data de cadastro é a data atual
                    // ... adicionar Endereco se necessário ...
            );
        }
    }

    private void preencherCampos(Cliente cliente) {
        this.clienteEmEdicao = cliente;

        // Preenche o campo de Acesso (com o formato limpo, para que o FocusListener formate)
        txtCpfCnpjAcesso.setText(cliente.getCpfCnpj());
        formatarCpfCnpjAoPerderFoco(); // Força a formatação
        txtCpfCnpjAcesso.setEditable(false); // ID não pode ser alterado

        // Preenche os Dados
        txtNome.setText(cliente.getNome());

        // Preenche o Contato
        if (cliente.getContato() != null) {
            txtTelefone.setText(cliente.getContato().getCelular());
            txtEmail.setText(cliente.getContato().getEmail());
            chkZapAtivo.setSelected(cliente.getContato().isEhZap());
        } else {
            // Lógica para se o Contato for nulo (limpa os campos de contato)
            txtTelefone.setText("");
            txtEmail.setText("");
            chkZapAtivo.setSelected(false);
        }

        // Preenche o Endereço (se houver a entidade Endereco)
        // txtRua.setText(cliente.getEndereco().getRua());
        // ...

        // Configura o estado para EDIÇÃO
        btnIncluir.setEnabled(false);
        btnAlterar.setEnabled(true);
        btnExcluir.setEnabled(true);
    }

    private void buscarCliente(ActionEvent e) {
        String cpfCnpjLimpo = apenasNumeros(txtCpfCnpjAcesso.getText());

        limparCampos();
        txtCpfCnpjAcesso.setText(cpfCnpjLimpo); // Mantém o valor digitado

        Cliente cliente = mediator.buscar(cpfCnpjLimpo);

        if (cliente != null) {
            preencherCampos(cliente);
            JOptionPane.showMessageDialog(this, "Cliente encontrado. Modo Alteração/Exclusão.");
        } else {
            JOptionPane.showMessageDialog(this, "Cliente não encontrado. Use 'Novo' para incluir.");
            txtCpfCnpjAcesso.setEditable(true); // Se não achou, permite que o usuário use esse CPF/CNPJ na inclusão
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

    // Processa o Resultado (Mesma lógica do EquipamentoFrame)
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

    // Exibe os erros (Mesma lógica do EquipamentoFrame)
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