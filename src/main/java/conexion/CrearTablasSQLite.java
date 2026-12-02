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
import java.sql.Statement;
import java.sql.SQLException;

public class CrearTablasSQLite {

    public static void crearTablas() {

        try (Connection conexion = ConexionSQLite.conectar();
             Statement sentencia = conexion.createStatement()) {

            // Tabla Pais //
            sentencia.execute("""
                CREATE TABLE IF NOT EXISTS Pais (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    codigo TEXT NOT NULL UNIQUE,
                    nombre TEXT NOT NULL
                )
            """);

            // Tabla Departamento //
            sentencia.execute("""
                CREATE TABLE IF NOT EXISTS Departamento (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL UNIQUE,
                    presupuesto REAL NOT NULL CHECK (presupuesto >= 0)
                )
            """);

            // Tabla Cargo //
            sentencia.execute("""
                CREATE TABLE IF NOT EXISTS Cargo (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    salarioBase REAL NOT NULL CHECK (salarioBase >= 0)
                )
            """);

            // Tabla Empleado //
            sentencia.execute("""
                CREATE TABLE IF NOT EXISTS Empleado (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    apellido TEXT NOT NULL,
                    identidad TEXT NOT NULL UNIQUE,
                    paisId INTEGER NOT NULL,
                    departamentoId INTEGER NOT NULL,
                    cargoId INTEGER NOT NULL,
                    tipoEmpleado TEXT NOT NULL,
                    salarioMensual REAL DEFAULT 0,
                    tarifaPorHora REAL DEFAULT 0,
                    horasMensuales REAL DEFAULT 0,
                    ventasMensuales REAL DEFAULT 0,
                    porcentajeComision REAL DEFAULT 0,

                    FOREIGN KEY (paisId) REFERENCES Pais(id),
                    FOREIGN KEY (departamentoId) REFERENCES Departamento(id),
                    FOREIGN KEY (cargoId) REFERENCES Cargo(id)
                )
            """);

            // Tabla Proyecto //
            sentencia.execute("""
                CREATE TABLE IF NOT EXISTS Proyecto (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    presupuesto REAL NOT NULL CHECK (presupuesto >= 0),
                    fechaInicio TEXT,
                    fechaFin TEXT
                )
            """);

            // Tabla Asignacion //
            sentencia.execute("""
                CREATE TABLE IF NOT EXISTS Asignacion (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    empleadoId INTEGER NOT NULL,
                    proyectoId INTEGER NOT NULL,
                    horasSemanales REAL NOT NULL CHECK (horasSemanales > 0),

                    FOREIGN KEY (empleadoId) REFERENCES Empleado(id),
                    FOREIGN KEY (proyectoId) REFERENCES Proyecto(id),

                    UNIQUE (empleadoId, proyectoId)
                )
            """);

            System.out.println("Tablas creadas correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al crear las tablas:");
            System.out.println(e.getMessage());
        }
    }
}
