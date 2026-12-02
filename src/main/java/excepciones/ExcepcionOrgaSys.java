/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package excepciones;

/**
 *
 * @author liz
 */

public class ExcepcionOrgaSys extends Exception {

    public ExcepcionOrgaSys(String mensaje) {
        super(mensaje);
    }

    public ExcepcionOrgaSys(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
