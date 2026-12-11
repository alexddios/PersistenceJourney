package es.dam.persistencejourney.persistence.database;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.junit.jupiter.api.Test;

/**
 * Pruebas de ConexionBD.
 *
 * Cada método marcado con @Test es una prueba independiente: JUnit los
 * ejecuta uno a uno y, si alguna comprobación (assert) no se cumple, marca
 * esa prueba como fallida y sigue con la siguiente.
 */
class ConexionBDTest {

    /** Se abre una conexión y está abierta. */
    @Test
    void abreUnaConexion() throws SQLException {
        Connection con = null;
        try {
            con = ConexionBD.getConnection();
            assertNotNull(con, "getConnection no debe devolver null");
            assertFalse(con.isClosed(), "la conexión debe estar abierta");
        } finally {
            if (con != null) {
                con.close();
            }
        }
    }

    /** La conexión devuelta tiene las claves foráneas activadas (PRAGMA = 1). */
    @Test
    void activaLasClavesForaneas() throws SQLException {
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;
        try {
            con = ConexionBD.getConnection();
            st = con.createStatement();
            rs = st.executeQuery("PRAGMA foreign_keys");
            assertTrue(rs.next(), "el PRAGMA debe devolver una fila");
            assertEquals(1, rs.getInt(1), "las claves foráneas deben estar activadas");
        } finally {
            if (rs != null) {
                rs.close();
            }
            if (st != null) {
                st.close();
            }
            if (con != null) {
                con.close();
            }
        }
    }
}
