package br.edu.cs.poo.ac.ordem.entidades;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.EqualsAndHashCode;

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Notebook extends Equipamento {
    private boolean carregaDadosSensiveis;

    // Construtor específico exigido pelos testes (5 argumentos)
    public Notebook(String serial, String descricao, boolean ehNovo, double valorEstimado, boolean carregaDadosSensiveis) {
        super(serial, descricao, ehNovo, valorEstimado);
        this.carregaDadosSensiveis = carregaDadosSensiveis;
    }

    public String getIdTipo() {
        return "NO";
    }
}