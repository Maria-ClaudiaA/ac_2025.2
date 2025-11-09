package br.edu.cs.poo.ac.ordem.daos;

import br.edu.cs.poo.ac.ordem.entidades.FechamentoOrdemServico;

public class FechamentoOrdemServicoDAO extends DAOGenerico {

    @Override
    protected Class<?> getClasseEntidade() {
        return FechamentoOrdemServico.class;
    }
}