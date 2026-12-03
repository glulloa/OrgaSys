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
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import dao.EmpleadoDAO;
import dao.DepartamentoDAO;
import dao.AsignacionDAO;

import modelo.Empleado;
import modelo.EmpleadoPermanente;
import modelo.EmpleadoPorHora;
import modelo.EmpleadoPorComision;
import modelo.Departamento;
import modelo.Proyecto;
import modelo.Asignacion;

import excepciones.DatosInvalidosException;
import excepciones.ReglaNegocioException;
import excepciones.RegistroNoEncontradoException;

import conexion.ConexionSQLite;

import java.sql.Connection;
import java.sql.SQLException;

public class EmpleadoServicioSQLite {

    private EmpleadoDAO empleadoDAO;
    private DepartamentoDAO departamentoDAO;
    private AsignacionDAO asignacionDAO;

    public EmpleadoServicioSQLite() {
        empleadoDAO = new EmpleadoDAO();
        departamentoDAO = new DepartamentoDAO();
        asignacionDAO = new AsignacionDAO();
    }

    // =========================================================
    // REGISTRAR EMPLEADO CON TRANSACCIÓN
    // =========================================================
    public void registrarEmpleado(Empleado empleado)
            throws DatosInvalidosException, ReglaNegocioException {
        registrarEmpleado(empleado, null, 0);
    }

    // Registra empleado y, si se seleccionó proyecto, su primera asignación
    // dentro de una única transacción SQLite. Proyecto null = sin asignación.
    public void registrarEmpleado(Empleado empleado, Proyecto proyecto, double horasSemanales)
            throws DatosInvalidosException, ReglaNegocioException {

        validarEmpleado(empleado);
        if (proyecto != null) {
            if (proyecto.getId() <= 0) {
                throw new DatosInvalidosException("Selecciona un proyecto válido.");
            }
            if (!Double.isFinite(horasSemanales) || horasSemanales <= 0 || horasSemanales > 40) {
                throw new DatosInvalidosException("Las horas semanales deben ser mayores que cero y no superar 40.");
            }
        }

        try (Connection conexion = ConexionSQLite.conectar()) {
            conexion.setAutoCommit(false);
            try {
                validarPresupuestoDepartamento(conexion, empleado, 0);

                if (!empleadoDAO.insertar(conexion, empleado)) {
                    throw new SQLException("No se pudo insertar el empleado.");
                }

                if (proyecto != null) {
                    Asignacion primeraAsignacion = new Asignacion(
                            0, empleado, proyecto, horasSemanales);
                    asignacionDAO.insertar(conexion, primeraAsignacion);
                }

                conexion.commit();
                System.out.println("Empleado y asignación registrados. Transacción confirmada.");

            } catch (ReglaNegocioException | SQLException e) {
                try {
                    conexion.rollback();
                    System.out.println("Transacción revertida (ROLLBACK).");
                } catch (SQLException rollbackEx) {
                    e.addSuppressed(rollbackEx);
                }
                if (e instanceof ReglaNegocioException) {
                    throw (ReglaNegocioException) e;
                }
                throw new ReglaNegocioException(
                        "No se pudo registrar el empleado y su asignación. "
                        + "La transacción fue revertida: " + e.getMessage());
            }
        } catch (SQLException e) {
            throw new ReglaNegocioException(
                    "Error de conexión o transacción SQLite: " + e.getMessage());
        }
    }

    // =========================================================
    // BUSCAR EMPLEADO
    // =========================================================
    public Empleado buscarEmpleado(int id)
            throws RegistroNoEncontradoException {

        Empleado empleado = empleadoDAO.buscarPorId(id);

        if (empleado == null) {
            throw new RegistroNoEncontradoException(
                    "El empleado no existe.");
        }

        return empleado;
    }

    // =========================================================
    // LISTAR EMPLEADOS
    // =========================================================
    public java.util.List<Empleado> listarEmpleados() {
        return empleadoDAO.listarTodos();
    }

    // =========================================================
    // ACTUALIZAR EMPLEADO
    // =========================================================
    public void actualizarEmpleado(Empleado empleado)
            throws DatosInvalidosException,
                   RegistroNoEncontradoException,
                   ReglaNegocioException {

        validarEmpleado(empleado);

        if (empleadoDAO.buscarPorId(empleado.getId()) == null) {
            throw new RegistroNoEncontradoException(
                    "El empleado no existe.");
        }

        // Validar presupuesto excluyendo al empleado actual
        validarPresupuestoDepartamento(
                empleado,
                empleado.getId());

        boolean actualizado = empleadoDAO.actualizar(empleado);

        if (!actualizado) {
            throw new ReglaNegocioException(
                    "No se pudo actualizar el empleado en SQLite.");
        }
    }

    // =========================================================
    // ELIMINAR EMPLEADO
    // =========================================================
    public void eliminarEmpleado(int id)
            throws RegistroNoEncontradoException,
                   ReglaNegocioException {

        if (empleadoDAO.buscarPorId(id) == null) {
            throw new RegistroNoEncontradoException(
                    "El empleado no existe.");
        }

        boolean eliminado = empleadoDAO.eliminar(id);

        if (!eliminado) {
            throw new ReglaNegocioException(
                    "No se pudo eliminar el empleado de SQLite.");
        }
    }

    // =========================================================
    // VALIDAR PRESUPUESTO CON CONEXIÓN TRANSACCIONAL
    // =========================================================
    private void validarPresupuestoDepartamento(
            Connection conexion,
            Empleado empleado,
            int empleadoIdExcluir)
            throws ReglaNegocioException,
                   SQLException {

        Departamento departamento =
                departamentoDAO.buscarPorId(
                        conexion, empleado.getDepartamento().getId());

        if (departamento == null) {
            throw new ReglaNegocioException(
                    "El departamento del empleado no existe.");
        }

        double salariosActuales =
                empleadoDAO.calcularTotalSalariosDepartamento(
                        conexion,
                        departamento.getId(),
                        empleadoIdExcluir);

        double salarioNuevo =
                calcularSalarioParaPresupuesto(empleado);

        double totalProyectado =
                salariosActuales + salarioNuevo;

        if (totalProyectado > departamento.getPresupuesto()) {

            throw new ReglaNegocioException(
                    "No se puede guardar el empleado.\n"
                    + "El presupuesto del departamento sería excedido.\n\n"
                    + "Presupuesto: L. "
                    + departamento.getPresupuesto()
                    + "\nSalarios actuales: L. "
                    + salariosActuales
                    + "\nSalario del empleado: L. "
                    + salarioNuevo
                    + "\nTotal proyectado: L. "
                    + totalProyectado);
        }
    }

    // =========================================================
    // VALIDAR PRESUPUESTO PARA ACTUALIZACIÓN
    // =========================================================
    private void validarPresupuestoDepartamento(
            Empleado empleado,
            int empleadoIdExcluir)
            throws ReglaNegocioException {

        Departamento departamento =
                departamentoDAO.buscarPorId(
                        empleado.getDepartamento().getId());

        if (departamento == null) {
            throw new ReglaNegocioException(
                    "El departamento del empleado no existe.");
        }

        double salariosActuales =
                empleadoDAO.calcularTotalSalariosDepartamento(
                        departamento.getId(),
                        empleadoIdExcluir);

        double salarioNuevo =
                calcularSalarioParaPresupuesto(empleado);

        double totalProyectado =
                salariosActuales + salarioNuevo;

        if (totalProyectado > departamento.getPresupuesto()) {

            throw new ReglaNegocioException(
                    "No se puede guardar el empleado.\n"
                    + "El presupuesto del departamento sería excedido.\n\n"
                    + "Presupuesto: L. "
                    + departamento.getPresupuesto()
                    + "\nSalarios actuales: L. "
                    + salariosActuales
                    + "\nSalario del empleado: L. "
                    + salarioNuevo
                    + "\nTotal proyectado: L. "
                    + totalProyectado);
        }
    }

    // =========================================================
    // CALCULAR SALARIO PARA VALIDAR PRESUPUESTO
    // =========================================================
    private double calcularSalarioParaPresupuesto(
            Empleado empleado) {

        if (empleado instanceof EmpleadoPermanente) {

            EmpleadoPermanente permanente =
                    (EmpleadoPermanente) empleado;

            return permanente.getSalarioMensual();

        } else if (empleado instanceof EmpleadoPorHora) {

            EmpleadoPorHora porHora =
                    (EmpleadoPorHora) empleado;

            double horas = porHora.getHorasMensuales();
            double tarifa = porHora.getTarifaPorHora();

            double horasRegulares = Math.min(horas, 160);
            double horasExtra = Math.max(horas - 160, 0);

            return (horasRegulares * tarifa)
                    + (horasExtra * tarifa * 1.5);

        } else if (empleado instanceof EmpleadoPorComision) {

            EmpleadoPorComision porComision =
                    (EmpleadoPorComision) empleado;

            return porComision.getSalarioBase()
                    + (porComision.getVentasMensuales()
                    * porComision.getPorcentajeComision());
        }

        return 0;
    }

    // =========================================================
    // VALIDACIONES
    // =========================================================
    private void validarEmpleado(Empleado empleado)
            throws DatosInvalidosException {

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
                    "El empleado debe tener pais, departamento y cargo.");
        }
    }
}