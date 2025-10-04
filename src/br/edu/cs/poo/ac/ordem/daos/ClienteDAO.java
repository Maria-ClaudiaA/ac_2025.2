package br.edu.cs.poo.ac.ordem.daos;

import br.edu.cs.poo.ac.ordem.entidades.Cliente;
import br.edu.cesarschool.next.oo.persistenciaobjetos.CadastroObjetos;

public class ClienteDAO {

    private CadastroObjetos cadastro;

    public ClienteDAO() {
        this.cadastro = new CadastroObjetos(Cliente.class);
    }

    public void incluir(Cliente cliente) {
        cadastro.incluir(cliente, cliente.getCpfCnpj());
        System.out.println("DAO: Cliente " + cliente.getNome() + " incluído.");
    }

    public void alterar(Cliente cliente) {
        cadastro.alterar(cliente, cliente.getCpfCnpj());
        System.out.println("DAO: Cliente " + cliente.getNome() + " alterado.");
    }

    public void excluir(String cpfCnpj) {
        cadastro.excluir(cpfCnpj);
        System.out.println("DAO: Cliente com CPF/CNPJ " + cpfCnpj + " excluído.");
    }

    public Cliente buscar(String cpfCnpj) {
        System.out.println("DAO: Buscando cliente com CPF/CNPJ " + cpfCnpj);
        return (Cliente) cadastro.buscar(cpfCnpj);
    }
}