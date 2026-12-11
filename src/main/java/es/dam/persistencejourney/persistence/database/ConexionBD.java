package es.dam.persistencejourney.persistence.database;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionBD {
    private static final String URL = "jdbc:sqlite:data"+ File.separator + "novela.db";
    public static Connection getConnection() throws SQLException {
        Connection con = DriverManager.getConnection(URL);   // 1
        Statement st = null;
        try {
            st = con.createStatement();                      // 2
            st.execute("PRAGMA foreign_keys = ON");          // 3
        } catch (SQLException e) {
            con.close();                                     // 4
            throw e;
        } finally {
            if (st != null) {
                st.close();                                  // 5
            }
        }
        return con;                                          // 6
    }

}
