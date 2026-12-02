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
import java.sql.SQLException;

public class PruebaConexion {

    public static void main(String[] args) {

        try (Connection conexion = ConexionSQLite.conectar()) {

            if (conexion != null) {
                System.out.println("SQLite funciona correctamente.");
                System.out.println("Base de datos conectada: " 
                        + conexion.getCatalog());
            }

        } catch (SQLException e) {
            System.out.println("Error al conectar con SQLite.");
            System.out.println(e.getMessage());
        }
    }
}
