/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

import dao.ProyectoDAO;
import java.time.LocalDate;
import java.util.List;

public class PruebaProyectoDAO {

    public static void main(String[] args) {

        ProyectoDAO proyectoDAO = new ProyectoDAO();

        System.out.println("=== PRUEBA DE PROYECTO DAO ===");

        // INSERTAR
        Proyecto proyecto = new Proyecto(
                0,
                "Proyecto de Prueba DAO",
                100000,
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 12, 31)
        );

        boolean insertado = proyectoDAO.insertar(proyecto);

        System.out.println("Insertado: " + insertado);
        System.out.println("ID generado: " + proyecto.getId());

        // LISTAR
        System.out.println("\n=== LISTA DE PROYECTOS ===");

        List<Proyecto> proyectos = proyectoDAO.listarTodos();

        for (Proyecto p : proyectos) {
            System.out.println(
                    "ID: " + p.getId()
                    + " | Nombre: " + p.getNombre()
                    + " | Presupuesto: " + p.getPresupuesto()
                    + " | Inicio: " + p.getInicio()
                    + " | Fin: " + p.getFin()
            );
        }

        // BUSCAR
        System.out.println("\n=== BUSCAR PROYECTO ===");

        Proyecto encontrado = proyectoDAO.buscarPorId(proyecto.getId());

        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado.getNombre());
            System.out.println("Fecha de inicio: " + encontrado.getInicio());
            System.out.println("Fecha de fin: " + encontrado.getFin());
        }

        // ACTUALIZAR
        System.out.println("\n=== ACTUALIZAR PROYECTO ===");

        proyecto.setNombre("Proyecto de Prueba DAO Actualizado");
        proyecto.setPresupuesto(150000);
        proyecto.setInicio(LocalDate.of(2026, 2, 1));
        proyecto.setFin(LocalDate.of(2026, 11, 30));

        boolean actualizado = proyectoDAO.actualizar(proyecto);

        System.out.println("Actualizado: " + actualizado);

        // ELIMINAR
        System.out.println("\n=== ELIMINAR PROYECTO ===");

        boolean eliminado = proyectoDAO.eliminar(proyecto.getId());

        System.out.println("Eliminado: " + eliminado);
    }
}

