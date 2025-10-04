package br.edu.cs.poo.ac.ordem.mediators;

import br.edu.cs.poo.ac.ordem.entidades.Cliente;
import br.edu.cs.poo.ac.ordem.entidades.Contato;
import br.edu.cs.poo.ac.ordem.daos.ClienteDAO;
import br.edu.cs.poo.ac.utils.StringUtils;
import br.edu.cs.poo.ac.utils.ValidadorCPFCNPJ;
import br.edu.cs.poo.ac.utils.ResultadoValidacaoCPFCNPJ;
import br.edu.cs.poo.ac.utils.ListaString;

public class ClienteMediator {

    // 1. Singleton
    private static ClienteMediator instancia;
    private ClienteDAO clienteDAO;

    private ClienteMediator() {
        // Inicializa a dependência do DAO (a ser preenchido por você)
        this.clienteDAO = new ClienteDAO();
    }

    public static ClienteMediator getInstancia() {
        if (instancia == null) {
            instancia = new ClienteMediator();
        }
        return instancia;
    }

    // --- Metodo de Validação (Reusado nos métodos CRUD) ---

    public ResultadoMediator validar(Cliente cliente) {
        ListaString erros = new ListaString();

        if (cliente == null) {
            erros.adicionar("Cliente não pode ser nulo.");
            // validado=false, operacaoRealizada=false
            return new ResultadoMediator(false, false, erros);
        }

        // 1. Validação de CPF/CNPJ
        String cpfCnpj = cliente.getCpfCnpj();
        if (StringUtils.estaVazia(cpfCnpj)) {
            erros.adicionar("CPF/CNPJ não pode ser vazio.");
        } else {
            ResultadoValidacaoCPFCNPJ resultadoCpfCnpj = ValidadorCPFCNPJ.validarCPFCNPJ(cpfCnpj);

            // Verifica se houve erro na validação de CPF/CNPJ
            if (resultadoCpfCnpj.getErroValidacao() != null) {
                String mensagemErro = resultadoCpfCnpj.getErroValidacao().getMensagem();
                erros.adicionar("Validação de CPF/CNPJ falhou: " + mensagemErro);
            }
        }

        // 2. Validação de Nome
        if (StringUtils.estaVazia(cliente.getNome())) {
            erros.adicionar("Nome não pode ser vazio.");
        } else if (StringUtils.tamanhoExcedido(cliente.getNome(), 100)) {
            erros.adicionar("Nome excede 100 caracteres.");
        }

        // 3. Validação de Contato (Email)
        Contato contato = cliente.getContato();
        // A checagem de Contato e Email depende da estrutura de Contato.java
        // Cliente.java tem Contato contato; Contato.java tem getEmail()
        if (contato == null || StringUtils.estaVazia(contato.getEmail())) {
            erros.adicionar("E-mail de Contato não pode ser nulo/vazio.");
        } else if (!StringUtils.emailValido(contato.getEmail())) {
            erros.adicionar("E-mail inválido.");
        }

        // Retorna o resultado. validado=true se a lista de erros estiver vazia.
        // operacaoRealizada é sempre false, pois é apenas um metodo de validação.
        return new ResultadoMediator(erros.tamanho() == 0, false, erros);
    }

    // --- Métodos CRUD ---

    public ResultadoMediator incluir(Cliente cliente) {
        // 1. Validação de regras de negócio
        ResultadoMediator resultadoValidacao = validar(cliente);

        if (!resultadoValidacao.isValidado()) {
            // Se a validação falhou, retorna o resultado já preenchido com erros.
            return resultadoValidacao;
        }

        // 2. Validação de regras de persistência (ex: duplicidade)
        ListaString errosCrud = new ListaString();

        // Assume que ClienteDAO.buscar(cpfCnpj) retorna Cliente ou null
        if (clienteDAO.buscar(cliente.getCpfCnpj()) != null) {
            errosCrud.adicionar("Cliente já cadastrado com este CPF/CNPJ.");
            // validado=true (regras de negócio ok), operacaoRealizada=false
            return new ResultadoMediator(true, false, errosCrud);
        }

        // 3. Tenta incluir no DAO
        try {
            // Assume que clienteDAO.incluir(cliente) não lança Exception ou retorna sucesso
            clienteDAO.incluir(cliente);
            // Sucesso: validado=true, operacaoRealizada=true, sem erros
            return new ResultadoMediator(true, true, null);
        } catch (Exception e) {
            // Em caso de erro do DAO (simulando uma exceção de persistência)
            errosCrud.adicionar("Erro ao incluir cliente no banco de dados: " + e.getMessage());
            return new ResultadoMediator(true, false, errosCrud);
        }
    }

    public ResultadoMediator alterar(Cliente cliente) {
        // 1. Validação de regras de negócio
        ResultadoMediator resultadoValidacao = validar(cliente);
        if (!resultadoValidacao.isValidado()) {
            return resultadoValidacao;
        }

        ListaString errosCrud = new ListaString();

        // 2. Validação de regras de persistência (ex: se o cliente existe)
        if (clienteDAO.buscar(cliente.getCpfCnpj()) == null) {
            errosCrud.adicionar("Cliente a ser alterado não encontrado.");
            return new ResultadoMediator(true, false, errosCrud);
        }

        // 3. Tenta alterar no DAO
        try {
            clienteDAO.alterar(cliente);
            return new ResultadoMediator(true, true, null);
        } catch (Exception e) {
            errosCrud.adicionar("Erro ao alterar cliente no banco de dados: " + e.getMessage());
            return new ResultadoMediator(true, false, errosCrud);
        }
    }

    public ResultadoMediator excluir(String cpfCnpj) {
        ListaString erros = new ListaString();

        // 1. Validação mínima
        if (StringUtils.estaVazia(cpfCnpj)) {
            erros.adicionar("CPF/CNPJ para exclusão não pode ser vazio.");
            // validado=false, operacao=false
            return new ResultadoMediator(false, false, erros);
        }

        // 2. Checa se existe para exclusão
        if (clienteDAO.buscar(cpfCnpj) == null) {
            erros.adicionar("Cliente a ser excluído não encontrado.");
            // validado=true (o CPF/CNPJ em si é ok), operacao=false
            return new ResultadoMediator(true, false, erros);
        }

        // 3. Tenta excluir no DAO
        try {
            clienteDAO.excluir(cpfCnpj);
            // Sucesso
            return new ResultadoMediator(true, true, null);
        } catch (Exception e) {
            erros.adicionar("Erro ao excluir cliente no banco de dados: " + e.getMessage());
            return new ResultadoMediator(true, false, erros);
        }
    }

    public Cliente buscar(String cpfCnpj) {
        if (StringUtils.estaVazia(cpfCnpj)) {
            return null;
        }
        // Assume que clienteDAO.buscar(cpfCnpj) existe e retorna Cliente ou null
        return clienteDAO.buscar(cpfCnpj);
    }
}