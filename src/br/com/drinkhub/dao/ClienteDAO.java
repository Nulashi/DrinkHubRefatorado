package br.com.drinkhub.dao;

import br.com.drinkhub.model.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClienteDAO {

    // Cadastrar cliente
    public void cadastrar(Cliente cliente) throws SQLException {

        String sql = "INSERT INTO clientes "
                + "(nome, telefone, endereco, cpf) "
                + "VALUES (?, ?, ?, ?)";

        Connection con = Conexao.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, cliente.getNome());
        ps.setString(2, cliente.getTelefone());
        ps.setString(3, cliente.getEndereco());
        ps.setString(4, cliente.getCpf());

        ps.executeUpdate();

        ps.close();
        con.close();
    }


    // Listar clientes
    public ArrayList<Cliente> listar() throws SQLException {

        ArrayList<Cliente> clientes = new ArrayList<>();

        String sql = "SELECT * FROM clientes";

        Connection con = Conexao.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Cliente cliente = new Cliente();

            cliente.setNome(rs.getString("nome"));
            cliente.setTelefone(rs.getString("telefone"));
            cliente.setEndereco(rs.getString("endereco"));
            cliente.setCpf(rs.getString("cpf"));

            clientes.add(cliente);
        }

        rs.close();
        ps.close();
        con.close();

        return clientes;
    }


    // Excluir cliente pelo CPF
    public void excluir(String cpf) throws SQLException {

        String sql = "DELETE FROM clientes WHERE cpf = ?";

        Connection con = Conexao.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, cpf);

        ps.executeUpdate();

        ps.close();
        con.close();
    }


    // Atualizar cliente
    public void atualizar(Cliente cliente) throws SQLException {

        String sql = "UPDATE clientes SET "
                + "nome=?, telefone=?, endereco=? "
                + "WHERE cpf=?";

        Connection con = Conexao.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, cliente.getNome());
        ps.setString(2, cliente.getTelefone());
        ps.setString(3, cliente.getEndereco());
        ps.setString(4, cliente.getCpf());

        ps.executeUpdate();

        ps.close();
        con.close();
    }
}