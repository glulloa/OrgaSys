/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

public class PruebaRelacionesEmpresa {

    public static void main(String[] args) {

        Empresa empresa = new Empresa("Empresa de prueba");

        Departamento departamento1 =
                new Departamento(1, "Recursos Humanos", 50000.0);

        Departamento departamento2 =
                new Departamento(2, "Tecnología", 100000.0);

        System.out.println("===== PRUEBA DE RELACIONES EMPRESA =====");

        // Agregar departamentos
        empresa.agregarDepartamento(departamento1);
        empresa.agregarDepartamento(departamento2);

        // Comprobar lista
        if (empresa.getDepartamentos().size() == 2) {
            System.out.println("Lista de departamentos: Correcta.");
        } else {
            System.out.println("ERROR en la lista de departamentos.");
        }

        // Comprobar mapa
        if (empresa.getDepartamentosPorId().size() == 2) {
            System.out.println("Mapa de departamentos: Correcto.");
        } else {
            System.out.println("ERROR en el mapa de departamentos.");
        }

        // Comprobar búsqueda por ID
        if (empresa.getDepartamentosPorId().get(1) == departamento1) {
            System.out.println("Relación ID 1: Correcta.");
        } else {
            System.out.println("ERROR en la relación ID 1.");
        }

        if (empresa.getDepartamentosPorId().get(2) == departamento2) {
            System.out.println("Relación ID 2: Correcta.");
        } else {
            System.out.println("ERROR en la relación ID 2.");
        }

        // Comprobar que los datos se mantienen
        System.out.println("\nDepartamentos registrados:");

        for (Departamento departamento : empresa.getDepartamentos()) {
            System.out.println(departamento);
        }

        System.out.println("=======================================");
    }
}
