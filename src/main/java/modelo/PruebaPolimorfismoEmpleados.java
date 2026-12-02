/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

import java.util.ArrayList;
import java.util.List;

public class PruebaPolimorfismoEmpleados {

    public static void main(String[] args) {

        List<Empleado> empleados = new ArrayList<>();

        // Empleado permanente
        EmpleadoPermanente permanente =
                new EmpleadoPermanente(25000.0);

        permanente.setId(1);
        permanente.setNombre("Ana");
        permanente.setApellido("Martínez");
        permanente.setIdentidad("0801-1990-00001");

        // Empleado por comisión
        EmpleadoPorComision comision =
                new EmpleadoPorComision(
                        10000.0,
                        50000.0,
                        0.10
                );

        comision.setId(2);
        comision.setNombre("Carlos");
        comision.setApellido("López");
        comision.setIdentidad("0801-1995-00002");

        // Empleado por hora
        EmpleadoPorHora porHora =
                new EmpleadoPorHora(
                        150.0,
                        170
                );

        porHora.setId(3);
        porHora.setNombre("María");
        porHora.setApellido("García");
        porHora.setIdentidad("0801-1998-00003");

        // Agregar los diferentes tipos a la lista común
        empleados.add(permanente);
        empleados.add(comision);
        empleados.add(porHora);

        System.out.println("===== PRUEBA DE POLIMORFISMO =====");

        // Recorrer usando el tipo padre Empleado
        for (Empleado empleado : empleados) {

            System.out.println("\nEmpleado: "
                    + empleado.getNombre() + " "
                    + empleado.getApellido());

            System.out.println("Tipo: "
                    + empleado.getClass().getSimpleName());

            System.out.println("Salario calculado: "
                    + empleado.calcularSalario());
        }

        System.out.println("\n==================================");
    }
}
