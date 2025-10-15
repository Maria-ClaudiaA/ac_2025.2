package br.edu.cs.poo.ac.ordem.daos;

//import br.edu.cesarschool.next.oo.persistenciaobjetos.CadastroObjetos;
import br.edu.cs.poo.ac.ordem.entidades.Desktop;

public class DesktopDAO extends DAOGenerico {

    public DesktopDAO() {
        super(Desktop.class);
    }

    public void incluir(Desktop desk) {
        String id = desk.getIdTipo() + desk.getSerial();
        cadastroObjetos.incluir(desk, id);
    }

    public boolean alterar(Desktop desk) {
        String id = desk.getIdTipo() + desk.getSerial();
        cadastroObjetos.alterar(desk, id);
        return true;
    }

    public Desktop buscarPorIdTipoSerial(String idTipoSerial) {
        return (Desktop) cadastroObjetos.buscar(idTipoSerial);
    }

    public boolean excluir(String idTipoSerial) {
        cadastroObjetos.excluir(idTipoSerial);
        return true;
    }
}