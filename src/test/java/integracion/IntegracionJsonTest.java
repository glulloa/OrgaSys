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
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IntegracionJsonTest {

    @Test
   public void testConvertirJsonAObjeto() throws Exception {

        String json = """
                {
                    "id": 101,
                    "title": "Resumen de planilla",
                    "body": "Planilla mensual de OrgaSys",
                    "userId": 1
                }
                """;

        ObjectMapper mapper = new ObjectMapper();

        JsonNode resultado = mapper.readTree(json);

        assertNotNull(resultado);

        assertEquals(101, resultado.get("id").asInt());

        assertEquals(
                "Resumen de planilla",
                resultado.get("title").asText()
        );

        assertEquals(
                "Planilla mensual de OrgaSys",
                resultado.get("body").asText()
        );

        assertEquals(1, resultado.get("userId").asInt());
    }
}
