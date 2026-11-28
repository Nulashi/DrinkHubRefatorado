package br.com.drinkhub.dao;

import br.com.drinkhub.model.Bebida;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BebidaDAO {

    public void cadastrar(Bebida bebida) throws SQLException {

        String sql = "INSERT INTO Bebidas "
                + "(Nome, Marca, Tipo, Validade, Preco_Venda) "
                + "VALUES (?, ?, ?, ?, ?)";

        Connection con = Conexao.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, bebida.getNome());
        ps.setString(2, bebida.getMarca());
        ps.setString(3, bebida.getTipo());
        ps.setDate(4, bebida.getValidade());
        ps.setBigDecimal(5, bebida.getPrecoVenda());

        ps.executeUpdate();

        ps.close();
        con.close();
    }
}