/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author liz
 */


import integracion.JSONPlaceholderAPI;

/**
 * Controlador encargado de enviar el resumen de planilla
 * de OrgaSys a una API externa.
 */
public class PlanillaAPIControlador {

    private final JSONPlaceholderAPI api;

    public PlanillaAPIControlador() {
        this.api = new JSONPlaceholderAPI();
    }

    /**
     * Envía el resumen de la planilla a la API.
     *
     * @param resumen contenido del resumen de planilla
     * @return respuesta de la API con datos y código HTTP
     * @throws Exception si ocurre un error durante la petición
     */
    public JSONPlaceholderAPI.ResultadoPost enviarResumenPlanilla(
            String resumen) throws Exception {

        if (resumen == null || resumen.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El resumen de planilla no puede estar vacío.");
        }

        return api.crearPostConRespuesta(
                "Resumen de planilla OrgaSys",
                resumen.trim(),
                1
        );
    }
}
