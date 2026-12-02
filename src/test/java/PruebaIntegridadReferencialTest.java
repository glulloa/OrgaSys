/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author liz
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PruebaIntegridadReferencialTest {

    @Test
    public void debeRechazarClaveForaneaInexistente() throws SQLException {

        // Base de datos temporal en memoria; no toca OrgaSys real
        try (Connection conexion =
                DriverManager.getConnection("jdbc:sqlite::memory:");
             Statement stmt = conexion.createStatement()) {

            // Activar integridad referencial
            stmt.execute("PRAGMA foreign_keys = ON");

            // Comprobar que se activó
            try (var rs = stmt.executeQuery("PRAGMA foreign_keys")) {
                assertTrue(rs.next());
                assertEquals(1, rs.getInt(1));
            }

            // Tabla padre
            stmt.execute("""
                CREATE TABLE departamento (
                    id INTEGER PRIMARY KEY,
                    nombre TEXT NOT NULL
                )
            """);

            // Tabla hija con clave foránea
            stmt.execute("""
                CREATE TABLE empleado (
                    id INTEGER PRIMARY KEY,
                    nombre TEXT NOT NULL,
                    departamento_id INTEGER NOT NULL,
                    FOREIGN KEY (departamento_id)
                    REFERENCES departamento(id)
                )
            """);

            // Insertar un departamento válido
            stmt.execute("""
                INSERT INTO departamento (id, nombre)
                VALUES (1, 'Recursos Humanos')
            """);

            // Insertar empleado con departamento válido
            stmt.execute("""
                INSERT INTO empleado (id, nombre, departamento_id)
                VALUES (1, 'Empleado Prueba', 1)
            """);

            // Intentar insertar empleado con departamento inexistente
            SQLException excepcion = assertThrows(
                    SQLException.class,
                    () -> stmt.execute("""
                        INSERT INTO empleado (id, nombre, departamento_id)
                        VALUES (2, 'Empleado Inválido', 999)
                    """)
            );

            System.out.println(
                    "PRUEBA CORRECTA: SQLite rechazó la clave foránea inválida."
            );

            System.out.println(
                    "Mensaje de SQLite: " + excepcion.getMessage()
            );
        }
    }
}

