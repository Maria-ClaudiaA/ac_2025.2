package br.edu.cs.poo.ac.ordem.entidades;

public enum Dificuldade {
    NORMAL(1,"Normal"),
    DIFICIL(2,"Difícil");

    private final int codigo;
    private final String descricao;

    private Dificuldade(int codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public static Dificuldade getDificuldade(int codigo) {
        for (Dificuldade dificuldade : values()) {
            if (dificuldade.getCodigo() == codigo) {
                return dificuldade;
            }
        }
        return null;
    }
}
