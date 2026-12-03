/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author liz
 */

import modelo.Empleado;
import modelo.Proyecto;
import servicio.EmpleadoServicioSQLite;
import excepciones.DatosInvalidosException;
import excepciones.RegistroNoEncontradoException;
import excepciones.ReglaNegocioException;
import java.util.List;

/**
 * Controlador del módulo de empleados.
 * Coordina las acciones de la vista con el servicio.
 */
public class EmpleadoControlador {

    private final EmpleadoServicioSQLite servicio;

    public EmpleadoControlador() {
        this.servicio = new EmpleadoServicioSQLite();
    }

    // REGISTRAR
    public void registrarEmpleado(Empleado empleado)
            throws DatosInvalidosException,
                   ReglaNegocioException {
        servicio.registrarEmpleado(empleado);
    }

    // REGISTRAR EMPLEADO CON ASIGNACION INICIAL OPCIONAL
    public void registrarEmpleado(Empleado empleado, Proyecto proyecto, double horasSemanales)
            throws DatosInvalidosException, ReglaNegocioException {
        servicio.registrarEmpleado(empleado, proyecto, horasSemanales);
    }

    // BUSCAR
    public Empleado buscarEmpleado(int id)
            throws RegistroNoEncontradoException {
        return servicio.buscarEmpleado(id);
    }

    // LISTAR
    public List<Empleado> listarEmpleados() {
        return servicio.listarEmpleados();
    }

    // ACTUALIZAR
    public void actualizarEmpleado(Empleado empleado)
            throws DatosInvalidosException,
                   RegistroNoEncontradoException,
                   ReglaNegocioException {
        servicio.actualizarEmpleado(empleado);
    }

    // ELIMINAR
    public void eliminarEmpleado(int id)
            throws RegistroNoEncontradoException,
                   ReglaNegocioException {
        servicio.eliminarEmpleado(id);
    }
}