/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package integracion;

/**
 *
 * @author liz
 */

public class PruebaErroresJSONPlaceholder {

    public static void main(String[] args) {

        JSONPlaceholderAPI api = new JSONPlaceholderAPI();

        System.out.println("========== PRUEBA DE ERRORES ==========");

        try {

            System.out.println("Intentando consultar un post inexistente...");

            api.consultarPost(99999);

            System.out.println("La solicitud se completó.");

        } catch (Exception e) {

            System.out.println("Error capturado correctamente:");
            System.out.println(e.getMessage());

        }

        System.out.println("======================================");
    }
}