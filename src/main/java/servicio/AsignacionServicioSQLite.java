/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

/**
 *
 * @author liz
 */

import dao.AsignacionDAO;
import modelo.Asignacion;

import excepciones.DatosInvalidosException;
import excepciones.RegistroNoEncontradoException;
import excepciones.ReglaNegocioException;

import java.util.List;

public class AsignacionServicioSQLite {

    private final AsignacionDAO asignacionDAO;

    public AsignacionServicioSQLite() {
        this.asignacionDAO = new AsignacionDAO();
    }

    // REGISTRAR ASIGNACION
    public void registrarAsignacion(Asignacion asignacion)
            throws DatosInvalidosException,
                   ReglaNegocioException {

        validarAsignacion(asignacion);

        // Validar que no exista el mismo empleado
        // en el mismo proyecto
        validarDuplicado(asignacion, -1);

        boolean registrada = asignacionDAO.insertar(asignacion);

        if (!registrada) {
            throw new ReglaNegocioException(
                    "No se pudo registrar la asignación. "
                    + "Verifique las horas semanales "
                    + "o las reglas de asignación.");
        }
    }

    // BUSCAR ASIGNACION
    public Asignacion buscarAsignacion(int id)
            throws DatosInvalidosException,
                   RegistroNoEncontradoException {

        if (id <= 0) {
            throw new DatosInvalidosException(
                    "El ID de la asignación debe ser válido.");
        }

        Asignacion asignacion =
                asignacionDAO.buscarPorId(id);

        if (asignacion == null) {
            throw new RegistroNoEncontradoException(
                    "No se encontró la asignación con ID: " + id);
        }

        return asignacion;
    }

    // LISTAR ASIGNACIONES
    public List<Asignacion> listarAsignaciones() {
        return asignacionDAO.listarTodos();
    }

    // ACTUALIZAR ASIGNACION
    public void actualizarAsignacion(Asignacion asignacion)
            throws DatosInvalidosException,
                   RegistroNoEncontradoException,
                   ReglaNegocioException {

        validarAsignacion(asignacion);

        if (asignacion.getId() <= 0) {
            throw new DatosInvalidosException(
                    "El ID de la asignación debe ser válido.");
        }

        Asignacion existente =
                asignacionDAO.buscarPorId(asignacion.getId());

        if (existente == null) {
            throw new RegistroNoEncontradoException(
                    "La asignación que intenta actualizar no existe.");
        }

        // Validar duplicados excluyendo la asignación actual
        validarDuplicado(asignacion, asignacion.getId());

        boolean actualizada =
                asignacionDAO.actualizar(asignacion);

        if (!actualizada) {
            throw new ReglaNegocioException(
                    "No se pudo actualizar la asignación. "
                    + "Verifique las horas semanales "
                    + "y las reglas de asignación.");
        }
    }

    // ELIMINAR ASIGNACION
    public void eliminarAsignacion(int id)
            throws DatosInvalidosException,
                   RegistroNoEncontradoException,
                   ReglaNegocioException {

        if (id <= 0) {
            throw new DatosInvalidosException(
                    "El ID de la asignación debe ser válido.");
        }

        Asignacion existente =
                asignacionDAO.buscarPorId(id);

        if (existente == null) {
            throw new RegistroNoEncontradoException(
                    "La asignación que intenta eliminar no existe.");
        }

        boolean eliminada =
                asignacionDAO.eliminar(id);

        if (!eliminada) {
            throw new ReglaNegocioException(
                    "No se pudo eliminar la asignación.");
        }
    }

    // VALIDAR QUE NO EXISTA EL MISMO EMPLEADO
    // EN EL MISMO PROYECTO
    private void validarDuplicado(
            Asignacion asignacion,
            int idExcluir)
            throws ReglaNegocioException {

        List<Asignacion> asignaciones =
                asignacionDAO.listarTodos();

        for (Asignacion existente : asignaciones) {

            // Si estamos actualizando,
            // ignorar la asignación actual
            if (existente.getId() == idExcluir) {
                continue;
            }

            boolean mismoEmpleado =
                    existente.getEmpleado().getId()
                    == asignacion.getEmpleado().getId();

            boolean mismoProyecto =
                    existente.getProyecto().getId()
                    == asignacion.getProyecto().getId();

            if (mismoEmpleado && mismoProyecto) {
                throw new ReglaNegocioException(
                        "Este empleado ya está asignado "
                        + "a este proyecto.");
            }
        }
    }

    // VALIDACIONES GENERALES
    private void validarAsignacion(Asignacion asignacion)
            throws DatosInvalidosException,
                   ReglaNegocioException {

        if (asignacion == null) {
            throw new DatosInvalidosException(
                    "La asignación no puede ser nula.");
        }

        if (asignacion.getEmpleado() == null) {
            throw new DatosInvalidosException(
                    "Debe seleccionar un empleado.");
        }

        if (asignacion.getProyecto() == null) {
            throw new DatosInvalidosException(
                    "Debe seleccionar un proyecto.");
        }

        if (asignacion.getHorasSemanales() <= 0) {
            throw new DatosInvalidosException(
                    "Las horas semanales deben ser mayores que cero.");
        }

        if (asignacion.getHorasSemanales() > 40) {
            throw new ReglaNegocioException(
                    "Una asignación no puede superar "
                    + "40 horas semanales.");
        }
    }
}