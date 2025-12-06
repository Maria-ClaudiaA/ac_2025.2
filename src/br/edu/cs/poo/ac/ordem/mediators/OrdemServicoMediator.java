package br.edu.cs.poo.ac.ordem.mediators;

import br.edu.cs.poo.ac.excecoes.ExcecaoNegocio;
import br.edu.cs.poo.ac.excecoes.ExcecaoObjetoJaExistente;
import br.edu.cs.poo.ac.excecoes.ExcecaoObjetoNaoExistente;
import br.edu.cs.poo.ac.ordem.daos.DAORegistro;
import br.edu.cs.poo.ac.ordem.entidades.*;
import br.edu.cs.poo.ac.utils.ListaString;
import br.edu.cesarschool.next.oo.persistenciaobjetos.CadastroObjetos;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class OrdemServicoMediator {
    private static OrdemServicoMediator instancia;
    private DAORegistro<OrdemServico> daoOrdem;
    private CadastroObjetos cadCliente;
    private CadastroObjetos cadNotebook;
    private CadastroObjetos cadDesktop;

    private OrdemServicoMediator() {
        daoOrdem = new DAORegistro<>(OrdemServico.class);
        cadCliente = new CadastroObjetos(Cliente.class);
        cadNotebook = new CadastroObjetos(Notebook.class);
        cadDesktop = new CadastroObjetos(Desktop.class);
    }

    public static OrdemServicoMediator getInstancia() {
        if (instancia == null) {
            instancia = new OrdemServicoMediator();
        }
        return instancia;
    }

    public void incluir(DadosOrdemServico dados) throws ExcecaoNegocio {
        ListaString erros = new ListaString();

        if (dados == null) {
            erros.adicionar("Dados básicos da ordem de serviço não informados");
            throw new ExcecaoNegocio(new ResultadoMediator(false, false, erros));
        }

        // Validações básicas
        PrecoBase precoBase = null;
        if (dados.getCodigoPrecoBase() <= 0) {
            erros.adicionar("Código do preço base inválido");
        } else {
            precoBase = PrecoBase.getPrecoBase(dados.getCodigoPrecoBase());
            if (precoBase == null) {
                erros.adicionar("Código do preço base inválido");
            }
        }

        String vendedor = dados.getVendedor();
        if (vendedor == null || vendedor.trim().isEmpty()) {
            erros.adicionar("Vendedor não informado");
        }

        String cpfCnpj = dados.getCpfCnpjCliente();
        if (cpfCnpj == null || cpfCnpj.trim().isEmpty()) {
            erros.adicionar("CPF/CNPJ do cliente não informado");
        }

        String idEquipamento = dados.getIdEquipamento();
        if (idEquipamento == null || idEquipamento.trim().isEmpty()) {
            erros.adicionar("Id do equipamento não informado");
        }

        if (erros.tamanho() > 0) {
            throw new ExcecaoNegocio(new ResultadoMediator(false, false, erros));
        }

        // Buscar cliente
        Cliente cliente = (Cliente) cadCliente.buscar(cpfCnpj);
        if (cliente == null) {
            erros.adicionar("CPF/CNPJ do cliente não encontrado");
        }

        // Buscar equipamento
        Equipamento equipamento = null;
        if (idEquipamento.startsWith("NO")) {
            equipamento = (Notebook) cadNotebook.buscar(idEquipamento);
        } else if (idEquipamento.startsWith("DE")) {
            equipamento = (Desktop) cadDesktop.buscar(idEquipamento);
        }
        if (equipamento == null) {
            erros.adicionar("Id do equipamento não encontrado");
        }

        if (erros.tamanho() > 0) {
            throw new ExcecaoNegocio(new ResultadoMediator(false, false, erros));
        }

        // Validação regra de negócio: REVISAO só para CNPJ
        if (precoBase == PrecoBase.REVISAO && cpfCnpj.length() == 11) {
            erros.adicionar("Prazo e valor não podem ser avaliados pois o preço base é incompatível com cliente pessoa física");
            throw new ExcecaoNegocio(new ResultadoMediator(false, false, erros));
        }

        // Calcular valor e prazo
        double valor = calcularValor(precoBase, cliente, equipamento);
        int prazo = calcularPrazo(precoBase, equipamento);

        // Criar ordem
        OrdemServico ordem = new OrdemServico(cliente, precoBase, equipamento,
                LocalDateTime.now(), prazo, valor);
        ordem.setVendedor(vendedor);
        ordem.setStatus(StatusOrdem.ABERTA);

        try {
            daoOrdem.incluir(ordem);
        } catch (ExcecaoObjetoJaExistente e) {
            erros.adicionar("Ordem de serviço já existe");
            throw new ExcecaoNegocio(new ResultadoMediator(false, false, erros));
        }
    }

    public void cancelar(String numeroOrdem, String motivo, LocalDateTime dataHoraCancelamento)
            throws ExcecaoNegocio {
        ListaString erros = new ListaString();

        if (motivo == null || motivo.trim().isEmpty()) {
            erros.adicionar("Motivo deve ser informado");
        }

        if (dataHoraCancelamento == null) {
            erros.adicionar("Data/hora cancelamento deve ser informada");
        } else if (dataHoraCancelamento.isAfter(LocalDateTime.now())) {
            erros.adicionar("Data/hora cancelamento deve ser menor do que a data hora atual");
        }

        if (numeroOrdem == null || numeroOrdem.trim().isEmpty()) {
            erros.adicionar("Número de ordem deve ser informado");
        }

        if (erros.tamanho() > 0) {
            throw new ExcecaoNegocio(new ResultadoMediator(false, false, erros));
        }

        OrdemServico ordem = daoOrdem.buscar(numeroOrdem);
        if (ordem == null) {
            erros.adicionar("Número de ordem não encontrado");
            throw new ExcecaoNegocio(new ResultadoMediator(false, false, erros));
        }

        if (ordem.getStatus() == StatusOrdem.CANCELADA) {
            erros.adicionar("Ordem já foi cancelada");
            throw new ExcecaoNegocio(new ResultadoMediator(false, false, erros));
        }

        if (ordem.getStatus() == StatusOrdem.FECHADA) {
            erros.adicionar("Ordem já foi fechada");
            throw new ExcecaoNegocio(new ResultadoMediator(false, false, erros));
        }

        // Verificar se passou mais de 2 dias
        long diasPassados = ChronoUnit.DAYS.between(ordem.getDataHoraAbertura(), LocalDateTime.now());
        if (diasPassados > 2) {
            erros.adicionar("Ordem aberta há mais de dois dias não pode ser cancelada");
            throw new ExcecaoNegocio(new ResultadoMediator(false, false, erros));
        }

        ordem.setStatus(StatusOrdem.CANCELADA);
        ordem.setMotivoCancelamento(motivo);
        ordem.setDataHoraCancelamento(dataHoraCancelamento);

        try {
            daoOrdem.alterar(ordem);
        } catch (ExcecaoObjetoNaoExistente e) {
            erros.adicionar("Erro ao alterar ordem");
            throw new ExcecaoNegocio(new ResultadoMediator(false, false, erros));
        }
    }

    public void fechar(FechamentoOrdemServico fechamento) throws ExcecaoNegocio {
        ListaString erros = new ListaString();

        if (fechamento == null) {
            erros.adicionar("Dados do fechamento de ordem não informados");
            throw new ExcecaoNegocio(new ResultadoMediator(false, false, erros));
        }

        String relatorio = fechamento.getRelatorioFinal();
        if (relatorio == null || relatorio.trim().isEmpty()) {
            erros.adicionar("Relatório final não informado");
        }

        LocalDate dataFechamento = fechamento.getDataFechamento();
        if (dataFechamento == null) {
            erros.adicionar("Data de fechamento não informada");
        } else if (dataFechamento.isAfter(LocalDate.now())) {
            erros.adicionar("Data de fechamento maior que a data atual");
        }

        String numeroOrdem = fechamento.getNumeroOrdemServico();
        if (numeroOrdem == null || numeroOrdem.trim().isEmpty()) {
            erros.adicionar("Número de ordem não informado");
        }

        if (erros.tamanho() > 0) {
            throw new ExcecaoNegocio(new ResultadoMediator(false, false, erros));
        }

        OrdemServico ordem = daoOrdem.buscar(numeroOrdem);
        if (ordem == null) {
            erros.adicionar("Número de ordem não encontrado");
            throw new ExcecaoNegocio(new ResultadoMediator(false, false, erros));
        }

        if (ordem.getStatus() == StatusOrdem.CANCELADA) {
            erros.adicionar("Ordem já foi cancelada");
            throw new ExcecaoNegocio(new ResultadoMediator(false, false, erros));
        }

        if (ordem.getStatus() == StatusOrdem.FECHADA) {
            erros.adicionar("Ordem já foi fechada");
            throw new ExcecaoNegocio(new ResultadoMediator(false, false, erros));
        }

        ordem.setStatus(StatusOrdem.FECHADA);
        ordem.setDadosFechamento(fechamento);

        try {
            daoOrdem.alterar(ordem);
        } catch (ExcecaoObjetoNaoExistente e) {
            erros.adicionar("Erro ao alterar ordem");
            throw new ExcecaoNegocio(new ResultadoMediator(false, false, erros));
        }
    }

    public OrdemServico buscar(String numeroOrdem) {
        return daoOrdem.buscar(numeroOrdem);
    }

    private double calcularValor(PrecoBase precoBase, Cliente cliente, Equipamento equipamento) {
        double valorBase = 0;

        boolean ehCnpj = cliente.isCnpj();
        boolean ehNovo = equipamento.isEhNovo();
        boolean ehNotebook = equipamento instanceof Notebook;

        switch (precoBase) {
            case MANUTENCAO_NORMAL:
                valorBase = ehCnpj ? 240.00 : 180.00;
                break;
            case MANUTENCAO_EMERGENCIAL:
                // Para emergencial, o valor já está correto sem acréscimo de notebook
                valorBase = ehCnpj ? 340.00 : 280.00;
                break;
            case REVISAO:
                valorBase = 270.00; // Só CNPJ
                break;
            case LIMPEZA:
                valorBase = ehCnpj ? 250.00 : 210.00;
                break;
        }

        // Acréscimo de 10% se equipamento novo
        if (ehNovo) {
            valorBase *= 1.10;
        }

        // Acréscimo de 20 se for notebook, EXCETO para MANUTENCAO_EMERGENCIAL
        if (ehNotebook && precoBase != PrecoBase.MANUTENCAO_EMERGENCIAL) {
            valorBase += 20.00;
        }

        return valorBase;
    }

    private int calcularPrazo(PrecoBase precoBase, Equipamento equipamento) {
        int prazo = 6; // Padrão

        boolean ehNotebook = equipamento instanceof Notebook;

        if (precoBase == PrecoBase.MANUTENCAO_EMERGENCIAL) {
            prazo = 3;
            // Se for notebook, acrescenta 1 dia
            if (ehNotebook) {
                prazo = 4;
            }
        }

        return prazo;
    }
}