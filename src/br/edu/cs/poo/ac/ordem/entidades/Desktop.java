package br.edu.cs.poo.ac.ordem.entidades;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class Desktop extends Equipamento {
    private boolean ehServidor;

    public String getIdTipo(){
        return "DE";
    }
}
