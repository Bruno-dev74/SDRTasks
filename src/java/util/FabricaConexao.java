package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class FabricaConexao {

    public static Connection getConexaoMySQL()
            throws ClassNotFoundException, SQLException {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/sdrtasks";
        String usuario = "root";
        String senha = System.getenv("SDRTASKS_DB_PASSWORD");

        return DriverManager.getConnection(url, usuario, senha);
    }
}