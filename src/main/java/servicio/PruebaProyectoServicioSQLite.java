/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

/**
 *
 * @author liz
 */


import modelo.Proyecto;
import excepciones.DatosInvalidosException;
import excepciones.RegistroNoEncontradoException;

import java.time.LocalDate;
import java.util.List;

public class PruebaProyectoServicioSQLite {

    public static void main(String[] args) throws Exception {

        ProyectoServicioSQLite servicio =
                new ProyectoServicioSQLite();

        System.out.println("\n=== REGISTRAR ===");

        Proyecto proyecto = new Proyecto(
                0,
                "Proyecto Prueba Servicio SQLite "
                        + System.currentTimeMillis(),
                50000,
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 12, 31)
        );

        servicio.registrarProyecto(proyecto);

        System.out.println("Proyecto registrado.");
        System.out.println("ID generado: " + proyecto.getId());

        System.out.println("\n=== BUSCAR ===");

        Proyecto encontrado =
                servicio.buscarProyecto(proyecto.getId());

        System.out.println("Encontrado: "
                + encontrado.getNombre());

        System.out.println("Presupuesto: "
                + encontrado.getPresupuesto());

        System.out.println("\n=== LISTAR ===");

        List<Proyecto> proyectos =
                servicio.listarProyectos();

        System.out.println("Cantidad de proyectos: "
                + proyectos.size());

        System.out.println("\n=== ACTUALIZAR ===");

        proyecto.setNombre("Proyecto Actualizado SQLite");
        proyecto.setPresupuesto(75000);

        servicio.actualizarProyecto(proyecto);

        Proyecto actualizado =
                servicio.buscarProyecto(proyecto.getId());

        System.out.println("Nombre actualizado: "
                + actualizado.getNombre());

        System.out.println("Nuevo presupuesto: "
                + actualizado.getPresupuesto());

        System.out.println("\n=== VALIDAR NOMBRE ===");

        try {

            Proyecto proyectoInvalido = new Proyecto(
                    0,
                    "",
                    10000,
                    LocalDate.of(2026, 1, 1),
                    LocalDate.of(2026, 12, 31)
            );

            servicio.registrarProyecto(proyectoInvalido);

            System.out.println(
                    "ERROR: La validación no funcionó.");

        } catch (DatosInvalidosException e) {

            System.out.println("Validación correcta: "
                    + e.getMessage());
        }

        System.out.println("\n=== VALIDAR PRESUPUESTO ===");

        try {

            Proyecto proyectoInvalido = new Proyecto(
                    0,
                    "Proyecto Presupuesto Inválido",
                    0,
                    LocalDate.of(2026, 1, 1),
                    LocalDate.of(2026, 12, 31)
            );

            servicio.registrarProyecto(proyectoInvalido);

            System.out.println(
                    "ERROR: La validación no funcionó.");

        } catch (DatosInvalidosException e) {

            System.out.println("Validación correcta: "
                    + e.getMessage());
        }

        System.out.println("\n=== VALIDAR FECHAS ===");

        try {

            Proyecto proyectoInvalido = new Proyecto(
                    0,
                    "Proyecto Fechas Inválidas",
                    10000,
                    LocalDate.of(2026, 12, 31),
                    LocalDate.of(2026, 1, 1)
            );

            servicio.registrarProyecto(proyectoInvalido);

            System.out.println(
                    "ERROR: La validación de fechas no funcionó.");

        } catch (DatosInvalidosException e) {

            System.out.println("Validación correcta: "
                    + e.getMessage());
        }

        System.out.println("\n=== ELIMINAR ===");

        servicio.eliminarProyecto(proyecto.getId());

        System.out.println("Proyecto de prueba eliminado.");

        System.out.println("\n=== COMPROBAR ELIMINACIÓN ===");

        try {

            servicio.buscarProyecto(proyecto.getId());

            System.out.println(
                    "ERROR: El proyecto todavía existe.");

        } catch (RegistroNoEncontradoException e) {

            System.out.println(
                    "Comprobación correcta: el proyecto ya no existe.");

            System.out.println(e.getMessage());
        }

        System.out.println("\n=== PRUEBA FINALIZADA ===");
    }
}