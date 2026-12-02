/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionSQLite;
import modelo.Cargo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CargoDAO {

    private boolean validarCargo(Cargo cargo) {
        if (cargo == null) {
            System.out.println("Error: el cargo no puede ser nulo.");
            return false;
        }

        String nombre = cargo.getNombre();
        if (nombre == null || nombre.trim().isEmpty()) {
            System.out.println("Error: el nombre del cargo es obligatorio.");
            return false;
        }

        double salario = cargo.getSalarioBase();
        if (!Double.isFinite(salario) || salario < 0) {
            System.out.println("Error: el salario base debe ser un número válido y no negativo.");
            return false;
        }

        cargo.setNombre(nombre.trim());
        return true;
    }

    public boolean insertar(Cargo cargo) {
        if (!validarCargo(cargo)) {
            return false;
        }

        String sql = "INSERT INTO Cargo (nombre, salarioBase) VALUES (?, ?)";

        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            pstmt.setString(1, cargo.getNombre());
            pstmt.setDouble(2, cargo.getSalarioBase());

            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Cargo insertado correctamente.");
                return true;
            }
            return false;

        } catch (SQLException e) {
            System.out.println("Error al insertar cargo: " + e.getMessage());
            return false;
        }
    }

    public Cargo buscarPorId(int id) {
        if (id <= 0) {
            System.out.println("Error: el ID del cargo debe ser mayor que cero.");
            return null;
        }

        String sql = "SELECT * FROM Cargo WHERE id = ?";

        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Cargo(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getDouble("salarioBase")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar cargo: " + e.getMessage());
        }

        return null;
    }

    public List<Cargo> listarTodos() {
        List<Cargo> cargos = new ArrayList<>();
        String sql = "SELECT * FROM Cargo ORDER BY id";

        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                cargos.add(new Cargo(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("salarioBase")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar cargos: " + e.getMessage());
        }

        return cargos;
    }

    public boolean actualizar(Cargo cargo) {
        if (!validarCargo(cargo)) {
            return false;
        }

        if (cargo.getId() <= 0) {
            System.out.println("Error: el ID del cargo a actualizar no es válido.");
            return false;
        }

        String sql = "UPDATE Cargo SET nombre = ?, salarioBase = ? WHERE id = ?";

        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            pstmt.setString(1, cargo.getNombre());
            pstmt.setDouble(2, cargo.getSalarioBase());
            pstmt.setInt(3, cargo.getId());

            int filas = pstmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Cargo actualizado correctamente.");
                return true;
            }

            System.out.println("No se encontró el cargo para actualizar.");
            return false;

        } catch (SQLException e) {
            System.out.println("Error al actualizar cargo: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        if (id <= 0) {
            System.out.println("Error: el ID del cargo a eliminar no es válido.");
            return false;
        }

        String sql = "DELETE FROM Cargo WHERE id = ?";

        try (Connection conexion = ConexionSQLite.conectar()) {
            if (tieneEmpleados(conexion, id)) {
                System.out.println("No se puede eliminar el cargo porque tiene empleados asignados.");
                return false;
            }

            try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
                pstmt.setInt(1, id);
                int filas = pstmt.executeUpdate();

                if (filas > 0) {
                    System.out.println("Cargo eliminado correctamente.");
                    return true;
                }

                System.out.println("No se encontró el cargo para eliminar.");
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar cargo: " + e.getMessage());
            return false;
        }
    }

    public boolean tieneEmpleados(int cargoId) {
        if (cargoId <= 0) {
            System.out.println("Error: el ID del cargo debe ser mayor que cero.");
            return false;
        }

        try (Connection conexion = ConexionSQLite.conectar()) {
            return tieneEmpleados(conexion, cargoId);
        } catch (SQLException e) {
            throw new RuntimeException("No se pudo verificar si el cargo tiene empleados.", e);
        }
    }

    private boolean tieneEmpleados(Connection conexion, int cargoId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Empleado WHERE cargoId = ?";

        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, cargoId);

            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }
}
