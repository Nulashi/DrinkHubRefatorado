package br.com.drinkhub.dao;

import br.com.drinkhub.model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {


    // Buscar usuário para login
    public Usuario buscarLogin(String login, String senha) throws SQLException {


        String sql = "SELECT * FROM Usuario WHERE login = ? AND senha = ?";


        Connection con = Conexao.conectar();


        PreparedStatement ps = con.prepareStatement(sql);


        ps.setString(1, login);
        ps.setString(2, senha);



        ResultSet rs = ps.executeQuery();



        Usuario usuario = null;



        if (rs.next()) {

            usuario = new Usuario();


            usuario.setLogin(rs.getString("login"));
            usuario.setSenha(rs.getString("senha"));
            usuario.setNome(rs.getString("nome"));
            usuario.setTipo(rs.getString("tipo"));

        }



        rs.close();
        ps.close();
        con.close();


        return usuario;
    }



    // Cadastrar usuário (caso precise futuramente)
    public void cadastrar(Usuario usuario) throws SQLException {


        String sql = "INSERT INTO Usuario "
                + "(login, senha, nome, tipo) "
                + "VALUES (?, ?, ?, ?)";


        Connection con = Conexao.conectar();


        PreparedStatement ps = con.prepareStatement(sql);



        ps.setString(1, usuario.getLogin());
        ps.setString(2, usuario.getSenha());
        ps.setString(3, usuario.getNome());
        ps.setString(4, usuario.getTipo());



        ps.executeUpdate();



        ps.close();
        con.close();
    }
}