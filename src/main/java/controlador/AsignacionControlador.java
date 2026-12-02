/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author liz
 */

import modelo.Asignacion;
import servicio.AsignacionServicioSQLite;
import excepciones.DatosInvalidosException;
import excepciones.ReglaNegocioException;
import excepciones.RegistroNoEncontradoException;
import java.util.List;

public class AsignacionControlador {

    private final AsignacionServicioSQLite servicio;

    public AsignacionControlador() {
        this.servicio = new AsignacionServicioSQLite();
    }

    public void registrarAsignacion(Asignacion asignacion)
            throws DatosInvalidosException, ReglaNegocioException {

        servicio.registrarAsignacion(asignacion);
    }

    public Asignacion buscarAsignacion(int id)
            throws DatosInvalidosException, RegistroNoEncontradoException {

        return servicio.buscarAsignacion(id);
    }

    public List<Asignacion> listarAsignaciones() {
        return servicio.listarAsignaciones();
    }

public void actualizarAsignacion(Asignacion asignacion)
        throws DatosInvalidosException,
               RegistroNoEncontradoException,
               ReglaNegocioException {

    servicio.actualizarAsignacion(asignacion);
}

public void eliminarAsignacion(int id)
        throws DatosInvalidosException,
               RegistroNoEncontradoException,
               ReglaNegocioException {

    servicio.eliminarAsignacion(id);
}
}