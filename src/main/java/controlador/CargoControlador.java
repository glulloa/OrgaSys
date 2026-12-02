/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author liz
 */

import modelo.Cargo;
import servicio.CargoServicioSQLite;
import excepciones.DatosInvalidosException;
import excepciones.RegistroNoEncontradoException;
import excepciones.ReglaNegocioException;
import java.util.List;

/**
 * Controlador del módulo de cargos.
 * Coordina las acciones de la vista con el servicio.
 */
public class CargoControlador {

    private final CargoServicioSQLite servicio;

    public CargoControlador() {
        this.servicio = new CargoServicioSQLite();
    }

    // REGISTRAR
    public void registrarCargo(Cargo cargo)
            throws DatosInvalidosException,
                   ReglaNegocioException {
        servicio.registrarCargo(cargo);
    }

    // LISTAR
    public List<Cargo> listarCargos() {
        return servicio.listarCargos();
    }

    // ACTUALIZAR
    public void actualizarCargo(Cargo cargo)
            throws DatosInvalidosException,
                   RegistroNoEncontradoException,
                   ReglaNegocioException {
        servicio.actualizarCargo(cargo);
    }

    // ELIMINAR
    public void eliminarCargo(int id)
            throws DatosInvalidosException,
                   RegistroNoEncontradoException,
                   ReglaNegocioException {
        servicio.eliminarCargo(id);
    }
}