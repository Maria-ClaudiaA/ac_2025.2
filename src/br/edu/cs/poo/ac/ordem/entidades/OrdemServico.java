package br.edu.cs.poo.ac.ordem.entidades;

import br.edu.cs.poo.ac.utils.Registro;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class OrdemServico implements Registro {
    private Cliente cliente;
    private PrecoBase precoBase;
    private Notebook notebook;
    private Desktop desktop;
    private LocalDateTime dataHoraAbertura;
    private int prazoEmDias;
    private double valor;
    private StatusOrdem status;
    private String vendedor;
    private String motivoCancelamento;
    private LocalDateTime dataHoraCancelamento;
    private FechamentoOrdemServico dadosFechamento;

    public OrdemServico(Cliente cliente, PrecoBase precoBase, Equipamento equipamento,
                        LocalDateTime dataHoraAbertura, int prazoEmDias, double valor) {
        this.cliente = cliente;
        this.precoBase = precoBase;
        this.dataHoraAbertura = dataHoraAbertura;
        this.prazoEmDias = prazoEmDias;
        this.valor = valor;
        setEquipamento(equipamento);
    }

    // Getters e Setters
    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public PrecoBase getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(PrecoBase precoBase) {
        this.precoBase = precoBase;
    }

    public Notebook getNotebook() {
        return notebook;
    }

    public void setNotebook(Notebook notebook) {
        this.notebook = notebook;
    }

    public Desktop getDesktop() {
        return desktop;
    }

    public void setDesktop(Desktop desktop) {
        this.desktop = desktop;
    }

    public LocalDateTime getDataHoraAbertura() {
        return dataHoraAbertura;
    }

    public void setDataHoraAbertura(LocalDateTime dataHoraAbertura) {
        this.dataHoraAbertura = dataHoraAbertura;
    }

    public int getPrazoEmDias() {
        return prazoEmDias;
    }

    public void setPrazoEmDias(int prazoEmDias) {
        this.prazoEmDias = prazoEmDias;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public StatusOrdem getStatus() {
        return status;
    }

    public void setStatus(StatusOrdem status) {
        this.status = status;
    }

    public String getVendedor() {
        return vendedor;
    }

    public void setVendedor(String vendedor) {
        this.vendedor = vendedor;
    }

    public String getMotivoCancelamento() {
        return motivoCancelamento;
    }

    public void setMotivoCancelamento(String motivoCancelamento) {
        this.motivoCancelamento = motivoCancelamento;
    }

    public LocalDateTime getDataHoraCancelamento() {
        return dataHoraCancelamento;
    }

    public void setDataHoraCancelamento(LocalDateTime dataHoraCancelamento) {
        this.dataHoraCancelamento = dataHoraCancelamento;
    }

    public FechamentoOrdemServico getDadosFechamento() {
        return dadosFechamento;
    }

    public void setDadosFechamento(FechamentoOrdemServico dadosFechamento) {
        this.dadosFechamento = dadosFechamento;
    }

    public void setEquipamento(Equipamento equipamento) {
        if (equipamento instanceof Notebook) {
            this.notebook = (Notebook) equipamento;
            this.desktop = null;
        } else if (equipamento instanceof Desktop) {
            this.desktop = (Desktop) equipamento;
            this.notebook = null;
        }
    }

    public Equipamento getEquipamento() {
        if (notebook != null) {
            return notebook;
        } else if (desktop != null) {
            return desktop;
        }
        return null;
    }

    public LocalDate getDataEstimadaEntrega() {
        return this.dataHoraAbertura.toLocalDate().plusDays(this.prazoEmDias);
    }

    public String getNumero() {
        String idTipo = "";
        if (notebook != null) {
            idTipo = notebook.getIdTipo();
        } else if (desktop != null) {
            idTipo = desktop.getIdTipo();
        } else {
            idTipo = "XX";
        }

        DateTimeFormatter fullFormatter = DateTimeFormatter.ofPattern("yyyyMMddHHmm");
        String dataFormatada = this.dataHoraAbertura.format(fullFormatter);
        String cpfCnpj = this.cliente.getCpfCnpj();

        String ano = fullFormatter.format(this.dataHoraAbertura).substring(0, 4);

        if (this.cliente.isCnpj()) {
            return idTipo + dataFormatada + cpfCnpj;
        } else {
            DateTimeFormatter formatterCpf = DateTimeFormatter.ofPattern("MMddHHmm");
            String dataCpf = this.dataHoraAbertura.format(formatterCpf);

            return idTipo + ano + dataCpf + "000" + cpfCnpj;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        OrdemServico that = (OrdemServico) o;

        return Objects.equals(this.getNumero(), that.getNumero());
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.getNumero());
    }

    @Override
    public String getId() {
        return getNumero();
    }
}