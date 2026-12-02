/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package integracion;

/**
 *
 * @author liz
 */

import java.util.List;
import java.util.Map;

public class PruebaAPI {

    public static void main(String[] args) {

        try {

            RestCountriesAPI api = new RestCountriesAPI();

            // =========================================
            // PRUEBA 1: BUSCAR HONDURAS
            // =========================================

            System.out.println("================================");
            System.out.println(" GET - BUSCAR PAÍS");
            System.out.println("================================");

            List<Map<String, Object>> resultados =
                    api.buscarPaisPorNombre("Honduras");

            System.out.println("\nResultados encontrados: "
                    + resultados.size());

            for (Map<String, Object> pais : resultados) {

                System.out.println("\n--- DATOS DEL PAÍS ---");

                System.out.println("Nombre: "
                        + pais.get("nombre"));

                System.out.println("Código ISO 2: "
                        + pais.get("codigo"));

                System.out.println("Código ISO 3: "
                        + pais.get("codigoISO3"));

                System.out.println("Capital: "
                        + pais.get("capital"));

                System.out.println("Región: "
                        + pais.get("region"));
            }

            System.out.println("\nBúsqueda ejecutada correctamente.");


            System.out.println("\n================================");
            System.out.println(" GET - LISTAR PAÍSES");
            System.out.println("================================");

            List<Map<String, Object>> todosPaises =
                    api.listarPaises();

            System.out.println("\nTotal de países recibidos: "
                    + todosPaises.size());

            System.out.println("\n--- PRIMEROS 5 PAÍSES ---");

            for (int i = 0;
                    i < Math.min(5, todosPaises.size());
                    i++) {

                Map<String, Object> pais = todosPaises.get(i);

                System.out.println(
                        (i + 1) + ". "
                        + pais.get("nombre")
                        + " | Código: "
                        + pais.get("codigo")
                        + " | Capital: "
                        + pais.get("capital")
                );
            }

            System.out.println("\nListado ejecutado correctamente.");

            System.out.println("\n================================");
            System.out.println(" TODAS LAS PRUEBAS GET EXITOSAS");
            System.out.println("================================");

        } catch (Exception e) {

            System.out.println("\n================================");
            System.out.println(" ERROR EN LA PRUEBA API");
            System.out.println("================================");

            System.out.println("Mensaje: "
                    + e.getMessage());

            e.printStackTrace();
        }
    }
}