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

import servicio.DepartamentoServicio;
import excepciones.DatosInvalidosException;
import excepciones.ReglaNegocioException;

public class DepartamentoServicioTest {

    @Test
    public void testRegistrarYBuscarDepartamento() throws Exception {

        DepartamentoServicio servicio = new DepartamentoServicio();

        Departamento departamento = new Departamento(
                1,
                "Tecnologia",
                50000
        );

        servicio.registrarDepartamento(departamento);

        Departamento encontrado = servicio.buscarDepartamento(1);

        assertNotNull(encontrado);
        assertEquals("Tecnologia", encontrado.getNombre());
        assertEquals(50000, encontrado.getPresupuesto());
    }

    @Test
    public void testRegistrarDepartamentoConNombreVacio() {

        DepartamentoServicio servicio = new DepartamentoServicio();

        Departamento departamento = new Departamento(
                1,
                "",
                50000
        );

        assertThrows(
                DatosInvalidosException.class,
                () -> servicio.registrarDepartamento(departamento)
        );
    }

    @Test
    public void testRegistrarDepartamentoConPresupuestoInvalido() {

        DepartamentoServicio servicio = new DepartamentoServicio();

        Departamento departamento = new Departamento(
                1,
                "Tecnologia",
                0
        );

        assertThrows(
                DatosInvalidosException.class,
                () -> servicio.registrarDepartamento(departamento)
        );
    }

    @Test
    public void testRegistrarDepartamentoConIdDuplicado() throws Exception {

        DepartamentoServicio servicio = new DepartamentoServicio();

        Departamento departamento1 = new Departamento(
                1,
                "Tecnologia",
                50000
        );

        Departamento departamento2 = new Departamento(
                1,
                "Finanzas",
                30000
        );

        servicio.registrarDepartamento(departamento1);

        assertThrows(
                ReglaNegocioException.class,
                () -> servicio.registrarDepartamento(departamento2)
        );
    }

    @Test
    public void testEliminarDepartamento() throws Exception {

        DepartamentoServicio servicio = new DepartamentoServicio();

        Departamento departamento = new Departamento(
                1,
                "Tecnologia",
                50000
        );

        servicio.registrarDepartamento(departamento);
        servicio.eliminarDepartamento(1);

        assertNull(servicio.buscarDepartamento(1));
    }
}
