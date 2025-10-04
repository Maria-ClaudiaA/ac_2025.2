package br.edu.cs.poo.ac.ordem.daos;

import br.edu.cesarschool.next.oo.persistenciaobjetos.CadastroObjetos;
import br.edu.cs.poo.ac.ordem.entidades.Notebook;

public class NotebookDAO {
    private CadastroObjetos cadastro = new CadastroObjetos(Notebook.class);

    public void incluir(Notebook note) {
        String id = note.getIdTipo() + note.getSerial();
        cadastro.incluir(note, id);
    }

    public boolean alterar(Notebook note) {
        String id = note.getIdTipo() + note.getSerial();
        cadastro.alterar(note, id);
        return true;
    }

    public Notebook buscarPorIdTipoSerial(String idTipoSerial) {
        return (Notebook) cadastro.buscar(idTipoSerial);
    }

    public boolean excluir(String idTipoSerial) {
        cadastro.excluir(idTipoSerial);
        return true;
    }
}