/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author liz
 */

import modelo.Proyecto;
import servicio.ProyectoServicioSQLite;
import excepciones.DatosInvalidosException;
import excepciones.RegistroNoEncontradoException;
import excepciones.ReglaNegocioException;
import java.util.List;

public class ProyectoControlador {

    private final ProyectoServicioSQLite servicio;

    public ProyectoControlador() {
        this.servicio = new ProyectoServicioSQLite();
    }

    public void registrarProyecto(Proyecto proyecto)
            throws DatosInvalidosException, ReglaNegocioException {
        servicio.registrarProyecto(proyecto);
    }

    public Proyecto buscarProyecto(int id)
            throws DatosInvalidosException, RegistroNoEncontradoException {
        return servicio.buscarProyecto(id);
    }

    public List<Proyecto> listarProyectos() {
        return servicio.listarProyectos();
    }

    public void actualizarProyecto(Proyecto proyecto)
            throws DatosInvalidosException,
                   RegistroNoEncontradoException,
                   ReglaNegocioException {
        servicio.actualizarProyecto(proyecto);
    }

    public void eliminarProyecto(int id)
            throws DatosInvalidosException,
                   RegistroNoEncontradoException,
                   ReglaNegocioException {
        servicio.eliminarProyecto(id);
    }
}