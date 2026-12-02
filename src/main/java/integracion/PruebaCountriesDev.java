/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package integracion;

/**
 *
 * @author liz
 */

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class PruebaCountriesDev {

    public static void main(String[] args) {

        try {

            HttpClient cliente = HttpClient.newBuilder()
                    .build();

            ObjectMapper mapper = new ObjectMapper();

            String url = "https://countries.dev/alpha/HN";

            System.out.println("================================");
            System.out.println(" PRUEBA GET - COUNTRIES.DEV");
            System.out.println("================================");

            HttpRequest solicitud = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> respuesta = cliente.send(
                    solicitud,
                    HttpResponse.BodyHandlers.ofString()
            );

            System.out.println("Código HTTP: "
                    + respuesta.statusCode());

            if (respuesta.statusCode() >= 200
                    && respuesta.statusCode() < 300) {

                JsonNode pais = mapper.readTree(respuesta.body());

                System.out.println("\n--- DATOS DE HONDURAS ---");

                System.out.println("Nombre: "
                        + pais.path("name").asText());

                System.out.println("Código ISO 2: "
                        + pais.path("alpha2Code").asText());

                System.out.println("Código ISO 3: "
                        + pais.path("alpha3Code").asText());

                System.out.println("Capital: "
                        + pais.path("capital").asText());

                System.out.println("Región: "
                        + pais.path("region").asText());

                System.out.println("\nGET ejecutado correctamente.");

            } else {

                System.out.println("\nError HTTP: "
                        + respuesta.statusCode());

                System.out.println("Respuesta del servidor:");
                System.out.println(respuesta.body());
            }

        } catch (Exception e) {

            System.out.println("\nError durante la prueba GET:");
            System.out.println(e.getMessage());

            e.printStackTrace();
        }
    }
}