/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

/**
 *
 * @author liz
 */

import dao.ProyectoDAO;
import dao.AsignacionDAO;
import modelo.Proyecto;

import excepciones.DatosInvalidosException;
import excepciones.RegistroNoEncontradoException;
import excepciones.ReglaNegocioException;

import java.time.LocalDate;
import java.util.List;

public class ProyectoServicioSQLite {

    private final ProyectoDAO proyectoDAO;
    private final AsignacionDAO asignacionDAO;

public ProyectoServicioSQLite() {
    this.proyectoDAO = new ProyectoDAO();
    this.asignacionDAO = new AsignacionDAO();
    }

    // REGISTRAR PROYECTO
    public void registrarProyecto(Proyecto proyecto)
            throws DatosInvalidosException,
                   ReglaNegocioException {

        validarProyecto(proyecto);

        boolean registrado = proyectoDAO.insertar(proyecto);

        if (!registrado) {
            throw new ReglaNegocioException(
                    "No se pudo registrar el proyecto.");
        }
    }

    // BUSCAR PROYECTO
    public Proyecto buscarProyecto(int id)
            throws DatosInvalidosException,
                   RegistroNoEncontradoException {

        if (id <= 0) {
            throw new DatosInvalidosException(
                    "El ID del proyecto debe ser válido.");
        }

        Proyecto proyecto = proyectoDAO.buscarPorId(id);

        if (proyecto == null) {
            throw new RegistroNoEncontradoException(
                    "No se encontró el proyecto con ID: " + id);
        }

        return proyecto;
    }

    // LISTAR PROYECTOS
    public List<Proyecto> listarProyectos() {
        return proyectoDAO.listarTodos();
    }

    // ACTUALIZAR PROYECTO
    public void actualizarProyecto(Proyecto proyecto)
            throws DatosInvalidosException,
                   RegistroNoEncontradoException,
                   ReglaNegocioException {

        validarProyecto(proyecto);

        if (proyecto.getId() <= 0) {
            throw new DatosInvalidosException(
                    "El ID del proyecto debe ser válido.");
        }

        Proyecto existente =
                proyectoDAO.buscarPorId(proyecto.getId());

        if (existente == null) {
            throw new RegistroNoEncontradoException(
                    "El proyecto que intenta actualizar no existe.");
        }

        boolean actualizado = proyectoDAO.actualizar(proyecto);

        if (!actualizado) {
            throw new ReglaNegocioException(
                    "No se pudo actualizar el proyecto.");
        }
    }

    // ELIMINAR PROYECTO
// ELIMINAR PROYECTO
public void eliminarProyecto(int id)
        throws DatosInvalidosException,
               RegistroNoEncontradoException,
               ReglaNegocioException {

    if (id <= 0) {
        throw new DatosInvalidosException(
                "El ID del proyecto debe ser válido.");
    }

    Proyecto existente = proyectoDAO.buscarPorId(id);

    if (existente == null) {
        throw new RegistroNoEncontradoException(
                "El proyecto que intenta eliminar no existe.");
    }

    // Verificar si el proyecto tiene empleados asignados
    if (asignacionDAO.tieneAsignacionesProyecto(id)) {

        throw new ReglaNegocioException(
                "No se puede eliminar el proyecto porque "
                + "tiene empleados asignados. "
                + "Elimine primero las asignaciones.");
    }

    boolean eliminado = proyectoDAO.eliminar(id);

    if (!eliminado) {
        throw new ReglaNegocioException(
                "No se pudo eliminar el proyecto.");
    }
}

    // VALIDACIONES
    private void validarProyecto(Proyecto proyecto)
            throws DatosInvalidosException {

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

        LocalDate inicio = proyecto.getInicio();
        LocalDate fin = proyecto.getFin();

        if (inicio != null
                && fin != null
                && fin.isBefore(inicio)) {

            throw new DatosInvalidosException(
                    "La fecha final no puede ser anterior "
                    + "a la fecha inicial.");
        }
    }
}