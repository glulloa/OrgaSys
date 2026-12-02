/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

import servicio.DepartamentoServicio;
import excepciones.DatosInvalidosException;
import excepciones.ReglaNegocioException;

public class PruebaDepartamentoServicio {

    public static void main(String[] args) throws Exception {

        DepartamentoServicio servicio = new DepartamentoServicio();

        // Crear departamento
        Departamento departamento = new Departamento(
                1,
                "Recursos Humanos",
                30000
        );

        // Registrar
        servicio.registrarDepartamento(departamento);
        System.out.println("Departamento registrado correctamente.");

        // Buscar
        Departamento encontrado = servicio.buscarDepartamento(1);
        System.out.println("Departamento encontrado:");
        System.out.println(encontrado);

        // Intentar registrar un departamento con ID repetido
        try {
            Departamento repetido = new Departamento(
                    1,
                    "Finanzas",
                    25000
            );

            servicio.registrarDepartamento(repetido);

        } catch (ReglaNegocioException e) {
            System.out.println("Validacion correcta: " + e.getMessage());
        }

        // Intentar registrar un departamento sin nombre
        try {
            Departamento invalido = new Departamento(
                    2,
                    "",
                    20000
            );

            servicio.registrarDepartamento(invalido);

        } catch (DatosInvalidosException e) {
            System.out.println("Validacion correcta: " + e.getMessage());
        }

        // Eliminar
        servicio.eliminarDepartamento(1);
        System.out.println("Departamento eliminado.");

        // Verificar eliminación
        System.out.println("Busqueda despues de eliminar:");
        System.out.println(servicio.buscarDepartamento(1));
    }
}

