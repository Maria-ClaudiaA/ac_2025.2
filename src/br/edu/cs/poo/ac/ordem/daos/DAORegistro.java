package br.edu.cs.poo.ac.ordem.daos;

import br.edu.cesarschool.next.oo.persistenciaobjetos.CadastroObjetos;
import br.edu.cs.poo.ac.excecoes.ExcecaoObjetoJaExistente;
import br.edu.cs.poo.ac.excecoes.ExcecaoObjetoNaoExistente;
import br.edu.cs.poo.ac.utils.Registro;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class DAORegistro<T extends Registro> {
    private CadastroObjetos cadastroObjetos;
    private Class<T> classeEntidade;

    public DAORegistro(Class<T> classeEntidade) {
        this.classeEntidade = classeEntidade;
        this.cadastroObjetos = new CadastroObjetos(classeEntidade);
    }

    public void incluir(T registro) throws ExcecaoObjetoJaExistente {
        String id = registro.getId();
        T registroExistente = buscar(id);
        if (registroExistente != null) {
            throw new ExcecaoObjetoJaExistente(classeEntidade.getSimpleName() + " já existente");
        }
        cadastroObjetos.incluir(registro, id);
    }

    public void alterar(T registro) throws ExcecaoObjetoNaoExistente {
        String id = registro.getId();
        T registroExistente = buscar(id);
        if (registroExistente == null) {
            throw new ExcecaoObjetoNaoExistente(classeEntidade.getSimpleName() + " não existente");
        }
        cadastroObjetos.alterar(registro, id);
    }

    public void excluir(String id) throws ExcecaoObjetoNaoExistente {
        T registroExistente = buscar(id);
        if (registroExistente == null) {
            throw new ExcecaoObjetoNaoExistente(classeEntidade.getSimpleName() + " não existente");
        }
        cadastroObjetos.excluir(id);
    }

    public T buscar(String id) {
        return (T) cadastroObjetos.buscar(id);
    }

    public List<T> buscarTodos() {
        Serializable[] array = cadastroObjetos.buscarTodos();
        List<T> lista = new ArrayList<>();
        if (array != null) {
            for (Serializable obj : array) {
                lista.add((T) obj);
            }
        }
        return lista;
    }
}