/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

public class PruebaRelacionesEmpleadosEmpresa {

    public static void main(String[] args) {

        Empresa empresa = new Empresa("Empresa de prueba");

        EmpleadoPermanente empleado1 =
                new EmpleadoPermanente(25000.0);

        empleado1.setId(1);
        empleado1.setNombre("Ana");
        empleado1.setApellido("Martínez");
        empleado1.setIdentidad("0801-1990-00001");

        EmpleadoPorHora empleado2 =
                new EmpleadoPorHora(150.0, 160);

        empleado2.setId(2);
        empleado2.setNombre("Carlos");
        empleado2.setApellido("López");
        empleado2.setIdentidad("0801-1995-00002");

        System.out.println("===== PRUEBA RELACIONES EMPLEADOS =====");

        // Agregar empleados
        empresa.agregarEmpleado(empleado1);
        empresa.agregarEmpleado(empleado2);

        // Comprobar lista
        if (empresa.getEmpleados().size() == 2) {
            System.out.println("Lista de empleados: Correcta.");
        } else {
            System.out.println("ERROR en lista de empleados.");
        }

        // Comprobar mapa
        if (empresa.getEmpleadosPorId().size() == 2) {
            System.out.println("Mapa de empleados: Correcto.");
        } else {
            System.out.println("ERROR en mapa de empleados.");
        }

        // Comprobar relación ID 1
        if (empresa.getEmpleadosPorId().get(1) == empleado1) {
            System.out.println("Relación ID 1: Correcta.");
        } else {
            System.out.println("ERROR en relación ID 1.");
        }

        // Comprobar relación ID 2
        if (empresa.getEmpleadosPorId().get(2) == empleado2) {
            System.out.println("Relación ID 2: Correcta.");
        } else {
            System.out.println("ERROR en relación ID 2.");
        }

        // Comprobar tipos de empleado
        if (empresa.getEmpleados().get(0) instanceof EmpleadoPermanente
                && empresa.getEmpleados().get(1) instanceof EmpleadoPorHora) {
            System.out.println("Tipos de empleados: Correctos.");
        } else {
            System.out.println("ERROR en tipos de empleados.");
        }

        // Mostrar empleados
        System.out.println("\nEmpleados registrados:");

        for (Empleado empleado : empresa.getEmpleados()) {
            System.out.println(
                    empleado.getId() + " - "
                    + empleado.getNombre() + " "
                    + empleado.getApellido()
            );
        }

        System.out.println("======================================");
    }
}
