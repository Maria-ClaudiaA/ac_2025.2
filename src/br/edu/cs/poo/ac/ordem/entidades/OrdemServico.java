package br.edu.cs.poo.ac.ordem.entidades;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import br.edu.cs.poo.ac.utils.Registro;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrdemServico implements Registro {
    private Cliente cliente;
    private PrecoBase precoBase;
    private Notebook notebook;
    private Desktop desktop;
    private LocalDateTime dataHoraAbertura;
    private int prazoEmDias;
    private double valor;

    public LocalDate getDataEstimadaEntrega() {
        return this.dataHoraAbertura.toLocalDate().plusDays(this.prazoEmDias);
    }

    public String getNumero() {
        String idTipo = "";
        if (notebook != null) {
            idTipo = notebook.getIdTipo();
        } else if (desktop != null) {
            idTipo = desktop.getIdTipo();
        } else {
            idTipo = "XX";
        }

        DateTimeFormatter fullFormatter = DateTimeFormatter.ofPattern("yyyyMMddHHmm");
        String dataFormatada = this.dataHoraAbertura.format(fullFormatter);
        String cpfCnpj = this.cliente.getCpfCnpj();

        String ano = fullFormatter.format(this.dataHoraAbertura).substring(0, 4);

        if (this.cliente.isCnpj()) {
            return idTipo + dataFormatada + cpfCnpj;
        } else {
            DateTimeFormatter formatterCpf = DateTimeFormatter.ofPattern("MMddHHmm");
            String dataCpf = this.dataHoraAbertura.format(formatterCpf);

            return idTipo + ano + dataCpf + "000" + cpfCnpj;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        OrdemServico that = (OrdemServico) o;

        return Objects.equals(this.getNumero(), that.getNumero());
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.getNumero());
    }

    @Override
    public String getId() {
        return getNumero();
    }
}