/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package excepciones;

/**
 *
 * @author liz
 */

public class PruebaExcepcionesOrgaSys {

    public static void main(String[] args) {

        System.out.println("===== PRUEBA DE EXCEPCIONES ORGASYS =====");

        // Prueba 1: DatosInvalidosException
        try {
            throw new DatosInvalidosException(
                    "Los datos proporcionados no son válidos."
            );

        } catch (ExcepcionOrgaSys e) {
            System.out.println("DatosInvalidosException: Correcta.");
            System.out.println("Mensaje: " + e.getMessage());
        }

        // Prueba 2: RegistroNoEncontradoException
        try {
            throw new RegistroNoEncontradoException(
                    "No se encontró el registro solicitado."
            );

        } catch (ExcepcionOrgaSys e) {
            System.out.println("RegistroNoEncontradoException: Correcta.");
            System.out.println("Mensaje: " + e.getMessage());
        }

        // Prueba 3: ReglaNegocioException
        try {
            throw new ReglaNegocioException(
                    "La operación no cumple una regla de negocio."
            );

        } catch (ExcepcionOrgaSys e) {
            System.out.println("ReglaNegocioException: Correcta.");
            System.out.println("Mensaje: " + e.getMessage());
        }

        // Prueba 4: Constructor con causa
        try {

            Exception causaOriginal =
                    new Exception("Error original de prueba.");

            throw new DatosInvalidosException(
                    "Error al validar los datos.",
                    causaOriginal
            );

        } catch (ExcepcionOrgaSys e) {

            System.out.println("Constructor con causa: Correcto.");

            if (e.getCause() != null) {
                System.out.println(
                        "Causa original conservada: "
                        + e.getCause().getMessage()
                );
            } else {
                System.out.println("ERROR: No se conservó la causa.");
            }
        }

        System.out.println("=========================================");
    }
}