package br.edu.cs.poo.ac.ordem.daos;

import br.edu.cs.poo.ac.ordem.entidades.Cliente;

public class ClienteDAO extends DAOGenerico {

    @Override
    protected Class<?> getClasseEntidade() {
        return Cliente.class;
    }

    public boolean incluir(Cliente cliente) {
        boolean resultado = super.incluir(cliente);
        if (resultado) {
            System.out.println("DAO: Cliente " + cliente.getNome() + " incluído.");
        }
        return resultado;
    }

    public boolean alterar(Cliente cliente) {
        boolean resultado = super.alterar(cliente);
        if (resultado) {
            System.out.println("DAO: Cliente " + cliente.getNome() + " alterado.");
        }
        return resultado;
    }

    public boolean excluir(String cpfCnpj) {
        boolean resultado = super.excluir(cpfCnpj);
        if (resultado) {
            System.out.println("DAO: Cliente com CPF/CNPJ " + cpfCnpj + " excluído.");
        }
        return resultado;
    }

    public Cliente buscar(String cpfCnpj) {
        System.out.println("DAO: Buscando cliente com CPF/CNPJ " + cpfCnpj);
        return (Cliente) super.buscar(cpfCnpj);
    }
}