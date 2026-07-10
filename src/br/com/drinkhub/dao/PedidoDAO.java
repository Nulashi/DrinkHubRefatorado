package br.com.drinkhub.dao;

import br.com.drinkhub.model.Pedido;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;

public class PedidoDAO {


    // Registrar pedido
    public void cadastrar(Pedido pedido) throws SQLException {

        String sql = "INSERT INTO pedidos "
                + "(data_pedido, forma_pagamento, fornecedor) "
                + "VALUES (?, ?, ?)";


        Connection con = Conexao.conectar();

        PreparedStatement ps = con.prepareStatement(sql);


        ps.setDate(1, Date.valueOf(pedido.getDataPedido()));
        ps.setString(2, pedido.getFormaPagamento());
        ps.setString(3, pedido.getFornecedor());


        ps.executeUpdate();


        ps.close();
        con.close();
    }



    // Listar pedidos
    public ArrayList<Pedido> listar() throws SQLException {

        ArrayList<Pedido> pedidos = new ArrayList<>();


        String sql = "SELECT * FROM pedidos";


        Connection con = Conexao.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();



        while (rs.next()) {


            Pedido pedido = new Pedido();


            pedido.setDataPedido(
                    rs.getDate("data_pedido").toLocalDate()
            );

            pedido.setFormaPagamento(
                    rs.getString("forma_pagamento")
            );

            pedido.setFornecedor(
                    rs.getString("fornecedor")
            );


            pedidos.add(pedido);
        }



        rs.close();
        ps.close();
        con.close();


        return pedidos;
    }



    // Excluir pedido
    public void excluir(int idPedido) throws SQLException {


        String sql = "DELETE FROM pedidos WHERE id_pedido=?";


        Connection con = Conexao.conectar();


        PreparedStatement ps = con.prepareStatement(sql);


        ps.setInt(1, idPedido);


        ps.executeUpdate();


        ps.close();
        con.close();
    }
}