package es.dam.persistencejourney.persistance.database;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionBD {
    private static final String URL = "jdbc:sqlite:data"+ File.separator + "novela.db";
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

}
