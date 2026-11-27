package br.com.drinkhub.service;

import br.com.drinkhub.dao.PedidoDAO;
import br.com.drinkhub.model.Pedido;
import java.sql.SQLException;
import java.util.ArrayList;

public class PedidoService {

    private PedidoDAO pedidoDAO;

    public PedidoService() {
        this.pedidoDAO = new PedidoDAO();
    }


    public void cadastrar(Pedido pedido) throws SQLException {

        if (pedido.getDataPedido() == null) {
            throw new IllegalArgumentException("Data do pedido obrigatória!");
        }

        if (pedido.getFormaPagamento() == null 
                || pedido.getFormaPagamento().isEmpty()) {
            throw new IllegalArgumentException("Forma de pagamento obrigatória!");
        }

        if (pedido.getFornecedor() == null 
                || pedido.getFornecedor().isEmpty()) {
            throw new IllegalArgumentException("Fornecedor obrigatório!");
        }


        pedidoDAO.cadastrar(pedido);
    }


    public ArrayList<Pedido> listar() throws SQLException {

        return pedidoDAO.listar();

    }


    public void excluir(int idPedido) throws SQLException {

        if (idPedido <= 0) {
            throw new IllegalArgumentException("ID do pedido inválido!");
        }

        pedidoDAO.excluir(idPedido);
    }
}