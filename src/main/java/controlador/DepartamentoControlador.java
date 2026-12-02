/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author liz
 */

import modelo.Departamento;
import servicio.DepartamentoServicioSQLite;
import excepciones.DatosInvalidosException;
import excepciones.RegistroNoEncontradoException;
import excepciones.ReglaNegocioException;
import java.util.List;

/**
 * Controlador del módulo de departamentos.
 * Coordina la vista con el servicio.
 */
public class DepartamentoControlador {

    private final DepartamentoServicioSQLite servicio;

    public DepartamentoControlador() {
        this.servicio = new DepartamentoServicioSQLite();
    }

    // REGISTRAR
    public void registrarDepartamento(Departamento departamento)
            throws DatosInvalidosException,
                   ReglaNegocioException {
        servicio.registrarDepartamento(departamento);
    }

    // LISTAR
    public List<Departamento> listarDepartamentos() {
        return servicio.listarDepartamentos();
    }

    // ACTUALIZAR
    public void actualizarDepartamento(Departamento departamento)
            throws DatosInvalidosException,
                   RegistroNoEncontradoException,
                   ReglaNegocioException {
        servicio.actualizarDepartamento(departamento);
    }

    // ELIMINAR
    public void eliminarDepartamento(int id)
            throws RegistroNoEncontradoException,
                   ReglaNegocioException {
        servicio.eliminarDepartamento(id);
    }
}