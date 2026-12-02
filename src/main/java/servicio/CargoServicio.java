/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

/**
 *
 * @author liz
 */

import modelo.Cargo;
import modelo.RepositorioMemoria;
import excepciones.DatosInvalidosException;
import excepciones.ReglaNegocioException;
import excepciones.RegistroNoEncontradoException;

public class CargoServicio {

    private RepositorioMemoria<Cargo, Integer> repositorio;

    public CargoServicio() {
        repositorio = new RepositorioMemoria<>();
    }

    public void registrarCargo(Cargo cargo)
            throws DatosInvalidosException, ReglaNegocioException {

        if (cargo == null) {
            throw new DatosInvalidosException(
                    "El cargo no puede ser nulo.");
        }

        if (cargo.getNombre() == null
                || cargo.getNombre().trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "El nombre del cargo es obligatorio.");
        }

        if (cargo.getSalarioBase() <= 0) {
            throw new DatosInvalidosException(
                    "El salario base debe ser mayor que cero.");
        }

        if (repositorio.buscarPorId(cargo.getId()) != null) {
            throw new ReglaNegocioException(
                    "Ya existe un cargo con ese ID.");
        }

        repositorio.guardar(cargo);
    }

    public Cargo buscarCargo(int id) {
        return repositorio.buscarPorId(id);
    }

    public void actualizarCargo(Cargo cargo)
            throws DatosInvalidosException, RegistroNoEncontradoException {

        if (cargo == null) {
            throw new DatosInvalidosException(
                    "El cargo no puede ser nulo.");
        }

        if (repositorio.buscarPorId(cargo.getId()) == null) {
            throw new RegistroNoEncontradoException(
                    "El cargo no existe.");
        }

        if (cargo.getNombre() == null
                || cargo.getNombre().trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "El nombre del cargo es obligatorio.");
        }

        if (cargo.getSalarioBase() <= 0) {
            throw new DatosInvalidosException(
                    "El salario base debe ser mayor que cero.");
        }

        repositorio.actualizar(cargo);
    }

    public void eliminarCargo(int id)
            throws RegistroNoEncontradoException {

        if (repositorio.buscarPorId(id) == null) {
            throw new RegistroNoEncontradoException(
                    "El cargo no existe.");
        }

        repositorio.eliminar(id);
    }
}

