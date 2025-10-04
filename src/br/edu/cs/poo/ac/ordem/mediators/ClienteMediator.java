package br.edu.cs.poo.ac.ordem.mediators;

import java.time.LocalDate;
import br.edu.cs.poo.ac.ordem.entidades.Cliente;
import br.edu.cs.poo.ac.ordem.entidades.Contato;
import br.edu.cs.poo.ac.ordem.daos.ClienteDAO;
import br.edu.cs.poo.ac.utils.StringUtils;
import br.edu.cs.poo.ac.utils.ValidadorCPFCNPJ;
import br.edu.cs.poo.ac.utils.ResultadoValidacaoCPFCNPJ;
import br.edu.cs.poo.ac.utils.ListaString;

public class ClienteMediator {

    private static ClienteMediator instancia;
    private ClienteDAO clienteDAO;

    private ClienteMediator() {
        this.clienteDAO = new ClienteDAO();
    }

    public static ClienteMediator getInstancia() {
        if (instancia == null) {
            instancia = new ClienteMediator();
        }
        return instancia;
    }

    public ResultadoMediator validar(Cliente cliente) {
        ListaString erros = new ListaString();

        if (cliente == null) {
            erros.adicionar("Cliente não informado");
            return new ResultadoMediator(false, false, erros);
        }

        // 1. Validação de CPF/CNPJ
        String cpfCnpj = cliente.getCpfCnpj();
        if (StringUtils.estaVazia(cpfCnpj)) {
            erros.adicionar("CPF/CNPJ não informado");
        } else {
            ResultadoValidacaoCPFCNPJ resultadoCpfCnpj = ValidadorCPFCNPJ.validarCPFCNPJ(cpfCnpj);

            if (resultadoCpfCnpj.getErroValidacao() != null) {
                String mensagemErro = resultadoCpfCnpj.getErroValidacao().getMensagem();
                erros.adicionar(mensagemErro);
            }
        }

        // 2. Validação de Nome
        if (StringUtils.estaVazia(cliente.getNome())) {
            erros.adicionar("Nome não informado");
        } else if (StringUtils.tamanhoExcedido(cliente.getNome(), 50)) {
            erros.adicionar("Nome tem mais de 50 caracteres");
        }

        // 3. Validação de Contato
        Contato contato = cliente.getContato();
        if (contato == null) {
            erros.adicionar("Contato não informado");
        }

        // 4. Validação de Data de Cadastro
        LocalDate dataCadastro = cliente.getDataCadastro();
        if (dataCadastro == null) {
            erros.adicionar("Data do cadastro não informada");
        } else if (dataCadastro.isAfter(LocalDate.now())) {
            erros.adicionar("Data do cadastro não pode ser posterior à data atual");
        }

        // 5. Validação detalhada de Contato (somente se não for null)
        if (contato != null) {
            String email = contato.getEmail();
            String celular = contato.getCelular();
            boolean ehZap = contato.isEhZap();

            boolean emailVazio = StringUtils.estaVazia(email);
            boolean celularVazio = StringUtils.estaVazia(celular);

            // Verifica se ambos estão vazios
            if (emailVazio && celularVazio) {
                erros.adicionar("Celular e e-mail não foram informados");
            } else {
                // Valida email se informado
                if (!emailVazio && !StringUtils.emailValido(email)) {
                    erros.adicionar("E-mail está em um formato inválido");
                }

                // Valida celular se informado
                if (!celularVazio && !StringUtils.telefoneValido(celular)) {
                    erros.adicionar("Celular está em um formato inválido");
                }

                // Verifica se zap está ativo mas celular não foi informado
                if (ehZap && celularVazio) {
                    erros.adicionar("Celular não informado e indicador de zap ativo");
                }
            }
        }

        return new ResultadoMediator(erros.tamanho() == 0, false, erros);
    }

    public ResultadoMediator incluir(Cliente cliente) {
        ResultadoMediator resultadoValidacao = validar(cliente);

        if (!resultadoValidacao.isValidado()) {
            return resultadoValidacao;
        }

        ListaString errosCrud = new ListaString();

        if (clienteDAO.buscar(cliente.getCpfCnpj()) != null) {
            errosCrud.adicionar("CPF/CNPJ já existente");
            return new ResultadoMediator(true, false, errosCrud);
        }

        try {
            clienteDAO.incluir(cliente);
            return new ResultadoMediator(true, true, new ListaString());
        } catch (Exception e) {
            errosCrud.adicionar("Erro ao incluir cliente no banco de dados: " + e.getMessage());
            return new ResultadoMediator(true, false, errosCrud);
        }
    }

    public ResultadoMediator alterar(Cliente cliente) {
        ResultadoMediator resultadoValidacao = validar(cliente);

        if (!resultadoValidacao.isValidado()) {
            return resultadoValidacao;
        }

        ListaString errosCrud = new ListaString();

        if (clienteDAO.buscar(cliente.getCpfCnpj()) == null) {
            errosCrud.adicionar("CPF/CNPJ inexistente");
            return new ResultadoMediator(true, false, errosCrud);
        }

        try {
            clienteDAO.alterar(cliente);
            return new ResultadoMediator(true, true, new ListaString());
        } catch (Exception e) {
            errosCrud.adicionar("Erro ao alterar cliente no banco de dados: " + e.getMessage());
            return new ResultadoMediator(true, false, errosCrud);
        }
    }

    public ResultadoMediator excluir(String cpfCnpj) {
        ListaString erros = new ListaString();

        if (StringUtils.estaVazia(cpfCnpj)) {
            erros.adicionar("CPF/CNPJ não informado");
            return new ResultadoMediator(false, false, erros);
        }

        if (clienteDAO.buscar(cpfCnpj) == null) {
            erros.adicionar("CPF/CNPJ inexistente");
            return new ResultadoMediator(true, false, erros);
        }

        try {
            clienteDAO.excluir(cpfCnpj);
            return new ResultadoMediator(true, true, new ListaString());
        } catch (Exception e) {
            erros.adicionar("Erro ao excluir cliente no banco de dados: " + e.getMessage());
            return new ResultadoMediator(true, false, erros);
        }
    }

    public Cliente buscar(String cpfCnpj) {
        if (StringUtils.estaVazia(cpfCnpj)) {
            return null;
        }
        return clienteDAO.buscar(cpfCnpj);
    }
}