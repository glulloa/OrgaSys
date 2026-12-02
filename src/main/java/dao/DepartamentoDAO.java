/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionSQLite;
import modelo.Departamento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DepartamentoDAO {

    // =========================================================
    // VALIDACIONES
    // =========================================================
    private boolean departamentoValido(Departamento departamento) {
        if (departamento == null) {
            System.out.println("Error: el departamento no puede ser null.");
            return false;
        }

        String nombre = departamento.getNombre();
        if (nombre == null || nombre.trim().isEmpty()) {
            System.out.println("Error: el nombre del departamento es obligatorio.");
            return false;
        }

        double presupuesto = departamento.getPresupuesto();
        if (!Double.isFinite(presupuesto) || presupuesto < 0) {
            System.out.println("Error: el presupuesto debe ser un número válido y no negativo.");
            return false;
        }

        return true;
    }

    private String nombreNormalizado(Departamento departamento) {
        return departamento.getNombre().trim();
    }

    // =========================================================
    // INSERTAR DEPARTAMENTO
    // =========================================================
    public boolean insertar(Departamento departamento) {
        if (!departamentoValido(departamento)) {
            return false;
        }

        String sql = "INSERT INTO Departamento (nombre, presupuesto) VALUES (?, ?)";

        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            pstmt.setString(1, nombreNormalizado(departamento));
            pstmt.setDouble(2, departamento.getPresupuesto());

            int filas = pstmt.executeUpdate();
            if (filas <= 0) {
                System.out.println("No se insertó el departamento.");
                return false;
            }

            try (PreparedStatement pstmtID =
                    conexion.prepareStatement("SELECT last_insert_rowid()");
                 ResultSet rsID = pstmtID.executeQuery()) {
                if (rsID.next()) {
                    departamento.setId(rsID.getInt(1));
                }
            }

            System.out.println("Departamento insertado correctamente.");
            return true;

        } catch (SQLException e) {
            System.out.println("Error al insertar departamento: " + e.getMessage());
            return false;
        }
    }

    // =========================================================
    // BUSCAR DEPARTAMENTO POR ID CON CONEXIÓN PROPIA
    // =========================================================
    public Departamento buscarPorId(int id) {
        if (id <= 0) {
            System.out.println("Error: el ID del departamento debe ser positivo.");
            return null;
        }

        try (Connection conexion = ConexionSQLite.conectar()) {
            return buscarPorId(conexion, id);
        } catch (SQLException e) {
            System.out.println("Error al buscar departamento: " + e.getMessage());
            return null;
        }
    }

    // =========================================================
    // BUSCAR DEPARTAMENTO POR ID CON CONEXIÓN TRANSACCIONAL
    // =========================================================
    public Departamento buscarPorId(Connection conexion, int id) throws SQLException {
        if (conexion == null) {
            throw new SQLException("La conexión recibida es null.");
        }
        if (id <= 0) {
            return null;
        }

        String sql = "SELECT * FROM Departamento WHERE id = ?";

        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Departamento(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getDouble("presupuesto")
                    );
                }
            }
        }

        return null;
    }

    // =========================================================
    // LISTAR TODOS LOS DEPARTAMENTOS
    // =========================================================
    public List<Departamento> listarTodos() {
        List<Departamento> departamentos = new ArrayList<>();
        String sql = "SELECT * FROM Departamento ORDER BY id";

        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                departamentos.add(new Departamento(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("presupuesto")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar departamentos: " + e.getMessage());
        }

        return departamentos;
    }

    // =========================================================
    // ACTUALIZAR DEPARTAMENTO
    // =========================================================
    public boolean actualizar(Departamento departamento) {
        if (!departamentoValido(departamento)) {
            return false;
        }
        if (departamento.getId() <= 0) {
            System.out.println("Error: el ID del departamento debe ser positivo.");
            return false;
        }

        String sql = "UPDATE Departamento SET nombre = ?, presupuesto = ? WHERE id = ?";

        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            pstmt.setString(1, nombreNormalizado(departamento));
            pstmt.setDouble(2, departamento.getPresupuesto());
            pstmt.setInt(3, departamento.getId());

            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Departamento actualizado correctamente.");
                return true;
            }

            System.out.println("No se encontró el departamento para actualizar.");
            return false;

        } catch (SQLException e) {
            System.out.println("Error al actualizar departamento: " + e.getMessage());
            return false;
        }
    }

    // =========================================================
    // ELIMINAR DEPARTAMENTO
    // =========================================================
    public boolean eliminar(int id) {
        if (id <= 0) {
            System.out.println("Error: el ID del departamento debe ser positivo.");
            return false;
        }

        // Evita eliminar departamentos que aún tienen empleados asignados.
        try {
            if (tieneEmpleados(id)) {
                System.out.println("No se puede eliminar: el departamento tiene empleados asignados.");
                return false;
            }
        } catch (RuntimeException e) {
            System.out.println("No se pudo verificar si el departamento tiene empleados: "
                    + e.getMessage());
            return false;
        }

        String sql = "DELETE FROM Departamento WHERE id = ?";

        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int filas = pstmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Departamento eliminado correctamente.");
                return true;
            }

            System.out.println("No se encontró el departamento para eliminar.");
            return false;

        } catch (SQLException e) {
            System.out.println("Error al eliminar departamento: " + e.getMessage());
            return false;
        }
    }

    // =========================================================
    // VERIFICAR SI EL DEPARTAMENTO TIENE EMPLEADOS
    // =========================================================
    public boolean tieneEmpleados(int departamentoId) {
        if (departamentoId <= 0) {
            throw new IllegalArgumentException("El ID del departamento debe ser positivo.");
        }

        String sql = "SELECT COUNT(*) FROM Empleado WHERE departamentoId = ?";

        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            pstmt.setInt(1, departamentoId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al verificar empleados del departamento: "
                    + e.getMessage());
            throw new RuntimeException(
                    "No se pudo verificar si el departamento tiene empleados.", e);
        }

        return false;
    }
}