package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class ConexionSQLite {

    private static final String URL_PREDETERMINADA = "jdbc:sqlite:orgasys.db";
    public static final String PROPIEDAD_URL = "orgasys.sqlite.url";

    public static Connection conectar() throws SQLException {
        // Permite que JUnit use una base temporal sin modificar orgasys.db.
        String url = System.getProperty(PROPIEDAD_URL, URL_PREDETERMINADA);
        Connection conexion = DriverManager.getConnection(url);

        try (Statement sentencia = conexion.createStatement()) {
            sentencia.execute("PRAGMA foreign_keys = ON");
            try (ResultSet rs = sentencia.executeQuery("PRAGMA foreign_keys")) {
                if (!rs.next() || rs.getInt(1) != 1) {
                    throw new SQLException("No se pudieron activar las claves foráneas SQLite.");
                }
            }
            return conexion;
        } catch (SQLException e) {
            try {
                conexion.close();
            } catch (SQLException cierre) {
                e.addSuppressed(cierre);
            }
            throw e;
        }
    }

    public static void cerrar(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar conexión: " + e.getMessage());
            }
        }
    }
}