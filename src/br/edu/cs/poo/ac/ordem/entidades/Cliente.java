package br.edu.cs.poo.ac.ordem.entidades;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

import br.edu.cs.poo.ac.utils.Registro;

public class Cliente implements Registro {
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

    @Override
    public String getId() {
        return this.cpfCnpj;
    }

    public boolean isCnpj() {
        return this.cpfCnpj != null && (this.cpfCnpj.length() == 14);
    }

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

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(cpfCnpj, cliente.cpfCnpj);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpfCnpj);
    }

    public int getIdadeCadastro() {
        return Period.between(this.dataCadastro, LocalDate.now()).getYears();
    }
}