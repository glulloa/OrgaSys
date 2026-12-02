/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package integracion;

/**
 *
 * @author liz
 */

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.net.URI;
import java.net.ConnectException;
import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JSONPlaceholderAPI {

    private static final String URL_BASE =
            "https://jsonplaceholder.typicode.com";

    private final HttpClient cliente;
    private final ObjectMapper mapper;

    public JSONPlaceholderAPI() {

        cliente = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        mapper = new ObjectMapper();
    }

    // =========================================================
    // RESULTADO DEL POST
    // =========================================================

    public static class ResultadoPost {

        private final JsonNode datos;
        private final int codigoHttp;

        public ResultadoPost(JsonNode datos, int codigoHttp) {
            this.datos = datos;
            this.codigoHttp = codigoHttp;
        }

        public JsonNode getDatos() {
            return datos;
        }

        public int getCodigoHttp() {
            return codigoHttp;
        }
    }

    // =========================================================
    // GET
    // =========================================================

    public JsonNode consultarPost(int id) throws Exception {

        validarId(id);

        HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE + "/posts/" + id))
                .timeout(Duration.ofSeconds(15))
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> respuesta =
                enviarSolicitud(solicitud);

        comprobarRespuesta(respuesta);

        return mapper.readTree(respuesta.body());
    }

    // =========================================================
    // POST ORIGINAL
    // Se conserva para no romper código existente.
    // =========================================================

    public JsonNode crearPost(
            String titulo,
            String contenido,
            int usuarioId) throws Exception {

        ResultadoPost resultado = crearPostConRespuesta(
                titulo,
                contenido,
                usuarioId
        );

        return resultado.getDatos();
    }

    // =========================================================
    // POST CON CÓDIGO HTTP
    // =========================================================

    public ResultadoPost crearPostConRespuesta(
            String titulo,
            String contenido,
            int usuarioId) throws Exception {

        validarTexto(titulo, "El título");
        validarTexto(contenido, "El contenido");
        validarUsuarioId(usuarioId);

        Map<String, Object> datos = new HashMap<>();

        datos.put("title", titulo.trim());
        datos.put("body", contenido.trim());
        datos.put("userId", usuarioId);

        String json = mapper.writeValueAsString(datos);

        HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE + "/posts"))
                .timeout(Duration.ofSeconds(15))
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> respuesta =
                enviarSolicitud(solicitud);

        comprobarRespuesta(respuesta);

        JsonNode respuestaJson =
                mapper.readTree(respuesta.body());

        return new ResultadoPost(
                respuestaJson,
                respuesta.statusCode()
        );
    }

    // =========================================================
    // PUT
    // =========================================================

    public JsonNode actualizarPost(
            int id,
            String titulo,
            String contenido,
            int usuarioId) throws Exception {

        validarId(id);
        validarTexto(titulo, "El título");
        validarTexto(contenido, "El contenido");
        validarUsuarioId(usuarioId);

        Map<String, Object> datos = new HashMap<>();

        datos.put("id", id);
        datos.put("title", titulo.trim());
        datos.put("body", contenido.trim());
        datos.put("userId", usuarioId);

        String json = mapper.writeValueAsString(datos);

        HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE + "/posts/" + id))
                .timeout(Duration.ofSeconds(15))
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> respuesta =
                enviarSolicitud(solicitud);

        comprobarRespuesta(respuesta);

        return mapper.readTree(respuesta.body());
    }

    // =========================================================
    // DELETE
    // =========================================================

    public int eliminarPost(int id) throws Exception {

        validarId(id);

        HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE + "/posts/" + id))
                .timeout(Duration.ofSeconds(15))
                .header("Accept", "application/json")
                .DELETE()
                .build();

        HttpResponse<String> respuesta =
                enviarSolicitud(solicitud);

        comprobarRespuesta(respuesta);

        return respuesta.statusCode();
    }

    // =========================================================
    // VALIDAR ID
    // =========================================================

    private void validarId(int id) {

        if (id <= 0) {

            throw new IllegalArgumentException(
                    "El ID del post debe ser un número positivo."
            );
        }
    }

    // =========================================================
    // VALIDAR TEXTO
    // =========================================================

    private void validarTexto(
            String texto,
            String campo) {

        if (texto == null || texto.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    campo + " no puede estar vacío."
            );
        }
    }

    // =========================================================
    // VALIDAR USUARIO
    // =========================================================

    private void validarUsuarioId(int usuarioId) {

        if (usuarioId <= 0) {

            throw new IllegalArgumentException(
                    "El ID del usuario debe ser un número positivo."
            );
        }
    }

    // =========================================================
    // MÉTODO CENTRAL DE ENVÍO
    // =========================================================

    private HttpResponse<String> enviarSolicitud(
            HttpRequest solicitud) throws Exception {

        try {

            return cliente.send(
                    solicitud,
                    HttpResponse.BodyHandlers.ofString()
            );

        } catch (HttpTimeoutException e) {

            throw new Exception(
                    "La solicitud excedió el tiempo de espera. "
                    + "Intente nuevamente.",
                    e
            );

        } catch (ConnectException e) {

            throw new Exception(
                    "No se pudo establecer conexión con el servidor. "
                    + "Verifique su conexión a Internet.",
                    e
            );

        } catch (IOException e) {

            throw new Exception(
                    "Ocurrió un error de comunicación con el servidor.",
                    e
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new Exception(
                    "La solicitud fue interrumpida durante la comunicación.",
                    e
            );
        }
    }

    // =========================================================
    // VALIDAR RESPUESTA HTTP
    // =========================================================

    private void comprobarRespuesta(
            HttpResponse<String> respuesta) throws Exception {

        int codigo = respuesta.statusCode();

        System.out.println("Código HTTP: " + codigo);

        if (codigo < 200 || codigo >= 300) {

            throw new Exception(
                    "Error HTTP: " + codigo
                    + ". El servidor respondió con un estado no exitoso."
            );
        }
    }
}
