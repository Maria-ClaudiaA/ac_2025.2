package br.edu.cs.poo.ac.ordem.daos;

import br.edu.cs.poo.ac.ordem.entidades.OrdemServico;

public class OrdemServicoDAO extends DAOGenerico {

    @Override
    protected Class<?> getClasseEntidade() {
        return OrdemServico.class;
    }
}