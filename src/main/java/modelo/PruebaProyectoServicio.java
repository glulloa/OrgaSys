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
import servicio.ProyectoServicio;
import excepciones.DatosInvalidosException;
import excepciones.ReglaNegocioException;

public class PruebaProyectoServicio {

    public static void main(String[] args) throws Exception {

        ProyectoServicio servicio = new ProyectoServicio();

        // Crear proyecto válido
        Proyecto proyecto = new Proyecto(
                1,
                "Sistema OrgaSys",
                100000,
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 12, 31)
        );

        // Registrar
        servicio.registrarProyecto(proyecto);
        System.out.println("Proyecto registrado correctamente.");

        // Buscar
        Proyecto encontrado = servicio.buscarProyecto(1);
        System.out.println("Proyecto encontrado:");
        System.out.println(encontrado);

        // Intentar registrar ID duplicado
        try {
            Proyecto repetido = new Proyecto(
                    1,
                    "Proyecto duplicado",
                    50000,
                    LocalDate.of(2026, 1, 1),
                    LocalDate.of(2026, 6, 30)
            );

            servicio.registrarProyecto(repetido);

        } catch (ReglaNegocioException e) {
            System.out.println("Validacion correcta: " + e.getMessage());
        }

        // Intentar registrar fechas inválidas
        try {
            Proyecto invalido = new Proyecto(
                    2,
                    "Proyecto con fechas incorrectas",
                    30000,
                    LocalDate.of(2026, 12, 31),
                    LocalDate.of(2026, 1, 1)
            );

            servicio.registrarProyecto(invalido);

        } catch (DatosInvalidosException e) {
            System.out.println("Validacion correcta: " + e.getMessage());
        }

        // Eliminar
        servicio.eliminarProyecto(1);
        System.out.println("Proyecto eliminado.");

        // Comprobar eliminación
        System.out.println("Busqueda despues de eliminar:");
        System.out.println(servicio.buscarProyecto(1));
    }
}

