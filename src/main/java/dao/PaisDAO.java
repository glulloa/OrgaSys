/*
 * DAO mejorado para la entidad Pais.
 * Conserva los métodos originales y agrega validaciones básicas.
 */
package dao;

import conexion.ConexionSQLite;
import modelo.Pais;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PaisDAO {

    private void validarPais(Pais pais) throws SQLException {
        if (pais == null) {
            throw new SQLException("El país no puede ser nulo.");
        }
        String codigo = pais.getCodigo();
        String nombre = pais.getNombre();
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new SQLException("El código del país es obligatorio.");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new SQLException("El nombre del país es obligatorio.");
        }
        if (codigo.trim().length() > 10) {
            throw new SQLException("El código del país no puede superar 10 caracteres.");
        }
    }

    private String normalizarCodigo(String codigo) {
        return codigo.trim().toUpperCase();
    }

    private String normalizarNombre(String nombre) {
        return nombre.trim();
    }

    public Pais insertar(Pais pais) throws SQLException {
        validarPais(pais);
        String sql = "INSERT INTO Pais (codigo, nombre) VALUES (?, ?)";

        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, normalizarCodigo(pais.getCodigo()));
            ps.setString(2, normalizarNombre(pais.getNombre()));
            ps.executeUpdate();

            try (PreparedStatement consulta = conexion.prepareStatement("SELECT last_insert_rowid()");
                 ResultSet rs = consulta.executeQuery()) {
                if (rs.next()) {
                    pais.setId(rs.getInt(1));
                }
            }
            return pais;
        }
    }

    public Pais buscarPorId(int id) throws SQLException {
        if (id <= 0) {
            throw new SQLException("El ID del país debe ser mayor que cero.");
        }
        String sql = "SELECT * FROM Pais WHERE id = ?";
        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? convertirPais(rs) : null;
            }
        }
    }

    public List<Pais> listarTodos() throws SQLException {
        List<Pais> paises = new ArrayList<>();
        String sql = "SELECT * FROM Pais ORDER BY nombre";
        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                paises.add(convertirPais(rs));
            }
        }
        return paises;
    }

    public boolean actualizar(Pais pais) throws SQLException {
        validarPais(pais);
        if (pais.getId() <= 0) {
            throw new SQLException("El ID del país debe ser mayor que cero para actualizar.");
        }
        String sql = "UPDATE Pais SET codigo = ?, nombre = ? WHERE id = ?";
        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, normalizarCodigo(pais.getCodigo()));
            ps.setString(2, normalizarNombre(pais.getNombre()));
            ps.setInt(3, pais.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        if (id <= 0) {
            throw new SQLException("El ID del país debe ser mayor que cero.");
        }
        // No eliminar países que tengan empleados asociados.
        String sqlConteo = "SELECT COUNT(*) FROM Empleado WHERE paisId = ?";
        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement conteo = conexion.prepareStatement(sqlConteo)) {
            conteo.setInt(1, id);
            try (ResultSet rs = conteo.executeQuery()) {
                if (rs.next() && rs.getInt(1) > 0) {
                    throw new SQLException("No se puede eliminar el país porque tiene empleados asociados.");
                }
            }
        }

        String sql = "DELETE FROM Pais WHERE id = ?";
        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Pais convertirPais(ResultSet rs) throws SQLException {
        return new Pais(rs.getInt("id"), rs.getString("codigo"), rs.getString("nombre"));
    }

    public void guardarOActualizar(Pais pais) throws SQLException {
        validarPais(pais);
        String sql = """
            INSERT INTO Pais (codigo, nombre)
            VALUES (?, ?)
            ON CONFLICT(codigo)
            DO UPDATE SET nombre = excluded.nombre
            """;
        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, normalizarCodigo(pais.getCodigo()));
            ps.setString(2, normalizarNombre(pais.getNombre()));
            ps.executeUpdate();
        }
    }
}