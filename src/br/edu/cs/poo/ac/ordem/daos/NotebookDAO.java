package br.edu.cs.poo.ac.ordem.daos;

import br.edu.cs.poo.ac.ordem.entidades.Notebook;

public class NotebookDAO extends DAOGenerico {

    @Override
    protected Class<?> getClasseEntidade() {
        return Notebook.class;
    }

    public void incluir(Notebook note) {
        super.incluir(note);
    }

    public boolean alterar(Notebook note) {
        return super.alterar(note);
    }

    public Notebook buscarPorIdTipoSerial(String idTipoSerial) {
        return (Notebook) super.buscar(idTipoSerial);
    }

    public boolean excluir(String idTipoSerial) {
        return super.excluir(idTipoSerial);
    }
}