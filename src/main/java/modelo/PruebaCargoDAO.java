/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

import dao.CargoDAO;

public class PruebaCargoDAO {

    public static void main(String[] args) {

        CargoDAO cargoDAO = new CargoDAO();

        System.out.println("=== PRUEBA DE CARGO DAO ===");

        // INSERTAR
        Cargo cargo = new Cargo(0, "Gerente de Recursos Humanos", 25000);

        boolean insertado = cargoDAO.insertar(cargo);

        System.out.println("Insertado: " + insertado);

        // LISTAR
        System.out.println("\n=== LISTA DE CARGOS ===");

        for (Cargo c : cargoDAO.listarTodos()) {
            System.out.println(
                    "ID: " + c.getId()
                    + " | Nombre: " + c.getNombre()
                    + " | Salario base: " + c.getSalarioBase()
            );
        }

        // BUSCAR
        System.out.println("\n=== BUSCAR CARGO ===");

        Cargo encontrado = cargoDAO.buscarPorId(1);

        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado.getNombre());
        } else {
            System.out.println("Cargo no encontrado.");
        }

        // ACTUALIZAR
        System.out.println("\n=== ACTUALIZAR CARGO ===");

        Cargo cargoActualizar = cargoDAO.buscarPorId(1);

        if (cargoActualizar != null) {
            cargoActualizar.setNombre("Gerente General");
            cargoActualizar.setSalarioBase(30000);

            boolean actualizado = cargoDAO.actualizar(cargoActualizar);

            System.out.println("Actualizado: " + actualizado);
        }

        // ELIMINAR
        System.out.println("\n=== ELIMINAR CARGO ===");

        boolean eliminado = cargoDAO.eliminar(1);

        System.out.println("Eliminado: " + eliminado);
    }
}
