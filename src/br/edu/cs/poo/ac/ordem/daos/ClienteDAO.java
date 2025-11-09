package br.edu.cs.poo.ac.ordem.daos;

import br.edu.cs.poo.ac.ordem.entidades.Cliente;

public class ClienteDAO extends DAOGenerico {

    @Override
    protected Class<?> getClasseEntidade() {
        return Cliente.class;
    }

    public void incluir(Cliente cliente) {
        super.incluir(cliente);
        System.out.println("DAO: Cliente " + cliente.getNome() + " incluído.");
    }

    public void alterar(Cliente cliente) {
        super.alterar(cliente);
        System.out.println("DAO: Cliente " + cliente.getNome() + " alterado.");
    }

    public boolean excluir(String cpfCnpj) {
        super.excluir(cpfCnpj);
        System.out.println("DAO: Cliente com CPF/CNPJ " + cpfCnpj + " excluído.");
        return false;
    }

    public Cliente buscar(String cpfCnpj) {
        System.out.println("DAO: Buscando cliente com CPF/CNPJ " + cpfCnpj);
        return (Cliente) super.buscar(cpfCnpj);
    }
}