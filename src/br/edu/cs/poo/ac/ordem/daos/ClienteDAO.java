package br.edu.cs.poo.ac.ordem.daos;

import br.edu.cs.poo.ac.ordem.entidades.Cliente;
//import br.edu.cesarschool.next.oo.persistenciaobjetos.CadastroObjetos;

public class ClienteDAO extends DAOGenerico{

    public ClienteDAO() {
        super(Cliente.class);
    }

    public void incluir(Cliente cliente) {
        cadastroObjetos.incluir(cliente, cliente.getCpfCnpj());
        System.out.println("DAO: Cliente " + cliente.getNome() + " incluído.");
    }

    public void alterar(Cliente cliente) {
        cadastroObjetos.alterar(cliente, cliente.getCpfCnpj());
        System.out.println("DAO: Cliente " + cliente.getNome() + " alterado.");
    }

    public void excluir(String cpfCnpj) {
        cadastroObjetos.excluir(cpfCnpj);
        System.out.println("DAO: Cliente com CPF/CNPJ " + cpfCnpj + " excluído.");
    }

    public Cliente buscar(String cpfCnpj) {
        System.out.println("DAO: Buscando cliente com CPF/CNPJ " + cpfCnpj);
        return (Cliente) cadastroObjetos.buscar(cpfCnpj);
    }
}