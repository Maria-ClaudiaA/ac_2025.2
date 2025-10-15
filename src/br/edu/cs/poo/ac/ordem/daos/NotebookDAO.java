package br.edu.cs.poo.ac.ordem.daos;

//import br.edu.cesarschool.next.oo.persistenciaobjetos.CadastroObjetos;
import br.edu.cs.poo.ac.ordem.entidades.Notebook;

public class NotebookDAO extends DAOGenerico {

    public NotebookDAO() {
        // Chamar construtor da classe mãe
        super(Notebook.class);
    }

    public void incluir(Notebook note) {
        String id = note.getIdTipo() + note.getSerial();
        cadastroObjetos.incluir(note, id);
    }

    public boolean alterar(Notebook note) {
        String id = note.getIdTipo() + note.getSerial();
        cadastroObjetos.alterar(note, id);
        return true;
    }

    public Notebook buscarPorIdTipoSerial(String idTipoSerial) {
        return (Notebook) cadastroObjetos.buscar(idTipoSerial);
    }

    public boolean excluir(String idTipoSerial) {
        cadastroObjetos.excluir(idTipoSerial);
        return true;
    }
}