/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package integracion;

/**
 *
 * @author liz
 */

import com.fasterxml.jackson.databind.JsonNode;

public class PruebaJSONPlaceholder {

    public static void main(String[] args) {

        JSONPlaceholderAPI api = new JSONPlaceholderAPI();

        try {

            // =====================================
            // PRUEBA 1: GET
            // =====================================

            System.out.println("\n========== GET ==========");

            JsonNode post = api.consultarPost(1);

            System.out.println("ID: " + post.path("id").asInt());
            System.out.println("Título: " + post.path("title").asText());
            System.out.println("Contenido: " + post.path("body").asText());
            System.out.println("Usuario: " + post.path("userId").asInt());

            // =====================================
            // PRUEBA 2: POST
            // =====================================

            System.out.println("\n========== POST ==========");

            JsonNode nuevoPost = api.crearPost(
                    "Prueba OrgaSys",
                    "Registro de prueba enviado desde Java.",
                    1
            );

            System.out.println(
                    "ID recibido: " + nuevoPost.path("id").asInt()
            );

            System.out.println(
                    "Título: " + nuevoPost.path("title").asText()
            );

            System.out.println(
                    "Contenido: " + nuevoPost.path("body").asText()
            );

            System.out.println(
                    "Usuario: " + nuevoPost.path("userId").asInt()
            );

            // =====================================
            // PRUEBA 3: PUT
            // =====================================

            System.out.println("\n========== PUT ==========");

            JsonNode postActualizado = api.actualizarPost(
                    1,
                    "Título actualizado desde OrgaSys",
                    "Contenido actualizado mediante PUT.",
                    1
            );

            System.out.println(
                    "ID: " + postActualizado.path("id").asInt()
            );

            System.out.println(
                    "Título: " + postActualizado.path("title").asText()
            );

            System.out.println(
                    "Contenido: " + postActualizado.path("body").asText()
            );

            // =====================================
            // PRUEBA 4: DELETE
            // =====================================

            System.out.println("\n========== DELETE ==========");

            int codigo = api.eliminarPost(1);

            System.out.println(
                    "Código de respuesta DELETE: " + codigo
            );

            System.out.println(
                    "Operación DELETE ejecutada correctamente."
            );

        } catch (Exception e) {

            System.out.println("\nERROR EN LA PRUEBA:");

            System.out.println(e.getMessage());

            e.printStackTrace();
        }
    }
}
