package br.com.drinkhub.dao;

import br.com.drinkhub.model.Fornecedor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class FornecedorDAO {


    // Cadastrar fornecedor
    public void cadastrar(Fornecedor fornecedor) throws SQLException {

        String sql = "INSERT INTO fornecedores "
                + "(nome, cnpj, endereco, contato) "
                + "VALUES (?, ?, ?, ?)";

        Connection con = Conexao.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, fornecedor.getNome());
        ps.setString(2, fornecedor.getCnpj());
        ps.setString(3, fornecedor.getEndereco());
        ps.setString(4, fornecedor.getContato());

        ps.executeUpdate();

        ps.close();
        con.close();
    }


    // Listar fornecedores
    public ArrayList<Fornecedor> listar() throws SQLException {

        ArrayList<Fornecedor> fornecedores = new ArrayList<>();

        String sql = "SELECT * FROM fornecedores";

        Connection con = Conexao.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();


        while (rs.next()) {

            Fornecedor fornecedor = new Fornecedor();

            fornecedor.setNome(rs.getString("nome"));
            fornecedor.setCnpj(rs.getString("cnpj"));
            fornecedor.setEndereco(rs.getString("endereco"));
            fornecedor.setContato(rs.getString("contato"));

            fornecedores.add(fornecedor);
        }


        rs.close();
        ps.close();
        con.close();

        return fornecedores;
    }


    // Atualizar fornecedor
    public void atualizar(Fornecedor fornecedor) throws SQLException {

        String sql = "UPDATE fornecedores SET "
                + "nome=?, endereco=?, contato=? "
                + "WHERE cnpj=?";


        Connection con = Conexao.conectar();

        PreparedStatement ps = con.prepareStatement(sql);


        ps.setString(1, fornecedor.getNome());
        ps.setString(2, fornecedor.getEndereco());
        ps.setString(3, fornecedor.getContato());
        ps.setString(4, fornecedor.getCnpj());


        ps.executeUpdate();


        ps.close();
        con.close();
    }



    // Excluir fornecedor
    public void excluir(String cnpj) throws SQLException {


        String sql = "DELETE FROM fornecedores WHERE cnpj=?";


        Connection con = Conexao.conectar();

        PreparedStatement ps = con.prepareStatement(sql);


        ps.setString(1, cnpj);


        ps.executeUpdate();


        ps.close();
        con.close();
    }
}