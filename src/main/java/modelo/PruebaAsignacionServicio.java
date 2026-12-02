/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

import servicio.AsignacionServicio;
import excepciones.ReglaNegocioException;

public class PruebaAsignacionServicio {

    public static void main(String[] args) throws Exception {

        AsignacionServicio servicio = new AsignacionServicio();

        // Crear datos del empleado
        Pais pais = new Pais(1, "HN", "Honduras");

        Departamento departamento = new Departamento(
                1, "Tecnologia", 100000
        );

        Cargo cargo = new Cargo(
                1, "Desarrollador", 25000
        );

        EmpleadoPermanente empleado =
                new EmpleadoPermanente(25000);

        empleado.setId(1);
        empleado.setNombre("Maria");
        empleado.setApellido("Lopez");
        empleado.setIdentidad("0801199912345");
        empleado.setPais(pais);
        empleado.setDepartamento(departamento);
        empleado.setCargo(cargo);

        // Crear proyectos
        Proyecto proyecto1 = new Proyecto(
                1, "OrgaSys", 50000, null, null
        );

        Proyecto proyecto2 = new Proyecto(
                2, "Sistema Web", 30000, null, null
        );

        Proyecto proyecto3 = new Proyecto(
                3, "Aplicacion Movil", 20000, null, null
        );

        // PRUEBA 1: Registrar asignación de 25 horas
        Asignacion asignacion1 = new Asignacion(
                1, empleado, proyecto1, 25
        );

        servicio.registrarAsignacion(asignacion1);

        System.out.println("Asignacion 1 registrada: 25 horas.");

        // PRUEBA 2: Intentar asignar al mismo proyecto
        try {

            Asignacion duplicada = new Asignacion(
                    2, empleado, proyecto1, 5
            );

            servicio.registrarAsignacion(duplicada);

        } catch (ReglaNegocioException e) {

            System.out.println(
                    "Validacion correcta: " + e.getMessage()
            );
        }

        // PRUEBA 3: Registrar 15 horas en otro proyecto
        Asignacion asignacion2 = new Asignacion(
                3, empleado, proyecto2, 15
        );

        servicio.registrarAsignacion(asignacion2);

        System.out.println("Asignacion 2 registrada: 15 horas.");

        // PRUEBA 4: Intentar superar las 40 horas
        try {

            Asignacion asignacionExcesiva = new Asignacion(
                    4, empleado, proyecto3, 1
            );

            servicio.registrarAsignacion(asignacionExcesiva);

        } catch (ReglaNegocioException e) {

            System.out.println(
                    "Validacion correcta: " + e.getMessage()
            );
        }

        // Mostrar asignaciones registradas
        System.out.println("\nAsignaciones registradas:");

        for (Asignacion asignacion
                : servicio.obtenerAsignaciones()) {

            System.out.println(asignacion);
        }

        System.out.println("\nTotal de asignaciones: "
                + servicio.obtenerAsignaciones().size());
    }
}
