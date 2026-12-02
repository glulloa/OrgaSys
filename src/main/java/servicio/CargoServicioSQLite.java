/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

/**
 *
 * @author liz
 */

import dao.CargoDAO;
import modelo.Cargo;
import excepciones.DatosInvalidosException;
import excepciones.RegistroNoEncontradoException;
import excepciones.ReglaNegocioException;

import java.util.List;

public class CargoServicioSQLite {

    private final CargoDAO cargoDAO;

    public CargoServicioSQLite() {
        cargoDAO = new CargoDAO();
    }

    public void registrarCargo(Cargo cargo)
            throws DatosInvalidosException,
                   ReglaNegocioException {

        validarCargo(cargo);

        boolean registrado = cargoDAO.insertar(cargo);

        if (!registrado) {
            throw new ReglaNegocioException(
                    "No se pudo registrar el cargo.");
        }
    }

    public Cargo buscarCargo(int id)
            throws DatosInvalidosException,
                   RegistroNoEncontradoException {

        if (id <= 0) {
            throw new DatosInvalidosException(
                    "El ID del cargo debe ser válido.");
        }

        Cargo cargo = cargoDAO.buscarPorId(id);

        if (cargo == null) {
            throw new RegistroNoEncontradoException(
                    "El cargo no existe.");
        }

        return cargo;
    }

    public List<Cargo> listarCargos() {
        return cargoDAO.listarTodos();
    }

    public void actualizarCargo(Cargo cargo)
            throws DatosInvalidosException,
                   RegistroNoEncontradoException,
                   ReglaNegocioException {

        validarCargo(cargo);

        if (cargo.getId() <= 0) {
            throw new DatosInvalidosException(
                    "El ID del cargo debe ser válido.");
        }

        if (cargoDAO.buscarPorId(cargo.getId()) == null) {
            throw new RegistroNoEncontradoException(
                    "El cargo no existe.");
        }

        boolean actualizado = cargoDAO.actualizar(cargo);

        if (!actualizado) {
            throw new ReglaNegocioException(
                    "No se pudo actualizar el cargo.");
        }
    }

    public void eliminarCargo(int id)
            throws DatosInvalidosException,
                   RegistroNoEncontradoException,
                   ReglaNegocioException {

        if (id <= 0) {
            throw new DatosInvalidosException(
                    "El ID del cargo debe ser válido.");
        }

        if (cargoDAO.buscarPorId(id) == null) {
            throw new RegistroNoEncontradoException(
                    "El cargo no existe.");
        }

        if (cargoDAO.tieneEmpleados(id)) {
            throw new ReglaNegocioException(
                    "No se puede eliminar el cargo porque "
                    + "tiene empleados asociados.");
        }

        boolean eliminado = cargoDAO.eliminar(id);

        if (!eliminado) {
            throw new ReglaNegocioException(
                    "No se pudo eliminar el cargo.");
        }
    }

    private void validarCargo(Cargo cargo)
            throws DatosInvalidosException {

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
    }
}