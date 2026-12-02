/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

/**
 *
 * @author liz
 */

import dao.PaisDAO;
import integracion.RestCountriesAPI;
import modelo.Pais;

import java.util.List;
import java.util.Map;

public class ImportadorPaises {

    private final RestCountriesAPI api = new RestCountriesAPI();
    private final PaisDAO paisDAO = new PaisDAO();

    public int importarPaises() throws Exception {

        List<Map<String, Object>> datosPaises = api.listarPaises();

        int importados = 0;

        for (Map<String, Object> datos : datosPaises) {

            String nombre = (String) datos.get("nombre");
            String codigo = (String) datos.get("codigo");

            if (nombre != null && codigo != null
                    && !nombre.isBlank() && !codigo.isBlank()) {

                Pais pais = new Pais(0, codigo, nombre);

                paisDAO.guardarOActualizar(pais);

                importados++;
            }
        }

        return importados;
    }
}
