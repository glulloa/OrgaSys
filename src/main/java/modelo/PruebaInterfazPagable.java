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

public class PruebaInterfazPagable {

    public static void main(String[] args) {

        List<Pagable> elementosPagables = new ArrayList<>();

        // Empleado permanente
        EmpleadoPermanente permanente =
                new EmpleadoPermanente(25000.0);

        permanente.setId(1);
        permanente.setNombre("Ana");
        permanente.setApellido("Martínez");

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

        // Empleado por hora
        EmpleadoPorHora porHora =
                new EmpleadoPorHora(150.0, 170);

        porHora.setId(3);
        porHora.setNombre("María");
        porHora.setApellido("García");

        // Agregar a la lista mediante la interfaz Pagable
        elementosPagables.add(permanente);
        elementosPagables.add(comision);
        elementosPagables.add(porHora);

        System.out.println("===== PRUEBA INTERFAZ PAGABLE =====");

        // Recorrer mediante la interfaz
        for (Pagable pagable : elementosPagables) {

            System.out.println(
                    "Tipo: " + pagable.getClass().getSimpleName()
            );

            System.out.println(
                    "Salario: " + pagable.calcularSalario()
            );

            System.out.println("------------------------------");
        }

        System.out.println("=================================");
    }
}
