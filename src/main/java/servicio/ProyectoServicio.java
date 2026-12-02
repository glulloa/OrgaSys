/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

/**
 *
 * @author liz
 */

import modelo.Proyecto;
import modelo.RepositorioMemoria;
import excepciones.DatosInvalidosException;
import excepciones.ReglaNegocioException;
import excepciones.RegistroNoEncontradoException;

public class ProyectoServicio {

    private RepositorioMemoria<Proyecto, Integer> repositorio;

    public ProyectoServicio() {
        repositorio = new RepositorioMemoria<>();
    }

    public void registrarProyecto(Proyecto proyecto)
            throws DatosInvalidosException, ReglaNegocioException {

        if (proyecto == null) {
            throw new DatosInvalidosException(
                    "El proyecto no puede ser nulo.");
        }

        if (proyecto.getNombre() == null
                || proyecto.getNombre().trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "El nombre del proyecto es obligatorio.");
        }

        if (proyecto.getPresupuesto() <= 0) {
            throw new DatosInvalidosException(
                    "El presupuesto debe ser mayor que cero.");
        }

        if (proyecto.getInicio() == null || proyecto.getFin() == null) {
            throw new DatosInvalidosException(
                    "Las fechas de inicio y fin son obligatorias.");
        }

        if (proyecto.getFin().isBefore(proyecto.getInicio())) {
            throw new DatosInvalidosException(
                    "La fecha de fin no puede ser anterior a la de inicio.");
        }

        if (repositorio.buscarPorId(proyecto.getId()) != null) {
            throw new ReglaNegocioException(
                    "Ya existe un proyecto con ese ID.");
        }

        repositorio.guardar(proyecto);
    }

    public Proyecto buscarProyecto(int id) {
        return repositorio.buscarPorId(id);
    }

    public void actualizarProyecto(Proyecto proyecto)
            throws DatosInvalidosException, RegistroNoEncontradoException {

        if (proyecto == null) {
            throw new DatosInvalidosException(
                    "El proyecto no puede ser nulo.");
        }

        if (repositorio.buscarPorId(proyecto.getId()) == null) {
            throw new RegistroNoEncontradoException(
                    "El proyecto no existe.");
        }

        if (proyecto.getNombre() == null
                || proyecto.getNombre().trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "El nombre del proyecto es obligatorio.");
        }

        if (proyecto.getPresupuesto() <= 0) {
            throw new DatosInvalidosException(
                    "El presupuesto debe ser mayor que cero.");
        }

        if (proyecto.getInicio() == null || proyecto.getFin() == null) {
            throw new DatosInvalidosException(
                    "Las fechas de inicio y fin son obligatorias.");
        }

        if (proyecto.getFin().isBefore(proyecto.getInicio())) {
            throw new DatosInvalidosException(
                    "La fecha de fin no puede ser anterior a la de inicio.");
        }

        repositorio.actualizar(proyecto);
    }

    public void eliminarProyecto(int id)
            throws RegistroNoEncontradoException {

        if (repositorio.buscarPorId(id) == null) {
            throw new RegistroNoEncontradoException(
                    "El proyecto no existe.");
        }

        repositorio.eliminar(id);
    }
}

