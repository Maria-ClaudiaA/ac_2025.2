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
public class Desktop extends Equipamento {
    private boolean ehServidor;

    public Desktop(String serial, String descricao, boolean ehNovo, double valorEstimado, boolean ehServidor) {
        super(serial, descricao, ehNovo, valorEstimado);
        this.ehServidor = ehServidor;
    }

    public String getIdTipo(){
        return "DE";
    }
}