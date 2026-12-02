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

public class PruebaCargoServicio {

    public static void main(String[] args) throws Exception {

        CargoServicio servicio = new CargoServicio();

        System.out.println("===== PRUEBA CARGO SERVICIO =====");

        // 1. Registrar cargo
        Cargo cargo = new Cargo(1, "Programador", 25000);

        servicio.registrarCargo(cargo);

        System.out.println("\nCargo registrado:");
        System.out.println(servicio.buscarCargo(1));

        // 2. Buscar cargo
        Cargo encontrado = servicio.buscarCargo(1);

        System.out.println("\nCargo encontrado:");
        System.out.println(encontrado);

        // 3. Actualizar cargo
        encontrado.setNombre("Programador Senior");
        encontrado.setSalarioBase(35000);

        servicio.actualizarCargo(encontrado);

        System.out.println("\nCargo actualizado:");
        System.out.println(servicio.buscarCargo(1));

        // 4. Validar cargo incorrecto
        try {
            Cargo cargoIncorrecto = new Cargo(2, "", 15000);
            servicio.registrarCargo(cargoIncorrecto);

        } catch (DatosInvalidosException e) {
            System.out.println("\nValidación correcta:");
            System.out.println(e.getMessage());
        }

        // 5. Eliminar cargo
        servicio.eliminarCargo(1);

        System.out.println("\nCargo eliminado.");

        // 6. Verificar eliminación
        System.out.println("Búsqueda después de eliminar:");
        System.out.println(servicio.buscarCargo(1));

        System.out.println("\n===== FIN DE LA PRUEBA =====");
    }
}
