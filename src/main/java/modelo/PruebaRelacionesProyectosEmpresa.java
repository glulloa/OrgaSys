/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

import java.time.LocalDate;

public class PruebaRelacionesProyectosEmpresa {

    public static void main(String[] args) {

        Empresa empresa = new Empresa("Empresa de prueba");

        Proyecto proyecto1 = new Proyecto(
                1,
                "Sistema de Recursos Humanos",
                50000.0,
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 6, 30)
        );

        Proyecto proyecto2 = new Proyecto(
                2,
                "Sistema de Inventario",
                75000.0,
                LocalDate.of(2026, 2, 1),
                LocalDate.of(2026, 8, 31)
        );

        System.out.println("===== PRUEBA RELACIONES PROYECTOS =====");

        // Agregar proyectos
        empresa.agregarProyecto(proyecto1);
        empresa.agregarProyecto(proyecto2);

        // Comprobar lista
        if (empresa.getProyectos().size() == 2) {
            System.out.println("Lista de proyectos: Correcta.");
        } else {
            System.out.println("ERROR en lista de proyectos.");
        }

        // Comprobar mapa
        if (empresa.getProyectosPorId().size() == 2) {
            System.out.println("Mapa de proyectos: Correcto.");
        } else {
            System.out.println("ERROR en mapa de proyectos.");
        }

        // Comprobar relación ID 1
        if (empresa.getProyectosPorId().get(1) == proyecto1) {
            System.out.println("Relación ID 1: Correcta.");
        } else {
            System.out.println("ERROR en relación ID 1.");
        }

        // Comprobar relación ID 2
        if (empresa.getProyectosPorId().get(2) == proyecto2) {
            System.out.println("Relación ID 2: Correcta.");
        } else {
            System.out.println("ERROR en relación ID 2.");
        }

        // Mostrar proyectos
        System.out.println("\nProyectos registrados:");

        for (Proyecto proyecto : empresa.getProyectos()) {
            System.out.println(proyecto);
        }

        System.out.println("======================================");
    }
}
