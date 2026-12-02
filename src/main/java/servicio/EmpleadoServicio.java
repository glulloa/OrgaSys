/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

/**
 *
 * @author liz
 */

import modelo.Empleado;
import modelo.RepositorioMemoria;
import excepciones.DatosInvalidosException;
import excepciones.ReglaNegocioException;
import excepciones.RegistroNoEncontradoException;

public class EmpleadoServicio {

    private RepositorioMemoria<Empleado, Integer> repositorio;

    public EmpleadoServicio() {
        repositorio = new RepositorioMemoria<>();
    }

    public void registrarEmpleado(Empleado empleado)
            throws DatosInvalidosException,
                   ReglaNegocioException {

        if (empleado == null) {
            throw new DatosInvalidosException(
                    "El empleado no puede ser nulo.");
        }

        if (empleado.getNombre() == null
                || empleado.getNombre().trim().isEmpty()) {

            throw new DatosInvalidosException(
                    "El nombre del empleado es obligatorio.");
        }

        if (empleado.getApellido() == null
                || empleado.getApellido().trim().isEmpty()) {

            throw new DatosInvalidosException(
                    "El apellido del empleado es obligatorio.");
        }

        if (empleado.getIdentidad() == null
                || empleado.getIdentidad().trim().isEmpty()) {

            throw new DatosInvalidosException(
                    "La identidad del empleado es obligatoria.");
        }

        if (empleado.getPais() == null
                || empleado.getDepartamento() == null
                || empleado.getCargo() == null) {

            throw new DatosInvalidosException(
                    "El empleado debe tener país, departamento y cargo.");
        }

        if (repositorio.buscarPorId(empleado.getId()) != null) {

            throw new ReglaNegocioException(
                    "Ya existe un empleado con ese ID.");
        }

        repositorio.guardar(empleado);
    }

    public Empleado buscarEmpleado(int id) {
        return repositorio.buscarPorId(id);
    }

    public void actualizarEmpleado(Empleado empleado)
            throws DatosInvalidosException,
                   RegistroNoEncontradoException {

        if (empleado == null) {
            throw new DatosInvalidosException(
                    "El empleado no puede ser nulo.");
        }

        if (repositorio.buscarPorId(empleado.getId()) == null) {

            throw new RegistroNoEncontradoException(
                    "El empleado no existe.");
        }

        if (empleado.getNombre() == null
                || empleado.getNombre().trim().isEmpty()) {

            throw new DatosInvalidosException(
                    "El nombre del empleado es obligatorio.");
        }

        if (empleado.getApellido() == null
                || empleado.getApellido().trim().isEmpty()) {

            throw new DatosInvalidosException(
                    "El apellido del empleado es obligatorio.");
        }

        if (empleado.getIdentidad() == null
                || empleado.getIdentidad().trim().isEmpty()) {

            throw new DatosInvalidosException(
                    "La identidad del empleado es obligatoria.");
        }

        if (empleado.getPais() == null
                || empleado.getDepartamento() == null
                || empleado.getCargo() == null) {

            throw new DatosInvalidosException(
                    "El empleado debe tener país, departamento y cargo.");
        }

        repositorio.actualizar(empleado);
    }

    public void eliminarEmpleado(int id)
            throws RegistroNoEncontradoException {

        if (repositorio.buscarPorId(id) == null) {

            throw new RegistroNoEncontradoException(
                    "El empleado no existe.");
        }

        repositorio.eliminar(id);
    }
}
