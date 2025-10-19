package br.edu.faculdade.catalogo.appdbcontext;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private static final String URL = "jdbc:postgresql://localhost:5432/catalogo_db";
    private static final String USER = "root";
    private static final String PASSWORD = "vitu1234";

    public static Connection getConnection() {
        try {
            // Driver do PostgreSQL
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException("Erro ao conectar com o banco de dados", e);
        }
    }
}
