/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author liz
 */

import modelo.Departamento;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.*;

public class DepartamentoDAOTemporalTest {

    @Test
    public void testBuscarDepartamentoEnSQLiteTemporal() throws Exception {

        // Crear una base SQLite temporal en memoria
        try (Connection conexion =
                DriverManager.getConnection("jdbc:sqlite::memory:");
             Statement sentencia = conexion.createStatement()) {

            // Crear la tabla necesaria para la prueba
            sentencia.execute("""
                    CREATE TABLE Departamento (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        nombre TEXT NOT NULL UNIQUE,
                        presupuesto REAL NOT NULL
                    )
                    """);

            // Insertar un registro de prueba
            sentencia.execute("""
                    INSERT INTO Departamento (nombre, presupuesto)
                    VALUES ('Departamento Test', 50000)
                    """);

            // Ejecutar el método real del DAO usando la conexión temporal
            DepartamentoDAO dao = new DepartamentoDAO();

            Departamento resultado = dao.buscarPorId(conexion, 1);

            // Verificar el resultado
            assertNotNull(resultado);

            assertEquals(1, resultado.getId());

            assertEquals(
                    "Departamento Test",
                    resultado.getNombre()
            );

            assertEquals(
                    50000.0,
                    resultado.getPresupuesto(),
                    0.001
            );
        }
    }
}
