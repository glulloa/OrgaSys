/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

import dao.DepartamentoDAO;
import java.util.List;

public class PruebaDepartamentoDAO {

    public static void main(String[] args) {

        DepartamentoDAO departamentoDAO = new DepartamentoDAO();

        System.out.println("=== PRUEBA DE DEPARTAMENTO DAO ===");

        // INSERTAR
        Departamento departamento = new Departamento(
                0,
                "Departamento de Prueba",
                50000
        );

        boolean insertado = departamentoDAO.insertar(departamento);

        System.out.println("Insertado: " + insertado);

        // LISTAR
        System.out.println("\n=== LISTA DE DEPARTAMENTOS ===");

        List<Departamento> departamentos = departamentoDAO.listarTodos();

        for (Departamento d : departamentos) {
            System.out.println(
                    "ID: " + d.getId()
                    + " | Nombre: " + d.getNombre()
                    + " | Presupuesto: " + d.getPresupuesto()
            );
        }

        // IDENTIFICAR EL DEPARTAMENTO DE PRUEBA
        Departamento departamentoPrueba = null;

        for (Departamento d : departamentos) {
            if (d.getNombre().equals("Departamento de Prueba")) {
                departamentoPrueba = d;
                break;
            }
        }

        // BUSCAR
        System.out.println("\n=== BUSCAR DEPARTAMENTO ===");

        if (departamentoPrueba != null) {

            Departamento encontrado = departamentoDAO.buscarPorId(
                    departamentoPrueba.getId()
            );

            if (encontrado != null) {
                System.out.println("Encontrado: " + encontrado.getNombre());
            }

            // ACTUALIZAR
            System.out.println("\n=== ACTUALIZAR DEPARTAMENTO ===");

            departamentoPrueba.setNombre("Departamento de Prueba Actualizado");
            departamentoPrueba.setPresupuesto(75000);

            boolean actualizado = departamentoDAO.actualizar(departamentoPrueba);

            System.out.println("Actualizado: " + actualizado);

            // ELIMINAR
            System.out.println("\n=== ELIMINAR DEPARTAMENTO ===");

            boolean eliminado = departamentoDAO.eliminar(
                    departamentoPrueba.getId()
            );

            System.out.println("Eliminado: " + eliminado);

        } else {
            System.out.println("No se encontró el departamento de prueba.");
        }
    }
}
