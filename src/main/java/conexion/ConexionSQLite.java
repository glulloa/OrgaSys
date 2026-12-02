/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

/**
 *
 * @author liz
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class ConexionSQLite {

    private static final String URL = "jdbc:sqlite:orgasys.db";

    public static Connection conectar() throws SQLException {

        Connection conexion = DriverManager.getConnection(URL);

        try (Statement sentencia = conexion.createStatement()) {

            // Activar integridad referencial para ESTA conexión
            sentencia.execute("PRAGMA foreign_keys = ON");

            // Comprobar que quedó activada
            try (ResultSet rs = sentencia.executeQuery(
                    "PRAGMA foreign_keys")) {

                if (!rs.next() || rs.getInt(1) != 1) {
                    throw new SQLException(
                            "No se pudieron activar las claves foráneas SQLite.");
                }
            }

            System.out.println(
                    "Conexión SQLite establecida. "
                    + "Claves foráneas ACTIVADAS."
            );

            return conexion;

        } catch (SQLException e) {

            // Si la configuración falla, no dejamos la conexión abierta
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

                System.out.println(
                        "Conexión cerrada correctamente."
                );

            } catch (SQLException e) {

                System.out.println(
                        "Error al cerrar conexión: "
                        + e.getMessage()
                );
            }
        }
    }
}
