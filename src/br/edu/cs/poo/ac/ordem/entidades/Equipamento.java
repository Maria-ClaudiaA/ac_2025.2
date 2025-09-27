package br.edu.cs.poo.ac.ordem.entidades;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class Equipamento {
    private String serial;
    private String descricao;
    private boolean ehNovo;
    private double valorEstimado;

}
