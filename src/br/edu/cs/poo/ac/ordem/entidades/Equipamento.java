package br.edu.cs.poo.ac.ordem.entidades;

import java.io.Serializable;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class Equipamento implements Serializable {
    private String serial;
    private String descricao;
    private boolean ehNovo;
    private double valorEstimado;

}
