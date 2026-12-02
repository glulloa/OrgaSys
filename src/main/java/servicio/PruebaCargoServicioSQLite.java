/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

/**
 *
 * @author liz
 */

import modelo.Cargo;
import excepciones.DatosInvalidosException;
import excepciones.RegistroNoEncontradoException;

import java.util.List;

public class PruebaCargoServicioSQLite {

    public static void main(String[] args) throws Exception {

        CargoServicioSQLite servicio =
                new CargoServicioSQLite();

        System.out.println("===== PRUEBA CARGO SERVICIO SQLITE =====");

        String nombrePrueba = "Cargo Prueba SQLite "
                + System.currentTimeMillis();

        int idCargo = -1;

        // 1. Registrar cargo
        Cargo cargo = new Cargo(0, nombrePrueba, 25000);

        servicio.registrarCargo(cargo);

        System.out.println("\nCargo registrado correctamente.");

        // 2. Encontrar el cargo registrado
        List<Cargo> cargos = servicio.listarCargos();

        for (Cargo c : cargos) {
            if (c.getNombre().equals(nombrePrueba)) {
                idCargo = c.getId();
                break;
            }
        }

        if (idCargo == -1) {
            System.out.println(
                    "No se encontró el cargo registrado.");
            return;
        }

        System.out.println("ID generado en SQLite: " + idCargo);

        // 3. Buscar cargo
        Cargo encontrado = servicio.buscarCargo(idCargo);

        System.out.println("\nCargo encontrado:");
        System.out.println(encontrado);

        // 4. Listar cargos
        System.out.println("\nLista de cargos:");

        for (Cargo c : servicio.listarCargos()) {
            System.out.println(c);
        }

        // 5. Actualizar cargo
        encontrado.setNombre(nombrePrueba + " Actualizado");
        encontrado.setSalarioBase(35000);

        servicio.actualizarCargo(encontrado);

        System.out.println("\nCargo actualizado:");
        System.out.println(servicio.buscarCargo(idCargo));

        // 6. Probar validación
        try {

            Cargo cargoIncorrecto =
                    new Cargo(0, "", 15000);

            servicio.registrarCargo(cargoIncorrecto);

            System.out.println(
                    "ERROR: La validación no funcionó.");

        } catch (DatosInvalidosException e) {

            System.out.println("\nValidación correcta:");
            System.out.println(e.getMessage());
        }

        // 7. Eliminar cargo
        servicio.eliminarCargo(idCargo);

        System.out.println("\nCargo eliminado correctamente.");

        // 8. Comprobar que ya no existe
        try {

            servicio.buscarCargo(idCargo);

            System.out.println(
                    "ERROR: El cargo todavía existe.");

        } catch (RegistroNoEncontradoException e) {

            System.out.println(
                    "Comprobación correcta: el cargo ya no existe.");

            System.out.println(e.getMessage());
        }

        System.out.println("\n===== FIN DE LA PRUEBA =====");
    }
}