package br.edu.cs.poo.ac.ordem.entidades;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
 * Representa o fechamento de uma Ordem de Serviço,
 * contendo informações sobre a conclusão, pagamento e relatório final.
 * * Lombok gera automaticamente:
 * - Métodos 'get' e 'set' para todos os campos (@Data)
 * - Construtor com todos os argumentos (@AllArgsConstructor)
 * - Construtor sem argumentos (@NoArgsConstructor) - Adicionado por boas práticas
 * - Métodos toString(), equals() e hashCode() (@Data)
 */
@Data
@AllArgsConstructor
@NoArgsConstructor // Adicionado para facilitar o uso em frameworks (JPA, Spring, etc.)
@EqualsAndHashCode(of = "numeroOrdemServico")
public class FechamentoOrdemServico {

    private String numeroOrdemServico;
    private LocalDate dataFechamento;
    private boolean pago;
    private String relatorioFinal;

}
