/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

/**
 *
 * @author liz
 */

import dao.DepartamentoDAO;
import modelo.Departamento;
import java.util.List;

import excepciones.DatosInvalidosException;
import excepciones.ReglaNegocioException;
import excepciones.RegistroNoEncontradoException;

public class DepartamentoServicioSQLite {

    private final DepartamentoDAO departamentoDAO;

    public DepartamentoServicioSQLite() {
        this.departamentoDAO = new DepartamentoDAO();
    }

    // REGISTRAR DEPARTAMENTO
    public void registrarDepartamento(Departamento departamento)
            throws DatosInvalidosException,
                   ReglaNegocioException {

        validarDepartamento(departamento);

        boolean registrado = departamentoDAO.insertar(departamento);

        if (!registrado) {
            throw new ReglaNegocioException(
                    "No se pudo registrar el departamento.");
        }
    }

    // BUSCAR DEPARTAMENTO
    public Departamento buscarDepartamento(int id)
            throws RegistroNoEncontradoException {

        Departamento departamento =
                departamentoDAO.buscarPorId(id);

        if (departamento == null) {
            throw new RegistroNoEncontradoException(
                    "No se encontró el departamento con ID: " + id);
        }

        return departamento;
    }

    // LISTAR DEPARTAMENTOS
    public List<Departamento> listarDepartamentos() {
        return departamentoDAO.listarTodos();
    }

    // ACTUALIZAR DEPARTAMENTO
    public void actualizarDepartamento(Departamento departamento)
            throws DatosInvalidosException,
                   RegistroNoEncontradoException,
                   ReglaNegocioException {

        validarDepartamento(departamento);

        Departamento existente =
                departamentoDAO.buscarPorId(departamento.getId());

        if (existente == null) {
            throw new RegistroNoEncontradoException(
                    "El departamento no existe.");
        }

        boolean actualizado =
                departamentoDAO.actualizar(departamento);

        if (!actualizado) {
            throw new ReglaNegocioException(
                    "No se pudo actualizar el departamento.");
        }
    }

    // ELIMINAR DEPARTAMENTO
    public void eliminarDepartamento(int id)
            throws RegistroNoEncontradoException,
                   ReglaNegocioException {

        Departamento existente =
                departamentoDAO.buscarPorId(id);

        if (existente == null) {
            throw new RegistroNoEncontradoException(
                    "El departamento no existe.");
        }

        // Verificar si tiene empleados asociados
        if (departamentoDAO.tieneEmpleados(id)) {
            throw new ReglaNegocioException(
                    "No se puede eliminar el departamento "
                    + "porque tiene empleados asociados.");
        }

        boolean eliminado = departamentoDAO.eliminar(id);

        if (!eliminado) {
            throw new ReglaNegocioException(
                    "No se pudo eliminar el departamento.");
        }
    }

    // VALIDACIONES
    private void validarDepartamento(Departamento departamento)
            throws DatosInvalidosException {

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
    }
}
