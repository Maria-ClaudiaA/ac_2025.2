package br.edu.cs.poo.ac.ordem.daos;

import br.edu.cs.poo.ac.ordem.entidades.Desktop;

public class DesktopDAO extends DAOGenerico {

    @Override
    protected Class<?> getClasseEntidade() {
        return Desktop.class;
    }

    public void incluir(Desktop desk) {
        super.incluir(desk);
    }

    public boolean alterar(Desktop desk) {
        return super.alterar(desk);
    }

    public Desktop buscarPorIdTipoSerial(String idTipoSerial) {
        return (Desktop) super.buscar(idTipoSerial);
    }

    public boolean excluir(String idTipoSerial) {
        return super.excluir(idTipoSerial);
    }
}