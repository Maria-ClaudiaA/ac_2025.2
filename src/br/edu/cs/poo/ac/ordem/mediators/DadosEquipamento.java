package br.edu.cs.poo.ac.ordem.mediators;

public class DadosEquipamento {
    private String serial;
    private String descricao;
    private boolean ehNovo;
    private double valorEstimado;
    private String idTipo;
    private boolean propEspec;

    public DadosEquipamento(String serial, String descricao,
                            boolean ehNovo, double valorEstimado) {
        this.serial = serial;
        this.descricao = descricao;
        this.ehNovo = ehNovo;
        this.valorEstimado = valorEstimado;
    }

    public DadosEquipamento(String serial, String descricao,
                            boolean ehNovo, double valorEstimado,
                            String idTipo, boolean propEspec) {
        this(serial, descricao, ehNovo, valorEstimado);
        this.idTipo = idTipo;
        this.propEspec = propEspec;
    }

    public String getSerial() {
        return serial;
    }
    public String getDescricao() {
        return descricao;
    }
    public boolean isEhNovo() {
        return ehNovo;
    }
    public double getValorEstimado() {
        return valorEstimado;
    }

    public String getIdTipo() {
        return idTipo;
    }
    public boolean isPropEspec() {
        return propEspec;
    }
}