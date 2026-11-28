package br.com.drinkhub.service;

import br.com.drinkhub.dao.BebidaDAO;
import br.com.drinkhub.model.Bebida;
import java.sql.SQLException;

public class BebidaService {

    private BebidaDAO bebidaDAO;

    public BebidaService() {
        this.bebidaDAO = new BebidaDAO();
    }


    public void cadastrar(Bebida bebida) throws SQLException {

        if (bebida.getNome() == null || bebida.getNome().isEmpty()) {
            throw new IllegalArgumentException("Nome da bebida obrigatório!");
        }

        if (bebida.getMarca() == null || bebida.getMarca().isEmpty()) {
            throw new IllegalArgumentException("Marca da bebida obrigatória!");
        }

        if (bebida.getTipo() == null || bebida.getTipo().isEmpty()) {
            throw new IllegalArgumentException("Tipo da bebida obrigatório!");
        }

        if (bebida.getValidade() == null) {
            throw new IllegalArgumentException("Validade obrigatória!");
        }

        if (bebida.getPrecoVenda() == null) {
            throw new IllegalArgumentException("Preço de venda obrigatório!");
        }


        bebidaDAO.cadastrar(bebida);
    }
}