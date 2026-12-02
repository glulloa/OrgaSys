/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

/**
 *
 * @author liz
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt
 * to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java
 * and open the template in the editor.
 */

import java.util.ArrayList;
import java.util.List;
import modelo.Asignacion;
import modelo.RepositorioMemoria;
import excepciones.DatosInvalidosException;
import excepciones.ReglaNegocioException;
import excepciones.RegistroNoEncontradoException;

public class AsignacionServicio {

    private RepositorioMemoria<Asignacion, Integer> repositorio;
    private List<Asignacion> asignaciones;

    public AsignacionServicio() {
        repositorio = new RepositorioMemoria<>();
        asignaciones = new ArrayList<>();
    }

    public void registrarAsignacion(Asignacion asignacion)
            throws DatosInvalidosException, ReglaNegocioException {

        if (asignacion == null) {
            throw new DatosInvalidosException(
                    "La asignacion no puede ser nula.");
        }

        if (asignacion.getEmpleado() == null
                || asignacion.getProyecto() == null) {
            throw new DatosInvalidosException(
                    "Debe indicar empleado y proyecto.");
        }

        if (asignacion.getHorasSemanales() <= 0) {
            throw new DatosInvalidosException(
                    "Las horas semanales deben ser mayores que cero.");
        }

        if (repositorio.buscarPorId(asignacion.getId()) != null) {
            throw new ReglaNegocioException(
                    "Ya existe una asignacion con ese ID.");
        }

        for (Asignacion existente : asignaciones) {

            if (existente.getEmpleado().getId()
                    == asignacion.getEmpleado().getId()
                    && existente.getProyecto().getId()
                    == asignacion.getProyecto().getId()) {

                throw new ReglaNegocioException(
                        "El empleado ya esta asignado a ese proyecto.");
            }
        }

        double horasActuales = 0;

        for (Asignacion existente : asignaciones) {

            if (existente.getEmpleado().getId()
                    == asignacion.getEmpleado().getId()) {

                horasActuales += existente.getHorasSemanales();
            }
        }

        if (horasActuales + asignacion.getHorasSemanales() > 40) {
            throw new ReglaNegocioException(
                    "El empleado no puede superar 40 horas semanales.");
        }

        repositorio.guardar(asignacion);
        asignaciones.add(asignacion);
    }

    public Asignacion buscarAsignacion(int id) {
        return repositorio.buscarPorId(id);
    }

    public List<Asignacion> obtenerAsignaciones() {
        return new ArrayList<>(asignaciones);
    }

    public void eliminarAsignacion(int id)
            throws RegistroNoEncontradoException {

        Asignacion asignacion = repositorio.buscarPorId(id);

        if (asignacion == null) {
            throw new RegistroNoEncontradoException(
                    "La asignacion no existe.");
        }

        repositorio.eliminar(id);
        asignaciones.remove(asignacion);
    }
}
