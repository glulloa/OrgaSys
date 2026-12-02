/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package integracion;

/**
 *
 * @author liz
 */

public class PruebaValidacionesJSONPlaceholder {

    public static void main(String[] args) {

        JSONPlaceholderAPI api = new JSONPlaceholderAPI();

        System.out.println("========== PRUEBA DE VALIDACIONES ==========");

        // Prueba 1: ID inválido en GET
        try {

            api.consultarPost(0);

            System.out.println("ERROR: GET aceptó un ID inválido.");

        } catch (IllegalArgumentException e) {

            System.out.println("GET: Validación correcta.");
            System.out.println(e.getMessage());

        } catch (Exception e) {

            System.out.println("GET: Error inesperado.");
            System.out.println(e.getMessage());
        }

        // Prueba 2: Título vacío en POST
        try {

            api.crearPost("", "Contenido de prueba", 1);

            System.out.println("ERROR: POST aceptó un título vacío.");

        } catch (IllegalArgumentException e) {

            System.out.println("POST: Validación correcta.");
            System.out.println(e.getMessage());

        } catch (Exception e) {

            System.out.println("POST: Error inesperado.");
            System.out.println(e.getMessage());
        }

        // Prueba 3: Contenido vacío en PUT
        try {

            api.actualizarPost(
                    1,
                    "Título de prueba",
                    "   ",
                    1
            );

            System.out.println("ERROR: PUT aceptó contenido vacío.");

        } catch (IllegalArgumentException e) {

            System.out.println("PUT: Validación correcta.");
            System.out.println(e.getMessage());

        } catch (Exception e) {

            System.out.println("PUT: Error inesperado.");
            System.out.println(e.getMessage());
        }

        // Prueba 4: Usuario inválido en POST
        try {

            api.crearPost(
                    "Título de prueba",
                    "Contenido de prueba",
                    0
            );

            System.out.println("ERROR: POST aceptó un usuario inválido.");

        } catch (IllegalArgumentException e) {

            System.out.println("Usuario: Validación correcta.");
            System.out.println(e.getMessage());

        } catch (Exception e) {

            System.out.println("Usuario: Error inesperado.");
            System.out.println(e.getMessage());
        }

        // Prueba 5: ID inválido en DELETE
        try {

            api.eliminarPost(-1);

            System.out.println("ERROR: DELETE aceptó un ID inválido.");

        } catch (IllegalArgumentException e) {

            System.out.println("DELETE: Validación correcta.");
            System.out.println(e.getMessage());

        } catch (Exception e) {

            System.out.println("DELETE: Error inesperado.");
            System.out.println(e.getMessage());
        }

        System.out.println("===========================================");
    }
}