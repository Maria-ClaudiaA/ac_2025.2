package br.edu.cs.poo.ac.ordem.mediators;

public class DadosEquipamento {
    private String serial;
    private String descricao;
    private boolean ehNovo;
    private double valorEstimado;
    // Novos campos
    private String idTipo;
    private boolean propEspec;

    // CONSTRUTOR 1: ORIGINAL (4 argumentos) - EXCLUSIVO PARA O TESTE
    public DadosEquipamento(String serial, String descricao,
                            boolean ehNovo, double valorEstimado) {
        this.serial = serial;
        this.descricao = descricao;
        this.ehNovo = ehNovo;
        this.valorEstimado = valorEstimado;
        // Os campos idTipo e propEspec ficam com valores default (null/false)
    }

    // CONSTRUTOR 2: COMPLETO (6 argumentos) - PARA USO DA TELA
    public DadosEquipamento(String serial, String descricao,
                            boolean ehNovo, double valorEstimado,
                            String idTipo, boolean propEspec) {
        // Chama o construtor original (opcional, mas limpa)
        this(serial, descricao, ehNovo, valorEstimado);
        this.idTipo = idTipo;
        this.propEspec = propEspec;
    }

    // Getters devem ser PUBLICOS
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
    // Getters dos campos novos (usados pelo EquipamentoMediator)
    public String getIdTipo() {
        return idTipo;
    }
    public boolean isPropEspec() {
        return propEspec;
    }
}