/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

public class PruebaEncapsulacionEmpresa {

    public static void main(String[] args) {

        Empresa empresa = new Empresa("Empresa de prueba");

        System.out.println("===== PRUEBA DE ENCAPSULACIÓN =====");

        // Prueba 1: Lista de departamentos
        try {
            empresa.getDepartamentos().add(null);
            System.out.println("ERROR: Se pudo modificar departamentos.");
        } catch (UnsupportedOperationException e) {
            System.out.println("Departamentos: Protección correcta.");
        }

        // Prueba 2: Lista de empleados
        try {
            empresa.getEmpleados().add(null);
            System.out.println("ERROR: Se pudo modificar empleados.");
        } catch (UnsupportedOperationException e) {
            System.out.println("Empleados: Protección correcta.");
        }

        // Prueba 3: Lista de proyectos
        try {
            empresa.getProyectos().add(null);
            System.out.println("ERROR: Se pudo modificar proyectos.");
        } catch (UnsupportedOperationException e) {
            System.out.println("Proyectos: Protección correcta.");
        }

        // Prueba 4: Mapa de departamentos
        try {
            empresa.getDepartamentosPorId().put(1, null);
            System.out.println("ERROR: Se pudo modificar el mapa de departamentos.");
        } catch (UnsupportedOperationException e) {
            System.out.println("Mapa de departamentos: Protección correcta.");
        }

        // Prueba 5: Mapa de empleados
        try {
            empresa.getEmpleadosPorId().put(1, null);
            System.out.println("ERROR: Se pudo modificar el mapa de empleados.");
        } catch (UnsupportedOperationException e) {
            System.out.println("Mapa de empleados: Protección correcta.");
        }

        // Prueba 6: Mapa de proyectos
        try {
            empresa.getProyectosPorId().put(1, null);
            System.out.println("ERROR: Se pudo modificar el mapa de proyectos.");
        } catch (UnsupportedOperationException e) {
            System.out.println("Mapa de proyectos: Protección correcta.");
        }

        System.out.println("==================================");
    }
}
