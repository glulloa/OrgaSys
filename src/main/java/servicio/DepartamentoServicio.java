/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

/**
 *
 * @author liz
 */

import modelo.Departamento;
import modelo.RepositorioMemoria;
import excepciones.DatosInvalidosException;
import excepciones.ReglaNegocioException;
import excepciones.RegistroNoEncontradoException;

public class DepartamentoServicio {

    private RepositorioMemoria<Departamento, Integer> repositorio;

    public DepartamentoServicio() {
        repositorio = new RepositorioMemoria<>();
    }

    public void registrarDepartamento(Departamento departamento)
            throws DatosInvalidosException, ReglaNegocioException {

        if (departamento == null) {
            throw new DatosInvalidosException(
                    "El departamento no puede ser nulo.");
        }

        if (departamento.getNombre() == null
                || departamento.getNombre().trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "El nombre del departamento es obligatorio.");
        }

        if (departamento.getPresupuesto() <= 0) {
            throw new DatosInvalidosException(
                    "El presupuesto debe ser mayor que cero.");
        }

        if (repositorio.buscarPorId(departamento.getId()) != null) {
            throw new ReglaNegocioException(
                    "Ya existe un departamento con ese ID.");
        }

        repositorio.guardar(departamento);
    }

    public Departamento buscarDepartamento(int id) {
        return repositorio.buscarPorId(id);
    }

    public void actualizarDepartamento(Departamento departamento)
            throws DatosInvalidosException, RegistroNoEncontradoException {

        if (departamento == null) {
            throw new DatosInvalidosException(
                    "El departamento no puede ser nulo.");
        }

        if (repositorio.buscarPorId(departamento.getId()) == null) {
            throw new RegistroNoEncontradoException(
                    "El departamento no existe.");
        }

        if (departamento.getNombre() == null
                || departamento.getNombre().trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "El nombre del departamento es obligatorio.");
        }

        if (departamento.getPresupuesto() <= 0) {
            throw new DatosInvalidosException(
                    "El presupuesto debe ser mayor que cero.");
        }

        repositorio.actualizar(departamento);
    }

    public void eliminarDepartamento(int id)
            throws RegistroNoEncontradoException {

        if (repositorio.buscarPorId(id) == null) {
            throw new RegistroNoEncontradoException(
                    "El departamento no existe.");
        }

        repositorio.eliminar(id);
    }
}

