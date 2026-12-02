/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author liz
 */

import servicio.ImportadorPaises;
import dao.PaisDAO;
import modelo.Pais;
import java.util.List;

public class PruebaImportadorPaises {

    public static void main(String[] args) {

        try {

            ImportadorPaises importador = new ImportadorPaises();

            int cantidad = importador.importarPaises();

            PaisDAO paisDAO = new PaisDAO();
            List<Pais> paises = paisDAO.listarTodos();

            System.out.println("================================");
            System.out.println("IMPORTACIÓN DE PAÍSES");
            System.out.println("================================");
            System.out.println("Países procesados: " + cantidad);
            System.out.println("Países en SQLite: " + paises.size());
            System.out.println("--------------------------------");

            for (int i = 0; i < Math.min(10, paises.size()); i++) {
                System.out.println(paises.get(i));
            }

            System.out.println("--------------------------------");
            System.out.println("Prueba finalizada correctamente.");

        } catch (Exception e) {

            System.out.println("Error durante la importación:");
            e.printStackTrace();

        }
    }
}
