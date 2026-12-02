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
import java.sql.ResultSet;
import java.sql.Statement;

public class PruebaCrearTablas {

    public static void main(String[] args) {

        // Crear las tablas
        CrearTablasSQLite.crearTablas();

        // Verificar que existan
        try (Connection conexion = ConexionSQLite.conectar();
             Statement sentencia = conexion.createStatement();
             ResultSet resultado = sentencia.executeQuery(
                     "SELECT name FROM sqlite_master "
                     + "WHERE type='table' AND name NOT LIKE 'sqlite_%' "
                     + "ORDER BY name")) {

            System.out.println("\nTablas encontradas en SQLite:");

            while (resultado.next()) {
                System.out.println("- " + resultado.getString("name"));
            }

            System.out.println("\nVerificacion finalizada.");

        } catch (Exception e) {
            System.out.println("Error al verificar las tablas:");
            System.out.println(e.getMessage());
        }
    }
}
