package br.edu.cs.poo.ac.ordem.entidades;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;
import br.edu.cs.poo.ac.utils.Registro;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "numeroOrdemServico")
public class FechamentoOrdemServico implements Registro {

    private String numeroOrdemServico;
    private LocalDate dataFechamento;
    private boolean pago;
    private String relatorioFinal;

    @Override
    public String getId() {
        return this.numeroOrdemServico;
    }
}