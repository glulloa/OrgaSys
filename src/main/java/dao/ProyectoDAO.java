/*
 * ProyectoDAO mejorado: validaciones y proteccion de proyectos asignados.
 */
package dao;

import conexion.ConexionSQLite;
import modelo.Proyecto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class ProyectoDAO {

    private boolean validarProyecto(Proyecto proyecto, boolean requiereId) {
        if (proyecto == null) {
            System.out.println("Error: el proyecto no puede ser nulo.");
            return false;
        }
        if (proyecto.getNombre() == null || proyecto.getNombre().trim().isEmpty()) {
            System.out.println("Error: el nombre del proyecto es obligatorio.");
            return false;
        }
        double presupuesto = proyecto.getPresupuesto();
        if (!Double.isFinite(presupuesto) || presupuesto < 0) {
            System.out.println("Error: el presupuesto debe ser un valor finito y no negativo.");
            return false;
        }
        if (requiereId && proyecto.getId() <= 0) {
            System.out.println("Error: el ID del proyecto debe ser positivo.");
            return false;
        }
        LocalDate inicio = proyecto.getInicio();
        LocalDate fin = proyecto.getFin();
        if (inicio != null && fin != null && inicio.isAfter(fin)) {
            System.out.println("Error: la fecha de inicio no puede ser posterior a la fecha de fin.");
            return false;
        }
        return true;
    }

    // INSERTAR
    public boolean insertar(Proyecto proyecto) {
        if (!validarProyecto(proyecto, false)) return false;

        String sql = "INSERT INTO Proyecto (nombre, presupuesto, fechaInicio, fechaFin) VALUES (?, ?, ?, ?)";
        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {

            pstmt.setString(1, proyecto.getNombre().trim());
            pstmt.setDouble(2, proyecto.getPresupuesto());
            pstmt.setString(3, proyecto.getInicio() != null ? proyecto.getInicio().toString() : null);
            pstmt.setString(4, proyecto.getFin() != null ? proyecto.getFin().toString() : null);
            pstmt.executeUpdate();

            try (PreparedStatement pstmtID = conexion.prepareStatement("SELECT last_insert_rowid()");
                 ResultSet rsID = pstmtID.executeQuery()) {
                if (rsID.next()) proyecto.setId(rsID.getInt(1));
            }
            System.out.println("Proyecto insertado correctamente.");
            return true;
        } catch (SQLException e) {
            System.out.println("Error al insertar proyecto: " + e.getMessage());
            return false;
        }
    }

    // BUSCAR POR ID
    public Proyecto buscarPorId(int id) {
        if (id <= 0) {
            System.out.println("Error: ID de proyecto invalido.");
            return null;
        }
        String sql = "SELECT * FROM Proyecto WHERE id = ?";
        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return convertirResultSetAProyecto(rs);
            }
        } catch (SQLException | DateTimeParseException e) {
            System.out.println("Error al buscar proyecto: " + e.getMessage());
        }
        return null;
    }

    // LISTAR TODOS
    public List<Proyecto> listarTodos() {
        List<Proyecto> proyectos = new ArrayList<>();
        String sql = "SELECT * FROM Proyecto ORDER BY id";
        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) proyectos.add(convertirResultSetAProyecto(rs));
        } catch (SQLException | DateTimeParseException e) {
            System.out.println("Error al listar proyectos: " + e.getMessage());
        }
        return proyectos;
    }

    // ACTUALIZAR
    public boolean actualizar(Proyecto proyecto) {
        if (!validarProyecto(proyecto, true)) return false;

        String sql = "UPDATE Proyecto SET nombre = ?, presupuesto = ?, fechaInicio = ?, fechaFin = ? WHERE id = ?";
        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, proyecto.getNombre().trim());
            pstmt.setDouble(2, proyecto.getPresupuesto());
            pstmt.setString(3, proyecto.getInicio() != null ? proyecto.getInicio().toString() : null);
            pstmt.setString(4, proyecto.getFin() != null ? proyecto.getFin().toString() : null);
            pstmt.setInt(5, proyecto.getId());

            if (pstmt.executeUpdate() > 0) {
                System.out.println("Proyecto actualizado correctamente.");
                return true;
            }
            System.out.println("No se encontro el proyecto para actualizar.");
            return false;
        } catch (SQLException e) {
            System.out.println("Error al actualizar proyecto: " + e.getMessage());
            return false;
        }
    }

    // ELIMINAR: no permite borrar proyectos con asignaciones existentes.
    public boolean eliminar(int id) {
        if (id <= 0) {
            System.out.println("Error: ID de proyecto invalido.");
            return false;
        }
        AsignacionDAO asignacionDAO = new AsignacionDAO();
        if (asignacionDAO.tieneAsignacionesProyecto(id)) {
            System.out.println("No se puede eliminar: el proyecto tiene asignaciones o no se pudo verificar.");
            return false;
        }

        String sql = "DELETE FROM Proyecto WHERE id = ?";
        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            if (pstmt.executeUpdate() > 0) {
                System.out.println("Proyecto eliminado correctamente.");
                return true;
            }
            System.out.println("No se encontro el proyecto para eliminar.");
            return false;
        } catch (SQLException e) {
            System.out.println("Error al eliminar proyecto: " + e.getMessage());
            return false;
        }
    }

    // CONVERTIR RESULTADO SQL A OBJETO PROYECTO
    private Proyecto convertirResultSetAProyecto(ResultSet rs) throws SQLException {
        String fechaInicioTexto = rs.getString("fechaInicio");
        String fechaFinTexto = rs.getString("fechaFin");
        LocalDate fechaInicio = (fechaInicioTexto != null && !fechaInicioTexto.trim().isEmpty())
                ? LocalDate.parse(fechaInicioTexto) : null;
        LocalDate fechaFin = (fechaFinTexto != null && !fechaFinTexto.trim().isEmpty())
                ? LocalDate.parse(fechaFinTexto) : null;

        return new Proyecto(rs.getInt("id"), rs.getString("nombre"),
                rs.getDouble("presupuesto"), fechaInicio, fechaFin);
    }
}