package br.edu.cs.poo.ac.ordem.daos;

import br.edu.cs.poo.ac.ordem.entidades.Cliente;
// O identificador único, por objeto, de Cliente é o cpfCnpj.
public class ClienteDAO {

    // Simula a inclusão de um cliente no banco de dados.
    // O ClienteMediator espera que este metodo exista.
    public void incluir(Cliente cliente) {
        // Implementação real: código para salvar o cliente (ex: em uma lista, arquivo ou DB)
        System.out.println("DAO: Cliente " + cliente.getNome() + " incluído.");
    }

    // Simula a alteração de um cliente no banco de dados.
    // O ClienteMediator espera que este metodo exista.
    public void alterar(Cliente cliente) {
        // Implementação real: código para atualizar o cliente no armazenamento
        System.out.println("DAO: Cliente " + cliente.getNome() + " alterado.");
    }

    // Simula a exclusão de um cliente pelo seu identificador (cpfCnpj).
    // O ClienteMediator espera que este metodo exista.
    public void excluir(String cpfCnpj) {
        // Implementação real: código para remover o cliente do armazenamento
        System.out.println("DAO: Cliente com CPF/CNPJ " + cpfCnpj + " excluído.");
    }

    // Simula a busca de um cliente pelo seu identificador (cpfCnpj).
    // O ClienteMediator usa este metodo para checar duplicidade (incluir) e existência (alterar/excluir).
    public Cliente buscar(String cpfCnpj) {
        // Implementação real: código para buscar o cliente (retornar Cliente ou null)
        System.out.println("DAO: Buscando cliente com CPF/CNPJ " + cpfCnpj);
        // Retorna null temporariamente para simular "não encontrado" (pode ser alterado para teste)
        return null;
    }
}