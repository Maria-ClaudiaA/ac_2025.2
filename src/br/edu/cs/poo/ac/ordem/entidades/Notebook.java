package br.edu.cs.poo.ac.ordem.entidades;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class Notebook extends Equipamento {
    private boolean carregaDadosSensiveis;

    public String getIdTipo() {
        return "NO";
    }
}
