package br.edu.cs.poo.ac.ordem.daos;

import br.edu.cesarschool.next.oo.persistenciaobjetos.CadastroObjetos;
import br.edu.cs.poo.ac.ordem.entidades.Desktop;

public class DesktopDAO {
    private CadastroObjetos cadastro = new CadastroObjetos(Desktop.class);

    public void incluir(Desktop desk) {
        String id = desk.getIdTipo() + desk.getSerial();
        cadastro.incluir(desk, id);
    }

    public boolean alterar(Desktop desk) {
        String id = desk.getIdTipo() + desk.getSerial();
        cadastro.alterar(desk, id);
        return true;
    }

    public Desktop buscarPorIdTipoSerial(String idTipoSerial) {
        return (Desktop) cadastro.buscar(idTipoSerial);
    }

    public boolean excluir(String idTipoSerial) {
        cadastro.excluir(idTipoSerial);
        return true;
    }
}