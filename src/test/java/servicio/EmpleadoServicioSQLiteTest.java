package servicio;

import conexion.ConexionSQLite;
import conexion.CrearTablasSQLite;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import modelo.Cargo;
import modelo.Departamento;
import modelo.EmpleadoPermanente;
import modelo.Pais;
import modelo.Proyecto;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class EmpleadoServicioSQLiteTest {

    @TempDir
    Path directorioTemporal;

    private EmpleadoServicioSQLite servicio;

    @BeforeEach
    void prepararBaseTemporal() throws Exception {
        Path archivoDb = Files.createTempFile(directorioTemporal, "orgasys-test-", ".db");
        System.setProperty(ConexionSQLite.PROPIEDAD_URL, "jdbc:sqlite:" + archivoDb.toAbsolutePath());

        CrearTablasSQLite.crearTablas();
        try (Connection conexion = ConexionSQLite.conectar();
             Statement st = conexion.createStatement()) {
            st.executeUpdate("INSERT INTO Pais (id, codigo, nombre) VALUES (1, 'HN', 'Honduras')");
            st.executeUpdate("INSERT INTO Departamento (id, nombre, presupuesto) VALUES (1, 'Tecnologia', 100000)");
            st.executeUpdate("INSERT INTO Cargo (id, nombre, salarioBase) VALUES (1, 'Desarrollador', 25000)");
            st.executeUpdate("INSERT INTO Proyecto (id, nombre, presupuesto) VALUES (1, 'OrgaSys', 50000)");
        }
        servicio = new EmpleadoServicioSQLite();
    }

    @AfterEach
    void limpiarPropiedad() {
        System.clearProperty(ConexionSQLite.PROPIEDAD_URL);
    }

    @Test
    void registraEmpleadoSinProyecto() throws Exception {
        servicio.registrarEmpleado(crearEmpleado("Ana", "0801199911111"));

        assertEquals(1, contar("Empleado"));
        assertEquals(0, contar("Asignacion"));
    }

    @Test
    void registraEmpleadoConPrimeraAsignacion() throws Exception {
        servicio.registrarEmpleado(
                crearEmpleado("Luis", "0801199922222"),
                new Proyecto(1, "OrgaSys", 50000, null, null),
                20
        );

        assertEquals(1, contar("Empleado"));
        assertEquals(1, contar("Asignacion"));
        assertEquals(20.0, valorDouble("SELECT horasSemanales FROM Asignacion"), 0.001);
    }

    @Test
    void rechazaMasDeCuarentaHorasSinGuardarEmpleado() throws Exception {
        assertThrows(excepciones.DatosInvalidosException.class,
                () -> servicio.registrarEmpleado(
                        crearEmpleado("Marta", "0801199933333"),
                        new Proyecto(1, "OrgaSys", 50000, null, null),
                        45
                ));

        assertEquals(0, contar("Empleado"));
        assertEquals(0, contar("Asignacion"));
    }

    @Test
    void revierteEmpleadoSiFallaLaInsercionDeAsignacion() throws Exception {
        // El proyecto 999 no existe: la FK provoca el fallo después de insertar el empleado.
        assertThrows(excepciones.ReglaNegocioException.class,
                () -> servicio.registrarEmpleado(
                        crearEmpleado("Carlos", "0801199944444"),
                        new Proyecto(999, "Proyecto inexistente", 1000, null, null),
                        10
                ));

        assertEquals(0, contar("Empleado"));
        assertEquals(0, contar("Asignacion"));
    }

    private EmpleadoPermanente crearEmpleado(String nombre, String identidad) {
        EmpleadoPermanente empleado = new EmpleadoPermanente(25000);
        empleado.setNombre(nombre);
        empleado.setApellido("Prueba");
        empleado.setIdentidad(identidad);
        empleado.setPais(new Pais(1, "HN", "Honduras"));
        empleado.setDepartamento(new Departamento(1, "Tecnologia", 100000));
        empleado.setCargo(new Cargo(1, "Desarrollador", 25000));
        return empleado;
    }

    private int contar(String tabla) throws Exception {
        // El nombre de tabla solo se usa con literales definidos en estos tests.
        try (Connection conexion = ConexionSQLite.conectar();
             Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM " + tabla)) {
            assertTrue(rs.next());
            return rs.getInt(1);
        }
    }

    private double valorDouble(String sql) throws Exception {
        try (Connection conexion = ConexionSQLite.conectar();
             Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            assertTrue(rs.next());
            return rs.getDouble(1);
        }
    }
}
