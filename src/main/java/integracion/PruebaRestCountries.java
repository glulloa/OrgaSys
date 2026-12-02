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

public class PruebaRestCountries {

    public static void main(String[] args) {

        RestCountriesAPI api = new RestCountriesAPI();

        try {

            // =====================================
            // PRUEBA 1: LISTAR PAISES
            // =====================================

            System.out.println("=== REST COUNTRIES ===");

            List<Map<String, Object>> paises =
                    api.listarPaises();

            System.out.println(
                    "Países recibidos: " + paises.size()
            );

            for (Map<String, Object> pais : paises) {

                Map<String, Object> nombres =
                        (Map<String, Object>) pais.get("names");

                Map<String, Object> codigos =
                        (Map<String, Object>) pais.get("codes");

                Map<String, Object> bandera =
                        (Map<String, Object>) pais.get("flag");

                System.out.println("--------------------");

                System.out.println(
                        "Nombre: " + nombres.get("common")
                );

                System.out.println(
                        "Código: " + codigos.get("alpha_2")
                );

                System.out.println(
                        "Bandera: " + bandera.get("emoji")
                );

                System.out.println(
                        "Región: " + pais.get("region")
                );
            }

            // =====================================
            // PRUEBA 2: BUSCAR HONDURAS
            // =====================================

            System.out.println("\n=== PRUEBA DE BÚSQUEDA ===");

            List<Map<String, Object>> resultados =
                    api.buscarPaisPorNombre("Honduras");

            System.out.println(
                    "Resultados encontrados: "
                    + resultados.size()
            );

            for (Map<String, Object> pais : resultados) {

                Map<String, Object> nombres =
                        (Map<String, Object>) pais.get("names");

                Map<String, Object> codigos =
                        (Map<String, Object>) pais.get("codes");

                System.out.println("--------------------");

                System.out.println(
                        "Nombre: " + nombres.get("common")
                );

                System.out.println(
                        "Código: " + codigos.get("alpha_2")
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "Error al consultar REST Countries:"
            );

            System.out.println(e.getMessage());

            e.printStackTrace();
        }
    }
}