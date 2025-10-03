package br.edu.cs.poo.ac.ordem.entidades;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

public class Cliente implements Serializable {
    private String cpfCnpj;
    private String nome;
    private Contato contato;
    private LocalDate dataCadastro;

    public Cliente(String cpfCnpj, String nome, Contato contato, LocalDate dataCadastro) {
        this.cpfCnpj = cpfCnpj;
        this.nome = nome;
        this.contato = contato;
        this.dataCadastro = dataCadastro;
    }

    //apenas get
    public String getCpfCnpj() {
        return cpfCnpj;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Contato getContato() {
        return contato;
    }

    public void setContato(Contato contato) {
        this.contato = contato;
    }

    //apenas get
    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    //implementação necessária para ClienteDAO

    @Override
    public boolean equals(Object o) {
        // 1. O objeto é o mesmo na memória?
        if (this == o) return true;
        // 2. O objeto é nulo ou de uma classe diferente?
        if (o == null || getClass() != o.getClass()) return false;

        // 3. Converte para Cliente
        Cliente cliente = (Cliente) o;

        // 4. A igualdade é definida APENAS pelo cpfCnpj
        return Objects.equals(cpfCnpj, cliente.cpfCnpj);
    }

    @Override
    public int hashCode() {
        // O hashCode deve ser baseado APENAS no campo usado no equals
        return Objects.hash(cpfCnpj);
    }

    public int getIdadeCadastro() {
        return Period.between(this.dataCadastro, LocalDate.now()).getYears();
    }

    public boolean isCnpj(){
        if(this.cpfCnpj == null){
            return false;
        }
        String apenasDigitos = this.cpfCnpj.replaceAll("\\D", "");
        return apenasDigitos.length() > 11;
    }
}
