package br.com.drinkhub.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Conexao com o MySQL. Usuario e senha NAO ficam no codigo (que vai para o GitHub):
 * sao lidos das variaveis de ambiente DRINKHUB_DB_USER e DRINKHUB_DB_PASSWORD.
 * Os testes unitarios deste projeto nao abrem conexao com o banco.
 */
public class Conexao {

    private static final String URL = "jdbc:mysql://localhost:3306/drinkhub";
    private static final String USER = System.getenv().getOrDefault("DRINKHUB_DB_USER", "root");
    private static final String PASSWORD = System.getenv().getOrDefault("DRINKHUB_DB_PASSWORD", "");

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
