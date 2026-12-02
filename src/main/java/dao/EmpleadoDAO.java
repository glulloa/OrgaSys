/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author liz
 */

import conexion.ConexionSQLite;
import modelo.Empleado;
import modelo.EmpleadoPermanente;
import modelo.EmpleadoPorHora;
import modelo.EmpleadoPorComision;
import modelo.Pais;
import modelo.Departamento;
import modelo.Cargo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {

    private PaisDAO paisDAO = new PaisDAO();
    private DepartamentoDAO departamentoDAO = new DepartamentoDAO();
    private CargoDAO cargoDAO = new CargoDAO();

    // =========================================================
    // INSERTAR EMPLEADO CON CONEXIÓN PROPIA
    // =========================================================
    public boolean insertar(Empleado empleado) {

        try (Connection conexion = ConexionSQLite.conectar()) {

            return insertar(conexion, empleado);

        } catch (SQLException e) {

            System.out.println("Error al insertar empleado: "
                    + e.getMessage());

            return false;
        }
    }

    // =========================================================
    // INSERTAR EMPLEADO USANDO CONEXIÓN DE UNA TRANSACCIÓN
    // =========================================================
    public boolean insertar(Connection conexion, Empleado empleado)
            throws SQLException {

        validarEmpleado(empleado);

        String sql = "INSERT INTO Empleado "
                + "(nombre, apellido, identidad, paisId, departamentoId, cargoId, "
                + "tipoEmpleado, salarioMensual, tarifaPorHora, horasMensuales, "
                + "ventasMensuales, porcentajeComision) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            configurarStatement(pstmt, empleado, false);

            int filas = pstmt.executeUpdate();

            if (filas == 0) {
                throw new SQLException(
                        "No se insertó el empleado.");
            }

            // Recuperar ID generado por SQLite
            try (PreparedStatement pstmtID =
                    conexion.prepareStatement("SELECT last_insert_rowid()");
                 ResultSet rsID = pstmtID.executeQuery()) {

                if (rsID.next()) {
                    empleado.setId(rsID.getInt(1));
                }
            }

            System.out.println("Empleado insertado correctamente.");

            return true;
        }
    }

    // =========================================================
    // BUSCAR EMPLEADO POR ID
    // =========================================================
    public Empleado buscarPorId(int id) {

        String sql = "SELECT * FROM Empleado WHERE id = ?";

        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {
                    return convertirResultSetAEmpleado(rs);
                }
            }

        } catch (SQLException e) {

            System.out.println("Error al buscar empleado: "
                    + e.getMessage());
        }

        return null;
    }

    // =========================================================
    // LISTAR TODOS LOS EMPLEADOS
    // =========================================================
    public List<Empleado> listarTodos() {

        List<Empleado> empleados = new ArrayList<>();

        String sql = "SELECT * FROM Empleado ORDER BY id";

        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                Empleado empleado = convertirResultSetAEmpleado(rs);

                if (empleado != null) {
                    empleados.add(empleado);
                }
            }

        } catch (SQLException e) {

            System.out.println("Error al listar empleados: "
                    + e.getMessage());
        }

        return empleados;
    }

    // =========================================================
    // ACTUALIZAR EMPLEADO
    // =========================================================
    public boolean actualizar(Empleado empleado) {

        try {
            validarEmpleado(empleado);
        } catch (SQLException e) {
            System.out.println("Datos inválidos para actualizar empleado: "
                    + e.getMessage());
            return false;
        }

        if (empleado.getId() <= 0) {
            System.out.println("Error al actualizar empleado: ID inválido.");
            return false;
        }

        String sql = "UPDATE Empleado SET "
                + "nombre = ?, "
                + "apellido = ?, "
                + "identidad = ?, "
                + "paisId = ?, "
                + "departamentoId = ?, "
                + "cargoId = ?, "
                + "tipoEmpleado = ?, "
                + "salarioMensual = ?, "
                + "tarifaPorHora = ?, "
                + "horasMensuales = ?, "
                + "ventasMensuales = ?, "
                + "porcentajeComision = ? "
                + "WHERE id = ?";

        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            configurarStatement(pstmt, empleado, true);

            int filas = pstmt.executeUpdate();

            if (filas > 0) {

                System.out.println(
                        "Empleado actualizado correctamente.");

                return true;

            } else {

                System.out.println(
                        "No se encontró el empleado para actualizar.");

                return false;
            }

        } catch (SQLException e) {

            System.out.println("Error al actualizar empleado: "
                    + e.getMessage());

            return false;
        }
    }

    // =========================================================
    // ELIMINAR EMPLEADO
    // =========================================================
    public boolean eliminar(int id) {

        String sql = "DELETE FROM Empleado WHERE id = ?";

        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int filas = pstmt.executeUpdate();

            if (filas > 0) {

                System.out.println("Empleado eliminado correctamente.");
                return true;

            } else {

                System.out.println(
                        "No se encontró el empleado para eliminar.");

                return false;
            }

        } catch (SQLException e) {

            System.out.println("Error al eliminar empleado: "
                    + e.getMessage());

            return false;
        }
    }

    // =========================================================
    // VALIDAR DATOS DEL EMPLEADO ANTES DE GUARDAR
    // =========================================================
    private void validarEmpleado(Empleado empleado) throws SQLException {

        if (empleado == null) {
            throw new SQLException("El empleado no puede ser null.");
        }

        if (empleado.getNombre() == null
                || empleado.getNombre().isBlank()) {
            throw new SQLException("El nombre es obligatorio.");
        }

        if (empleado.getApellido() == null
                || empleado.getApellido().isBlank()) {
            throw new SQLException("El apellido es obligatorio.");
        }

        if (empleado.getIdentidad() == null
                || empleado.getIdentidad().isBlank()) {
            throw new SQLException("La identidad es obligatoria.");
        }

        if (empleado.getPais() == null
                || empleado.getPais().getId() <= 0) {
            throw new SQLException("Debe seleccionar un país válido.");
        }

        if (empleado.getDepartamento() == null
                || empleado.getDepartamento().getId() <= 0) {
            throw new SQLException("Debe seleccionar un departamento válido.");
        }

        if (empleado.getCargo() == null
                || empleado.getCargo().getId() <= 0) {
            throw new SQLException("Debe seleccionar un cargo válido.");
        }

        if (!(empleado instanceof EmpleadoPermanente)
                && !(empleado instanceof EmpleadoPorHora)
                && !(empleado instanceof EmpleadoPorComision)) {
            throw new SQLException("Tipo de empleado desconocido.");
        }

        if (empleado instanceof EmpleadoPermanente) {
            double salario = ((EmpleadoPermanente) empleado)
                    .getSalarioMensual();
            validarValorNoNegativo(salario, "salario mensual");

        } else if (empleado instanceof EmpleadoPorHora) {
            EmpleadoPorHora porHora = (EmpleadoPorHora) empleado;
            validarValorNoNegativo(porHora.getTarifaPorHora(),
                    "tarifa por hora");
            validarValorNoNegativo(porHora.getHorasMensuales(),
                    "horas mensuales");

        } else if (empleado instanceof EmpleadoPorComision) {
            EmpleadoPorComision porComision =
                    (EmpleadoPorComision) empleado;
            validarValorNoNegativo(porComision.getSalarioBase(),
                    "salario base");
            validarValorNoNegativo(porComision.getVentasMensuales(),
                    "ventas mensuales");
            validarValorNoNegativo(porComision.getPorcentajeComision(),
                    "porcentaje de comisión");
        }
    }

    private void validarValorNoNegativo(double valor, String campo)
            throws SQLException {
        if (!Double.isFinite(valor) || valor < 0) {
            throw new SQLException("El valor de " + campo
                    + " debe ser un número válido y no negativo.");
        }
    }

    // =========================================================
    // CONFIGURAR DATOS DEL EMPLEADO
    // =========================================================
    private void configurarStatement(
            PreparedStatement pstmt,
            Empleado empleado,
            boolean esActualizar) throws SQLException {

        validarEmpleado(empleado);

        pstmt.setString(1, empleado.getNombre().trim());
        pstmt.setString(2, empleado.getApellido().trim());
        pstmt.setString(3, empleado.getIdentidad().trim());

        pstmt.setInt(4, empleado.getPais().getId());
        pstmt.setInt(5, empleado.getDepartamento().getId());
        pstmt.setInt(6, empleado.getCargo().getId());

        // Tipo de empleado
        if (empleado instanceof EmpleadoPermanente) {

            pstmt.setString(7, "PERMANENTE");

        } else if (empleado instanceof EmpleadoPorHora) {

            pstmt.setString(7, "POR_HORA");

        } else if (empleado instanceof EmpleadoPorComision) {

            pstmt.setString(7, "POR_COMISION");

        } else {

            throw new SQLException(
                    "Tipo de empleado desconocido.");
        }

        // Valores específicos por tipo
        double salarioMensual = 0;
        double tarifaPorHora = 0;
        double horasMensuales = 0;
        double ventasMensuales = 0;
        double porcentajeComision = 0;

        if (empleado instanceof EmpleadoPermanente) {

            EmpleadoPermanente permanente =
                    (EmpleadoPermanente) empleado;

            salarioMensual = permanente.getSalarioMensual();

        } else if (empleado instanceof EmpleadoPorHora) {

            EmpleadoPorHora porHora =
                    (EmpleadoPorHora) empleado;

            tarifaPorHora = porHora.getTarifaPorHora();
            horasMensuales = porHora.getHorasMensuales();

        } else if (empleado instanceof EmpleadoPorComision) {

            EmpleadoPorComision porComision =
                    (EmpleadoPorComision) empleado;

            salarioMensual = porComision.getSalarioBase();
            ventasMensuales = porComision.getVentasMensuales();
            porcentajeComision = porComision.getPorcentajeComision();
        }

        pstmt.setDouble(8, salarioMensual);
        pstmt.setDouble(9, tarifaPorHora);
        pstmt.setDouble(10, horasMensuales);
        pstmt.setDouble(11, ventasMensuales);
        pstmt.setDouble(12, porcentajeComision);

        if (esActualizar) {
            pstmt.setInt(13, empleado.getId());
        }
    }

    // =========================================================
    // CONVERTIR FILA DE SQLITE A OBJETO EMPLEADO
    // =========================================================
    private Empleado convertirResultSetAEmpleado(ResultSet rs)
            throws SQLException {

        int id = rs.getInt("id");
        String nombre = rs.getString("nombre");
        String apellido = rs.getString("apellido");
        String identidad = rs.getString("identidad");

        int paisId = rs.getInt("paisId");
        int departamentoId = rs.getInt("departamentoId");
        int cargoId = rs.getInt("cargoId");

        Pais pais = paisDAO.buscarPorId(paisId);

        Departamento departamento =
                departamentoDAO.buscarPorId(departamentoId);

        Cargo cargo = cargoDAO.buscarPorId(cargoId);

        String tipo = rs.getString("tipoEmpleado");

        Empleado empleado;

        switch (tipo) {

            case "PERMANENTE":

                EmpleadoPermanente permanente =
                        new EmpleadoPermanente();

                permanente.setSalarioMensual(
                        rs.getDouble("salarioMensual"));

                empleado = permanente;
                break;

            case "POR_HORA":

                EmpleadoPorHora porHora =
                        new EmpleadoPorHora();

                porHora.setTarifaPorHora(
                        rs.getDouble("tarifaPorHora"));

                porHora.setHorasMensuales(
                        rs.getDouble("horasMensuales"));

                empleado = porHora;
                break;

            case "POR_COMISION":

                EmpleadoPorComision porComision =
                        new EmpleadoPorComision();

                porComision.setSalarioBase(
                        rs.getDouble("salarioMensual"));

                porComision.setVentasMensuales(
                        rs.getDouble("ventasMensuales"));

                porComision.setPorcentajeComision(
                        rs.getDouble("porcentajeComision"));

                empleado = porComision;
                break;

            default:

                System.out.println(
                        "Tipo de empleado desconocido: " + tipo);

                return null;
        }

        // Datos heredados de Persona
        empleado.setId(id);
        empleado.setNombre(nombre);
        empleado.setApellido(apellido);
        empleado.setIdentidad(identidad);

        // Relaciones
        empleado.setPais(pais);
        empleado.setDepartamento(departamento);
        empleado.setCargo(cargo);

        return empleado;
    }
// =========================================================
// CALCULAR TOTAL DE SALARIOS DEL DEPARTAMENTO
// =========================================================
public double calcularTotalSalariosDepartamento(
        Integer departamentoId,
        int empleadoIdExcluir) {

    try (Connection conexion = ConexionSQLite.conectar()) {

        return calcularTotalSalariosDepartamento(
                conexion,
                departamentoId,
                empleadoIdExcluir);

    } catch (SQLException e) {

        System.out.println(
                "Error al calcular total de salarios del departamento: "
                + e.getMessage());

        throw new RuntimeException(
                "No se pudo calcular el total de salarios.", e);
    }
}

// =========================================================
// CALCULAR SALARIOS USANDO CONEXIÓN DE UNA TRANSACCIÓN
// =========================================================
public double calcularTotalSalariosDepartamento(
        Connection conexion,
        Integer departamentoId,
        int empleadoIdExcluir) throws SQLException {

    String sql = "SELECT SUM("
            + "CASE "
            + "WHEN tipoEmpleado = 'PERMANENTE' "
            + "THEN salarioMensual "

            + "WHEN tipoEmpleado = 'POR_HORA' "
            + "THEN (MIN(horasMensuales, 160) * tarifaPorHora) "
            + "+ (MAX(horasMensuales - 160, 0) "
            + "* tarifaPorHora * 1.5) "

            + "WHEN tipoEmpleado = 'POR_COMISION' "
            + "THEN salarioMensual "
            + "+ (ventasMensuales * porcentajeComision) "

            + "ELSE 0 "
            + "END) "

            + "FROM Empleado "
            + "WHERE departamentoId = ? "
            + "AND id <> ?";

    try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {

        pstmt.setInt(1, departamentoId);
        pstmt.setInt(2, empleadoIdExcluir);

        try (ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble(1);
            }
        }
    }

    return 0;
}
}