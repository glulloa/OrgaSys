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

import servicio.EmpleadoServicio;
import excepciones.DatosInvalidosException;
import excepciones.ReglaNegocioException;

public class EmpleadoServicioTest {

    private EmpleadoPermanente crearEmpleado(
            int id, String nombre) {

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
        empleado.setNombre(nombre);
        empleado.setApellido("Lopez");
        empleado.setIdentidad("0801199912345");
        empleado.setPais(pais);
        empleado.setDepartamento(departamento);
        empleado.setCargo(cargo);

        return empleado;
    }

    @Test
    public void testRegistrarYBuscarEmpleado() throws Exception {

        EmpleadoServicio servicio = new EmpleadoServicio();

        EmpleadoPermanente empleado =
                crearEmpleado(1, "Maria");

        servicio.registrarEmpleado(empleado);

        Empleado encontrado = servicio.buscarEmpleado(1);

        assertNotNull(encontrado);
        assertEquals("Maria", encontrado.getNombre());
    }

    @Test
    public void testRegistrarEmpleadoConNombreVacio() {

        EmpleadoServicio servicio = new EmpleadoServicio();

        EmpleadoPermanente empleado =
                crearEmpleado(1, "");

        assertThrows(
                DatosInvalidosException.class,
                () -> servicio.registrarEmpleado(empleado)
        );
    }
    
    @Test
    public void testRegistrarEmpleadoConIdDuplicado() throws Exception {

        EmpleadoServicio servicio = new EmpleadoServicio();

        EmpleadoPermanente empleado1 =
                crearEmpleado(1, "Maria");

        EmpleadoPermanente empleado2 =
                crearEmpleado(1, "Carlos");

        servicio.registrarEmpleado(empleado1);

        assertThrows(
                ReglaNegocioException.class,
                () -> servicio.registrarEmpleado(empleado2)
        );
    }

    @Test
    public void testEliminarEmpleado() throws Exception {

        EmpleadoServicio servicio = new EmpleadoServicio();

        EmpleadoPermanente empleado =
                crearEmpleado(1, "Maria");

        servicio.registrarEmpleado(empleado);
        servicio.eliminarEmpleado(1);

        assertNull(servicio.buscarEmpleado(1));
    }

    @Test
    public void testEmpleadoPermanenteCalculaSalarioNeto() {

        EmpleadoPermanente empleado =
                crearEmpleado(1, "Maria");

        double salarioNeto = empleado.calcularSalario();

        assertEquals(23750.0, salarioNeto, 0.01);
    }
}
