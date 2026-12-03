/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionSQLite;
import modelo.Asignacion;
import modelo.Empleado;
import modelo.Proyecto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AsignacionDAO {

    private final EmpleadoDAO empleadoDAO = new EmpleadoDAO();
    private final ProyectoDAO proyectoDAO = new ProyectoDAO();

    // INSERTAR ASIGNACION
    public boolean insertar(Asignacion asignacion) {
        if (!validarDatosBasicos(asignacion, 0)) {
            return false;
        }

        String sql = "INSERT INTO Asignacion (empleadoId, proyectoId, horasSemanales) VALUES (?, ?, ?)";

        try (Connection conexion = ConexionSQLite.conectar()) {
            conexion.setAutoCommit(false);
            try {
                if (!validarLimiteHoras(conexion, asignacion, 0)) {
                    conexion.rollback();
                    return false;
                }

                try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
                    pstmt.setInt(1, asignacion.getEmpleado().getId());
                    pstmt.setInt(2, asignacion.getProyecto().getId());
                    pstmt.setDouble(3, asignacion.getHorasSemanales());
                    if (pstmt.executeUpdate() == 0) {
                        throw new SQLException("No se insertó la asignación.");
                    }
                }

                try (PreparedStatement pstmtID = conexion.prepareStatement("SELECT last_insert_rowid()");
                     ResultSet rsID = pstmtID.executeQuery()) {
                    if (rsID.next()) {
                        asignacion.setId(rsID.getInt(1));
                    }
                }
                conexion.commit();
                System.out.println("Asignación insertada correctamente.");
                return true;
            } catch (SQLException ex) {
                conexion.rollback();
                throw ex;
            } finally {
                conexion.setAutoCommit(true);
            }
        } catch (SQLException e) {
            System.out.println("Error al insertar asignación: " + e.getMessage());
            return false;
        }
    }

    // INSERTAR ASIGNACION DENTRO DE UNA TRANSACCION EXISTENTE.
    // No abre/cierra conexion ni ejecuta commit/rollback: el servicio controla todo.
    public boolean insertar(Connection conexion, Asignacion asignacion)
            throws SQLException {
        if (conexion == null) {
            throw new SQLException("La conexión transaccional no puede ser nula.");
        }
        if (!validarDatosBasicos(asignacion, 0)) {
            throw new SQLException("Los datos de la primera asignación no son válidos.");
        }
        if (!validarLimiteHoras(conexion, asignacion, 0)) {
            throw new SQLException("El empleado excedería el límite de 40 horas semanales.");
        }

        String sql = "INSERT INTO Asignacion (empleadoId, proyectoId, horasSemanales) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, asignacion.getEmpleado().getId());
            pstmt.setInt(2, asignacion.getProyecto().getId());
            pstmt.setDouble(3, asignacion.getHorasSemanales());
            if (pstmt.executeUpdate() == 0) {
                throw new SQLException("No se insertó la primera asignación.");
            }
        }

        try (PreparedStatement pstmtID = conexion.prepareStatement("SELECT last_insert_rowid()");
             ResultSet rsID = pstmtID.executeQuery()) {
            if (rsID.next()) {
                asignacion.setId(rsID.getInt(1));
            }
        }
        return true;
    }

    // BUSCAR ASIGNACION POR ID
    public Asignacion buscarPorId(int id) {
        if (id <= 0) {
            System.out.println("ID de asignación inválido.");
            return null;
        }
        String sql = "SELECT * FROM Asignacion WHERE id = ?";
        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return convertirResultSetAAsignacion(rs);
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar asignación: " + e.getMessage());
        }
        return null;
    }

    // LISTAR TODAS LAS ASIGNACIONES
    public List<Asignacion> listarTodos() {
        List<Asignacion> asignaciones = new ArrayList<>();
        String sql = "SELECT * FROM Asignacion ORDER BY id";
        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                Asignacion asignacion = convertirResultSetAAsignacion(rs);
                if (asignacion != null) asignaciones.add(asignacion);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar asignaciones: " + e.getMessage());
        }
        return asignaciones;
    }

    // ACTUALIZAR ASIGNACION
    public boolean actualizar(Asignacion asignacion) {
        if (asignacion == null || asignacion.getId() <= 0) {
            System.out.println("La asignación o su ID no son válidos.");
            return false;
        }
        if (!validarDatosBasicos(asignacion, asignacion.getId())) return false;

        String sql = "UPDATE Asignacion SET empleadoId = ?, proyectoId = ?, horasSemanales = ? WHERE id = ?";
        try (Connection conexion = ConexionSQLite.conectar()) {
            conexion.setAutoCommit(false);
            try {
                if (!validarLimiteHoras(conexion, asignacion, asignacion.getId())) {
                    conexion.rollback();
                    return false;
                }
                try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
                    pstmt.setInt(1, asignacion.getEmpleado().getId());
                    pstmt.setInt(2, asignacion.getProyecto().getId());
                    pstmt.setDouble(3, asignacion.getHorasSemanales());
                    pstmt.setInt(4, asignacion.getId());
                    int filas = pstmt.executeUpdate();
                    if (filas == 0) {
                        conexion.rollback();
                        System.out.println("No se encontró la asignación para actualizar.");
                        return false;
                    }
                }
                conexion.commit();
                System.out.println("Asignación actualizada correctamente.");
                return true;
            } catch (SQLException ex) {
                conexion.rollback();
                throw ex;
            } finally {
                conexion.setAutoCommit(true);
            }
        } catch (SQLException e) {
            System.out.println("Error al actualizar asignación: " + e.getMessage());
            return false;
        }
    }

    // ELIMINAR ASIGNACION
    public boolean eliminar(int id) {
        if (id <= 0) {
            System.out.println("ID de asignación inválido.");
            return false;
        }
        String sql = "DELETE FROM Asignacion WHERE id = ?";
        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Asignación eliminada correctamente.");
                return true;
            }
            System.out.println("No se encontró la asignación para eliminar.");
            return false;
        } catch (SQLException e) {
            System.out.println("Error al eliminar asignación: " + e.getMessage());
            return false;
        }
    }

    // VALIDACIONES DE DATOS Y LIMITE DE HORAS
    private boolean validarDatosBasicos(Asignacion asignacion, int idExcluir) {
        if (asignacion == null || asignacion.getEmpleado() == null || asignacion.getProyecto() == null) {
            System.out.println("La asignación debe tener empleado y proyecto.");
            return false;
        }
        if (asignacion.getEmpleado().getId() <= 0 || asignacion.getProyecto().getId() <= 0) {
            System.out.println("Los IDs de empleado y proyecto deben ser válidos.");
            return false;
        }
        double horas = asignacion.getHorasSemanales();
        if (!Double.isFinite(horas) || horas <= 0 || horas > 40) {
            System.out.println("Las horas semanales deben ser un número válido, mayor que cero y no superar 40.");
            return false;
        }
        return true;
    }

    private boolean validarLimiteHoras(Connection conexion, Asignacion asignacion, int idExcluir) throws SQLException {
        String sql = "SELECT COALESCE(SUM(horasSemanales), 0) FROM Asignacion WHERE empleadoId = ? AND id <> ?";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, asignacion.getEmpleado().getId());
            pstmt.setInt(2, idExcluir);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    double horasExistentes = rs.getDouble(1);
                    double total = horasExistentes + asignacion.getHorasSemanales();
                    if (total > 40.0) {
                        System.out.println("No se puede asignar: el empleado excedería 40 horas semanales. Total: " + total);
                        return false;
                    }
                }
            }
        }
        return true;
    }

    // CONVERTIR RESULTSET A OBJETO ASIGNACION
    private Asignacion convertirResultSetAAsignacion(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        int empleadoId = rs.getInt("empleadoId");
        int proyectoId = rs.getInt("proyectoId");
        double horasSemanales = rs.getDouble("horasSemanales");
        Empleado empleado = empleadoDAO.buscarPorId(empleadoId);
        Proyecto proyecto = proyectoDAO.buscarPorId(proyectoId);
        if (empleado == null || proyecto == null) {
            System.out.println("No se pudo recuperar el empleado o proyecto de la asignación.");
            return null;
        }
        return new Asignacion(id, empleado, proyecto, horasSemanales);
    }

    // VERIFICAR SI UN PROYECTO TIENE ASIGNACIONES
    public boolean tieneAsignacionesProyecto(int proyectoId) {
        if (proyectoId <= 0) return true; // Ante ID inválido, bloquear eliminación por seguridad.
        String sql = "SELECT COUNT(*) FROM Asignacion WHERE proyectoId = ?";
        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, proyectoId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error al verificar asignaciones del proyecto: " + e.getMessage());
            return true; // Ante error, bloquear eliminación por seguridad.
        }
        return false;
    }
}