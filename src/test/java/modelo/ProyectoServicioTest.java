/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import servicio.ProyectoServicio;
import excepciones.DatosInvalidosException;
import excepciones.ReglaNegocioException;

public class ProyectoServicioTest {

    private Proyecto crearProyecto(
            int id,
            String nombre,
            double presupuesto,
            LocalDate inicio,
            LocalDate fin) {

        return new Proyecto(
                id,
                nombre,
                presupuesto,
                inicio,
                fin
        );
    }

    @Test
    public void testRegistrarYBuscarProyecto() throws Exception {

        ProyectoServicio servicio = new ProyectoServicio();

        Proyecto proyecto = crearProyecto(
                1,
                "OrgaSys",
                100000,
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 12, 31)
        );

        servicio.registrarProyecto(proyecto);

        Proyecto encontrado = servicio.buscarProyecto(1);

        assertNotNull(encontrado);
        assertEquals("OrgaSys", encontrado.getNombre());
        assertEquals(100000, encontrado.getPresupuesto());
    }

    @Test
    public void testNombreVacio() {

        ProyectoServicio servicio = new ProyectoServicio();

        Proyecto proyecto = crearProyecto(
                1,
                "",
                50000,
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 12, 31)
        );

        assertThrows(
                DatosInvalidosException.class,
                () -> servicio.registrarProyecto(proyecto)
        );
    }

    @Test
    public void testPresupuestoInvalido() {

        ProyectoServicio servicio = new ProyectoServicio();

        Proyecto proyecto = crearProyecto(
                1,
                "OrgaSys",
                0,
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 12, 31)
        );

        assertThrows(
                DatosInvalidosException.class,
                () -> servicio.registrarProyecto(proyecto)
        );
    }

    @Test
    public void testFechasInvalidas() {

        ProyectoServicio servicio = new ProyectoServicio();

        Proyecto proyecto = crearProyecto(
                1,
                "OrgaSys",
                50000,
                LocalDate.of(2026, 12, 31),
                LocalDate.of(2026, 1, 1)
        );

        assertThrows(
                DatosInvalidosException.class,
                () -> servicio.registrarProyecto(proyecto)
        );
    }

    @Test
    public void testIdDuplicado() throws Exception {

        ProyectoServicio servicio = new ProyectoServicio();

        Proyecto proyecto1 = crearProyecto(
                1,
                "OrgaSys",
                50000,
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 12, 31)
        );

        Proyecto proyecto2 = crearProyecto(
                1,
                "Sistema Web",
                30000,
                LocalDate.of(2026, 2, 1),
                LocalDate.of(2026, 10, 31)
        );

        servicio.registrarProyecto(proyecto1);

        assertThrows(
                ReglaNegocioException.class,
                () -> servicio.registrarProyecto(proyecto2)
        );
    }
}
