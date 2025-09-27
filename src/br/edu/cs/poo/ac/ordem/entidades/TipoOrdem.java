package br.edu.cs.poo.ac.ordem.entidades;

public enum TipoOrdem {
    MANUTENCAO(1,"Manutenção"),
    CONFIGURACAO(2, "Configuração"),
    UPGRADE(3, "Upgrade");

    private final int codigo;
    private final String descricao;

    private TipoOrdem(int codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;

    }

    public int getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public static TipoOrdem getTipoOrdem(int codigo) {
        for (TipoOrdem tipoOrdem : TipoOrdem.values()) {
            if (tipoOrdem.getCodigo() == codigo) {
                return tipoOrdem;
            }
        }
        return null;
    }
}
