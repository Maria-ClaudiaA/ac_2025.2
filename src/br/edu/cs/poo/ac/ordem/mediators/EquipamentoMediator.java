package br.edu.cs.poo.ac.ordem.mediators;

import br.edu.cs.poo.ac.ordem.daos.DesktopDAO;
import br.edu.cs.poo.ac.ordem.daos.NotebookDAO;
import br.edu.cs.poo.ac.ordem.entidades.Desktop;
import br.edu.cs.poo.ac.ordem.entidades.Notebook;
import br.edu.cs.poo.ac.utils.ListaString;
import br.edu.cs.poo.ac.utils.StringUtils;

public class EquipamentoMediator {

    private static EquipamentoMediator INSTANCIA;
    private DesktopDAO desktopDAO;
    private NotebookDAO notebookDAO;

    private EquipamentoMediator() {
        this.desktopDAO = new DesktopDAO();
        this.notebookDAO = new NotebookDAO();
    }

    public static EquipamentoMediator getInstancia() {
        if (INSTANCIA == null) {
            INSTANCIA = new EquipamentoMediator();
        }
        return INSTANCIA;
    }

    // Validação para DadosEquipamento
    public ResultadoMediator validar(DadosEquipamento dados) {
        ListaString erros = new ListaString();

        if (dados == null) {
            erros.adicionar("Dados básicos do equipamento não informados");
            return new ResultadoMediator(false, false, erros);
        }

        String serial = dados.getSerial();
        String descricao = dados.getDescricao();
        double valorEstimado = dados.getValorEstimado();

        if (StringUtils.estaVazia(descricao)) {
            erros.adicionar("Descrição não informada");
        } else if (descricao.trim().length() < 10) {
            erros.adicionar("Descrição tem menos de 10 caracteres");
        } else if (descricao.length() > 150) {
            erros.adicionar("Descrição tem mais de 150 caracteres");
        }

        if (StringUtils.estaVazia(serial)) {
            erros.adicionar("Serial não informado");
        }

        if (valorEstimado <= 0) {
            erros.adicionar("Valor estimado menor ou igual a zero");
        }

        boolean validado = erros.tamanho() == 0;
        return new ResultadoMediator(validado, false, erros);
    }

    public ResultadoMediator validarDesktop(Desktop desk) {
        ListaString erros = new ListaString();

        if (desk == null) {
            erros.adicionar("Desktop não informado");
            return new ResultadoMediator(false, false, erros);
        }

        String serial = desk.getSerial();
        String descricao = desk.getDescricao();
        double valorEstimado = desk.getValorEstimado();

        if (StringUtils.estaVazia(descricao)) {
            erros.adicionar("Descrição não informada");
        } else if (descricao.trim().length() < 10) {
            erros.adicionar("Descrição tem menos de 10 caracteres");
        } else if (descricao.length() > 150) {
            erros.adicionar("Descrição tem mais de 150 caracteres");
        }

        if (StringUtils.estaVazia(serial)) {
            erros.adicionar("Serial não informado");
        }

        if (valorEstimado <= 0) {
            erros.adicionar("Valor estimado menor ou igual a zero");
        }

        boolean validado = erros.tamanho() == 0;
        return new ResultadoMediator(validado, false, erros);
    }

    public ResultadoMediator validarNotebook(Notebook note) {
        ListaString erros = new ListaString();

        if (note == null) {
            erros.adicionar("Notebook não informado");
            return new ResultadoMediator(false, false, erros);
        }

        String serial = note.getSerial();
        String descricao = note.getDescricao();
        double valorEstimado = note.getValorEstimado();

        if (StringUtils.estaVazia(descricao)) {
            erros.adicionar("Descrição não informada");
        } else if (descricao.trim().length() < 10) {
            erros.adicionar("Descrição tem menos de 10 caracteres");
        } else if (descricao.length() > 150) {
            erros.adicionar("Descrição tem mais de 150 caracteres");
        }

        if (StringUtils.estaVazia(serial)) {
            erros.adicionar("Serial não informado");
        }

        if (valorEstimado <= 0) {
            erros.adicionar("Valor estimado menor ou igual a zero");
        }

        boolean validado = erros.tamanho() == 0;
        return new ResultadoMediator(validado, false, erros);
    }

    public ResultadoMediator incluirDesktop(Desktop desk) {
        ResultadoMediator resultado = validarDesktop(desk);
        if (!resultado.isValidado()) {
            return resultado;
        }

        String id = desk.getIdTipo() + desk.getSerial();
        Desktop existente = desktopDAO.buscarPorIdTipoSerial(id);

        if (existente != null) {
            ListaString erros = new ListaString();
            erros.adicionar("Serial do desktop já existente");
            return new ResultadoMediator(true, false, erros);
        }

        desktopDAO.incluir(desk);
        return new ResultadoMediator(true, true, new ListaString());
    }

    public ResultadoMediator alterarDesktop(Desktop desk) {
        ResultadoMediator resultado = validarDesktop(desk);
        if (!resultado.isValidado()) {
            return resultado;
        }

        String id = desk.getIdTipo() + desk.getSerial();
        Desktop existente = desktopDAO.buscarPorIdTipoSerial(id);

        if (existente == null) {
            ListaString erros = new ListaString();
            erros.adicionar("Serial do desktop não existente");
            return new ResultadoMediator(true, false, erros);
        }

        desktopDAO.alterar(desk);
        return new ResultadoMediator(true, true, new ListaString());
    }

    public ResultadoMediator incluirNotebook(Notebook note) {
        ResultadoMediator resultado = validarNotebook(note);
        if (!resultado.isValidado()) {
            return resultado;
        }

        String id = note.getIdTipo() + note.getSerial();
        Notebook existente = notebookDAO.buscarPorIdTipoSerial(id);

        if (existente != null) {
            ListaString erros = new ListaString();
            erros.adicionar("Serial do notebook já existente");
            return new ResultadoMediator(true, false, erros);
        }

        notebookDAO.incluir(note);
        return new ResultadoMediator(true, true, new ListaString());
    }

    public ResultadoMediator alterarNotebook(Notebook note) {
        ResultadoMediator resultado = validarNotebook(note);
        if (!resultado.isValidado()) {
            return resultado;
        }

        String id = note.getIdTipo() + note.getSerial();
        Notebook existente = notebookDAO.buscarPorIdTipoSerial(id);

        if (existente == null) {
            ListaString erros = new ListaString();
            erros.adicionar("Serial do notebook não existente");
            return new ResultadoMediator(true, false, erros);
        }

        notebookDAO.alterar(note);
        return new ResultadoMediator(true, true, new ListaString());
    }

    public ResultadoMediator excluirNotebook(String idTipoSerial) {
        ListaString erros = new ListaString();

        if (StringUtils.estaVazia(idTipoSerial)) {
            erros.adicionar("Id do tipo + serial do notebook não informado");
            return new ResultadoMediator(false, false, erros);
        }

        Notebook existente = notebookDAO.buscarPorIdTipoSerial(idTipoSerial);
        if (existente == null) {
            erros.adicionar("Serial do notebook não existente");
            return new ResultadoMediator(true, false, erros);
        }

        notebookDAO.excluir(idTipoSerial);
        return new ResultadoMediator(true, true, new ListaString());
    }

    public ResultadoMediator excluirDesktop(String idTipoSerial) {
        ListaString erros = new ListaString();

        if (StringUtils.estaVazia(idTipoSerial)) {
            erros.adicionar("Id do tipo + serial do desktop não informado");
            return new ResultadoMediator(false, false, erros);
        }

        Desktop existente = desktopDAO.buscarPorIdTipoSerial(idTipoSerial);
        if (existente == null) {
            erros.adicionar("Serial do desktop não existente");
            return new ResultadoMediator(true, false, erros);
        }

        desktopDAO.excluir(idTipoSerial);
        return new ResultadoMediator(true, true, new ListaString());
    }

    public Notebook buscarNotebook(String idTipoSerial) {
        if (StringUtils.estaVazia(idTipoSerial)) {
            return null;
        }
        return notebookDAO.buscarPorIdTipoSerial(idTipoSerial);
    }

    public Desktop buscarDesktop(String idTipoSerial) {
        if (StringUtils.estaVazia(idTipoSerial)) {
            return null;
        }
        return desktopDAO.buscarPorIdTipoSerial(idTipoSerial);
    }

    // ... dentro da classe EquipamentoMediator ...

    public ResultadoMediator incluirEquipamento(DadosEquipamento dados) {
        ResultadoMediator resValidacao = validar(dados);
        if (!resValidacao.isValidado()) {
            return resValidacao;
        }

        // 1. Tenta buscar para verificar se já existe (Inclusão não permite serial repetido)
        if ("DE".equals(dados.getIdTipo())) {
            Desktop existente = desktopDAO.buscarPorIdTipoSerial(dados.getIdTipo() + dados.getSerial());
            if (existente != null) {
                ListaString erros = new ListaString();
                erros.adicionar("Serial de desktop já existente");
                return new ResultadoMediator(true, false, erros);
            }

            // 2. CRIAÇÃO DA ENTIDADE CORRETA (DESKTOP)
            Desktop novoDesktop = new Desktop(
                    dados.getSerial(),
                    dados.getDescricao(),
                    dados.isEhNovo(),
                    dados.getValorEstimado(),
                    dados.isPropEspec() // Aqui é o ehServidor
            );
            desktopDAO.incluir(novoDesktop);

        } else if ("NO".equals(dados.getIdTipo())) {
            Notebook existente = notebookDAO.buscarPorIdTipoSerial(dados.getIdTipo() + dados.getSerial());
            if (existente != null) {
                ListaString erros = new ListaString();
                erros.adicionar("Serial de notebook já existente");
                return new ResultadoMediator(true, false, erros);
            }

            // 2. CRIAÇÃO DA ENTIDADE CORRETA (NOTEBOOK)
            Notebook novoNotebook = new Notebook(
                    dados.getSerial(),
                    dados.getDescricao(),
                    dados.isEhNovo(),
                    dados.getValorEstimado(),
                    dados.isPropEspec() // Aqui é o carregaDadosSensiveis
            );
            notebookDAO.incluir(novoNotebook);
        }

        // 3. Retorno de sucesso
        return new ResultadoMediator(true, true, new ListaString());
    }

    // ... dentro da classe EquipamentoMediator ...

    public ResultadoMediator alterarEquipamento(DadosEquipamento dados) {
        ResultadoMediator resValidacao = validar(dados);
        if (!resValidacao.isValidado()) {
            return resValidacao;
        }

        String idTipoSerial = dados.getIdTipo() + dados.getSerial();
        boolean operacaoRealizada = false;

        if ("DE".equals(dados.getIdTipo())) {
            Desktop existente = desktopDAO.buscarPorIdTipoSerial(idTipoSerial);
            if (existente == null) {
                ListaString erros = new ListaString();
                erros.adicionar("Serial de desktop não existente");
                return new ResultadoMediator(true, false, erros);
            }

            // 2. ATUALIZAÇÃO DOS ATRIBUTOS
            existente.setDescricao(dados.getDescricao());
            existente.setEhNovo(dados.isEhNovo());
            existente.setValorEstimado(dados.getValorEstimado());
            existente.setEhServidor(dados.isPropEspec()); // Atualiza a propriedade específica

            operacaoRealizada = desktopDAO.alterar(existente);

        } else if ("NO".equals(dados.getIdTipo())) {
            Notebook existente = notebookDAO.buscarPorIdTipoSerial(idTipoSerial);
            if (existente == null) {
                ListaString erros = new ListaString();
                erros.adicionar("Serial de notebook não existente");
                return new ResultadoMediator(true, false, erros);
            }

            // 2. ATUALIZAÇÃO DOS ATRIBUTOS
            existente.setDescricao(dados.getDescricao());
            existente.setEhNovo(dados.isEhNovo());
            existente.setValorEstimado(dados.getValorEstimado());
            existente.setCarregaDadosSensiveis(dados.isPropEspec()); // Atualiza a propriedade específica

            operacaoRealizada = notebookDAO.alterar(existente);
        }

        // 3. Retorno
        return new ResultadoMediator(true, operacaoRealizada, new ListaString());
    }
}