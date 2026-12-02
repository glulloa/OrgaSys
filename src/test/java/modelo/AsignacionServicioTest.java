/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import servicio.AsignacionServicio;
import excepciones.DatosInvalidosException;
import excepciones.ReglaNegocioException;
import excepciones.RegistroNoEncontradoException;

public class AsignacionServicioTest {

    private EmpleadoPermanente crearEmpleado(int id) {

        Pais pais = new Pais(1, "HN", "Honduras");

        Departamento departamento = new Departamento(
                1, "Tecnologia", 100000
        );

        Cargo cargo = new Cargo(
                1, "Desarrollador", 25000
        );

        EmpleadoPermanente empleado =
                new EmpleadoPermanente(25000);

        empleado.setId(id);
        empleado.setNombre("Maria");
        empleado.setApellido("Lopez");
        empleado.setIdentidad("0801199912345");
        empleado.setPais(pais);
        empleado.setDepartamento(departamento);
        empleado.setCargo(cargo);

        return empleado;
    }

    private Proyecto crearProyecto(int id, String nombre) {

        return new Proyecto(
                id,
                nombre,
                50000,
                null,
                null
        );
    }

    @Test
    public void testRegistrarAsignacionValida() throws Exception {

        AsignacionServicio servicio = new AsignacionServicio();

        EmpleadoPermanente empleado = crearEmpleado(1);
        Proyecto proyecto = crearProyecto(1, "OrgaSys");

        Asignacion asignacion = new Asignacion(
                1, empleado, proyecto, 25
        );

        servicio.registrarAsignacion(asignacion);

        assertNotNull(servicio.buscarAsignacion(1));
        assertEquals(1, servicio.obtenerAsignaciones().size());
    }

    @Test
    public void testAsignacionDuplicadaAlMismoProyecto()
            throws Exception {

        AsignacionServicio servicio = new AsignacionServicio();

        EmpleadoPermanente empleado = crearEmpleado(1);
        Proyecto proyecto = crearProyecto(1, "OrgaSys");

        Asignacion asignacion1 = new Asignacion(
                1, empleado, proyecto, 20
        );

        Asignacion asignacion2 = new Asignacion(
                2, empleado, proyecto, 10
        );

        servicio.registrarAsignacion(asignacion1);

        assertThrows(
                ReglaNegocioException.class,
                () -> servicio.registrarAsignacion(asignacion2)
        );
    }

    @Test
    public void testNoSuperarCuarentaHorasSemanales()
            throws Exception {

        AsignacionServicio servicio = new AsignacionServicio();

        EmpleadoPermanente empleado = crearEmpleado(1);

        Proyecto proyecto1 = crearProyecto(1, "OrgaSys");
        Proyecto proyecto2 = crearProyecto(2, "Sistema Web");

        Asignacion asignacion1 = new Asignacion(
                1, empleado, proyecto1, 25
        );

        Asignacion asignacion2 = new Asignacion(
                2, empleado, proyecto2, 16
        );

        servicio.registrarAsignacion(asignacion1);

        assertThrows(
                ReglaNegocioException.class,
                () -> servicio.registrarAsignacion(asignacion2)
        );
    }

    @Test
    public void testHorasIgualesACero() {

        AsignacionServicio servicio = new AsignacionServicio();

        EmpleadoPermanente empleado = crearEmpleado(1);
        Proyecto proyecto = crearProyecto(1, "OrgaSys");

        Asignacion asignacion = new Asignacion(
                1, empleado, proyecto, 0
        );

        assertThrows(
                DatosInvalidosException.class,
                () -> servicio.registrarAsignacion(asignacion)
        );
    }

    @Test
    public void testEliminarAsignacion() throws Exception {

        AsignacionServicio servicio = new AsignacionServicio();

        EmpleadoPermanente empleado = crearEmpleado(1);
        Proyecto proyecto = crearProyecto(1, "OrgaSys");

        Asignacion asignacion = new Asignacion(
                1, empleado, proyecto, 20
        );

        servicio.registrarAsignacion(asignacion);
        servicio.eliminarAsignacion(1);

        assertNull(servicio.buscarAsignacion(1));
        assertEquals(0, servicio.obtenerAsignaciones().size());
    }
}