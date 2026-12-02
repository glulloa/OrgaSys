/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

/**
 *
 * @author liz
 */

import modelo.Departamento;
import excepciones.DatosInvalidosException;

import java.util.List;

public class PruebaDepartamentoServicioSQLite {

    public static void main(String[] args) throws Exception {

        DepartamentoServicioSQLite servicio =
                new DepartamentoServicioSQLite();

        System.out.println("\n=== REGISTRAR ===");

        Departamento departamento = new Departamento(
                0,
                "Departamento Prueba Servicio SQLite "
                        + System.currentTimeMillis(),
                100000
        );

        servicio.registrarDepartamento(departamento);

        System.out.println("Departamento registrado.");
        System.out.println("ID generado: " + departamento.getId());

        System.out.println("\n=== BUSCAR ===");

        Departamento encontrado =
                servicio.buscarDepartamento(departamento.getId());

        System.out.println("Encontrado: " + encontrado.getNombre());
        System.out.println("Presupuesto: "
                + encontrado.getPresupuesto());

        System.out.println("\n=== LISTAR ===");

        List<Departamento> departamentos =
                servicio.listarDepartamentos();

        System.out.println("Cantidad de departamentos: "
                + departamentos.size());

        System.out.println("\n=== ACTUALIZAR ===");

        departamento.setNombre("Departamento Actualizado SQLite");
        departamento.setPresupuesto(150000);

        servicio.actualizarDepartamento(departamento);

        Departamento actualizado =
                servicio.buscarDepartamento(departamento.getId());

        System.out.println("Nombre actualizado: "
                + actualizado.getNombre());
        System.out.println("Nuevo presupuesto: "
                + actualizado.getPresupuesto());

        System.out.println("\n=== VALIDAR ===");

        try {

            Departamento invalido = new Departamento(
                    0,
                    "",
                    10000
            );

            servicio.registrarDepartamento(invalido);

            System.out.println("ERROR: La validación no funcionó.");

        } catch (DatosInvalidosException e) {

            System.out.println("Validación correcta: "
                    + e.getMessage());
        }

        System.out.println("\n=== ELIMINAR ===");

        servicio.eliminarDepartamento(departamento.getId());

        System.out.println("Departamento de prueba eliminado.");

        System.out.println("\n=== PRUEBA FINALIZADA ===");
    }
}