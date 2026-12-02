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
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RestCountriesAPI {

    private static final String BASE_URL =
            "https://api.restcountries.com/countries/v5";

    private static final int LIMITE_PAGINA = 100;

    /*
     * La clave demo permite probar la conexión y la estructura.
     * Para importar el conjunto completo se debe configurar
     * RESTCOUNTRIES_API_KEY con una clave real.
     */
    private static final String CLAVE_DEMO = "rc_live_demo";

    private final HttpClient cliente;
    private final ObjectMapper mapper;
    private final String apiKey;

    public RestCountriesAPI() {

        cliente = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();

        mapper = new ObjectMapper();

        String claveConfigurada =
                System.getenv("RESTCOUNTRIES_API_KEY");

        if (claveConfigurada == null
                || claveConfigurada.isBlank()) {

            apiKey = CLAVE_DEMO;

            System.out.println(
                    "REST Countries: utilizando clave demo."
            );

        } else {

            apiKey = claveConfigurada.trim();

            System.out.println(
                    "REST Countries: clave configurada detectada."
            );
        }
    }

    // =========================================
    // GET: LISTAR TODOS LOS PAÍSES
    // =========================================

    public List<Map<String, Object>> listarPaises()
            throws Exception {

        List<Map<String, Object>> paises =
                new ArrayList<>();

        int offset = 0;
        boolean hayMas = true;

        while (hayMas) {

            String url = BASE_URL
                    + "?response_fields=names.common,codes.alpha_2"
                    + "&limit=" + LIMITE_PAGINA
                    + "&offset=" + offset;

            HttpResponse<String> respuesta =
                    enviarGET(url);

            validarRespuesta(respuesta);

            JsonNode raiz =
                    mapper.readTree(respuesta.body());

            validarRespuestaJSON(raiz);

            JsonNode objetos =
                    raiz.path("data").path("objects");

            if (!objetos.isArray()) {

                throw new Exception(
                        "La API v5 no devolvió "
                        + "la lista data.objects esperada."
                );
            }

            int recibidos = 0;

            for (JsonNode paisJson : objetos) {

                Map<String, Object> pais =
                        convertirPais(paisJson);

                if (pais != null) {

                    paises.add(pais);
                    recibidos++;
                }
            }

            JsonNode meta =
                    raiz.path("data").path("meta");

            hayMas = meta.path("more").asBoolean(false);

            System.out.println(
                    "Página recibida. Países válidos: "
                    + recibidos
            );

            if (recibidos == 0) {
                hayMas = false;
            }

            offset += LIMITE_PAGINA;
        }

        if (paises.isEmpty()) {

            throw new Exception(
                    "REST Countries no devolvió países válidos."
            );
        }

        System.out.println(
                "Total de países recibidos: "
                + paises.size()
        );

        return paises;
    }

    // =========================================
    // GET: BUSCAR PAÍS POR NOMBRE
    // =========================================

    public List<Map<String, Object>> buscarPaisPorNombre(
            String nombrePais) throws Exception {

        if (nombrePais == null
                || nombrePais.isBlank()) {

            throw new IllegalArgumentException(
                    "El nombre del país no puede estar vacío."
            );
        }

        String nombreCodificado =
                URLEncoder.encode(
                        nombrePais.trim(),
                        StandardCharsets.UTF_8
                );

        String url = BASE_URL
                + "/names.common?q="
                + nombreCodificado
                + "&response_fields=names.common,codes.alpha_2"
                + "&limit=" + LIMITE_PAGINA;

        HttpResponse<String> respuesta =
                enviarGET(url);

        validarRespuesta(respuesta);

        JsonNode raiz =
                mapper.readTree(respuesta.body());

        validarRespuestaJSON(raiz);

        JsonNode objetos =
                raiz.path("data").path("objects");

        if (!objetos.isArray()) {

            throw new Exception(
                    "La API v5 devolvió una estructura "
                    + "inesperada al buscar países."
            );
        }

        List<Map<String, Object>> paises =
                new ArrayList<>();

        for (JsonNode paisJson : objetos) {

            Map<String, Object> pais =
                    convertirPais(paisJson);

            if (pais != null) {
                paises.add(pais);
            }
        }

        return paises;
    }

    // =========================================
    // ENVIAR GET
    // =========================================

    private HttpResponse<String> enviarGET(String url)
            throws IOException, InterruptedException {

        HttpRequest solicitud =
                HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .timeout(Duration.ofSeconds(30))
                        .header("Accept", "application/json")
                        .header(
                                "Authorization",
                                "Bearer " + apiKey
                        )
                        .GET()
                        .build();

        return cliente.send(
                solicitud,
                HttpResponse.BodyHandlers.ofString()
        );
    }

    // =========================================
    // VALIDAR HTTP
    // =========================================

    private void validarRespuesta(
            HttpResponse<String> respuesta)
            throws Exception {

        int codigo = respuesta.statusCode();

        System.out.println(
                "Código HTTP REST Countries: "
                + codigo
        );

        if (codigo < 200 || codigo >= 300) {

            throw new Exception(
                    "REST Countries respondió con HTTP "
                    + codigo + ". Respuesta: "
                    + respuesta.body()
            );
        }

        if (respuesta.body() == null
                || respuesta.body().isBlank()) {

            throw new Exception(
                    "REST Countries devolvió "
                    + "una respuesta vacía."
            );
        }
    }

    // =========================================
    // VALIDAR ERRORES JSON
    // =========================================

    private void validarRespuestaJSON(
            JsonNode raiz) throws Exception {

        if (raiz == null || raiz.isNull()) {

            throw new Exception(
                    "La API devolvió un JSON vacío."
            );
        }

        JsonNode errores =
                raiz.path("errors");

        if (errores.isArray()
                && errores.size() > 0) {

            String mensaje =
                    errores.get(0)
                            .path("message")
                            .asText(
                                    "Error desconocido "
                                    + "de REST Countries."
                            );

            String codigo =
                    errores.get(0)
                            .path("code")
                            .asText("");

            throw new Exception(
                    "Error de REST Countries: "
                    + mensaje
                    + (codigo.isBlank()
                            ? ""
                            : " (Código: " + codigo + ")")
            );
        }

        if (raiz.path("success").asBoolean(true)
                == false) {

            throw new Exception(
                    "REST Countries indicó "
                    + "que la solicitud no fue exitosa."
            );
        }

        if (!raiz.path("data").isObject()) {

            throw new Exception(
                    "La respuesta JSON no contiene "
                    + "el objeto data esperado."
            );
        }
    }

    // =========================================
    // CONVERTIR UN PAÍS
    // =========================================

    private Map<String, Object> convertirPais(
            JsonNode paisJson) {

        String nombre =
                paisJson.path("names")
                        .path("common")
                        .asText("");

        String codigo =
                paisJson.path("codes")
                        .path("alpha_2")
                        .asText("");

        if (nombre.isBlank()
                || codigo.isBlank()) {

            System.out.println(
                    "Registro omitido: "
                    + "nombre o código ISO-2 incompleto."
            );

            return null;
        }

        Map<String, Object> pais =
                new HashMap<>();

        pais.put("nombre", nombre);
        pais.put("codigo", codigo);

        return pais;
    }
}
