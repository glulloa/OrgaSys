/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author liz
 */

import modelo.Pais;
import java.sql.SQLException;
import java.util.List;

public class PruebaPaisDAO {

    public static void main(String[] args) {

        PaisDAO dao = new PaisDAO();

        try {

            // 1. Insertar un pais de prueba
            Pais pais = new Pais(0, "XX", "Pais de Prueba");

            Pais guardado = dao.insertar(pais);

            System.out.println("\nPais insertado:");
            System.out.println(guardado);

            // 2. Buscar por ID
            Pais encontrado = dao.buscarPorId(guardado.getId());

            System.out.println("\nPais encontrado por ID:");
            System.out.println(encontrado);

            // 3. Listar todos
            List<Pais> paises = dao.listarTodos();

            System.out.println("\nLista de paises:");

            for (Pais p : paises) {
                System.out.println(p);
            }

            // 4. Actualizar
            guardado.setNombre("Pais de Prueba Actualizado");

            boolean actualizado = dao.actualizar(guardado);

            System.out.println("\nPais actualizado: " + actualizado);

            System.out.println(dao.buscarPorId(guardado.getId()));

            // 5. Eliminar
            boolean eliminado = dao.eliminar(guardado.getId());

            System.out.println("\nPais eliminado: " + eliminado);

            System.out.println("Pais despues de eliminar:");
            System.out.println(dao.buscarPorId(guardado.getId()));

            System.out.println("\nPrueba de PaisDAO finalizada.");

        } catch (SQLException e) {

            System.out.println("Error durante la prueba:");
            System.out.println(e.getMessage());
        }
    }
}
