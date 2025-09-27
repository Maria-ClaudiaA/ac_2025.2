package br.edu.cs.poo.ac.ordem.entidades;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrdemServico {
    private Cliente cliente;
    private PrecoBase precoBase;
    private Notebook notebook;
    private Desktop desktop;
    private LocalDateTime dataHoraAbertura;
    private int prazoEmDias;
    private double valor;

    public LocalDate getDataEstimada() {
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

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyMMddHHmm");
        String dataFormatada = this.dataHoraAbertura.format(formatter);
        String cpfCnpj = this.cliente.getCpfCnpj();

        if (this.cliente.isCnpj()) {
            return idTipo + dataFormatada + cpfCnpj;
        } else {
            DateTimeFormatter formatterCpf = DateTimeFormatter.ofPattern("MMddHHmm");
            String dataCpf = this.dataHoraAbertura.format(formatterCpf);

            return dataCpf + "000" + cpfCnpj;
        }
    }
}
