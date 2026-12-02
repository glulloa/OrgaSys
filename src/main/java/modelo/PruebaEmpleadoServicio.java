/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */
import servicio.EmpleadoServicio;
import excepciones.DatosInvalidosException;
import excepciones.ReglaNegocioException;

public class PruebaEmpleadoServicio {

    public static void main(String[] args) throws Exception {

        EmpleadoServicio servicio = new EmpleadoServicio();

        // Crear los objetos necesarios
        Pais pais = new Pais(1, "HN", "Honduras");

        Departamento departamento = new Departamento(
                1,
                "Recursos Humanos",
                50000
        );

        Cargo cargo = new Cargo(
                1,
                "Analista",
                20000
        );

        // =========================================
        // CREAR EMPLEADO PERMANENTE
        // =========================================

        EmpleadoPermanente empleado = new EmpleadoPermanente(20000);

        empleado.setId(1);
        empleado.setNombre("Ana");
        empleado.setApellido("Martinez");
        empleado.setIdentidad("0801199912345");
        empleado.setPais(pais);
        empleado.setDepartamento(departamento);
        empleado.setCargo(cargo);

        // Registrar empleado
        servicio.registrarEmpleado(empleado);

        System.out.println("Empleado registrado correctamente.");

        // =========================================
        // BUSCAR EMPLEADO
        // =========================================

        Empleado encontrado = servicio.buscarEmpleado(1);

        System.out.println("Empleado encontrado:");
        System.out.println(encontrado);

        // =========================================
        // INTENTAR REGISTRAR ID DUPLICADO
        // =========================================

        try {

            EmpleadoPermanente repetido
                    = new EmpleadoPermanente(25000);

            repetido.setId(1);
            repetido.setNombre("Carlos");
            repetido.setApellido("Lopez");
            repetido.setIdentidad("0801199911111");
            repetido.setPais(pais);
            repetido.setDepartamento(departamento);
            repetido.setCargo(cargo);

            servicio.registrarEmpleado(repetido);

        } catch (ReglaNegocioException e) {

            System.out.println(
                    "Validación correcta: " + e.getMessage()
            );
        }

        // =========================================
        // INTENTAR REGISTRAR EMPLEADO SIN NOMBRE
        // =========================================

        try {

            EmpleadoPermanente invalido
                    = new EmpleadoPermanente(20000);

            invalido.setId(2);
            invalido.setNombre("");
            invalido.setApellido("Perez");
            invalido.setIdentidad("0801199912222");
            invalido.setPais(pais);
            invalido.setDepartamento(departamento);
            invalido.setCargo(cargo);

            servicio.registrarEmpleado(invalido);

        } catch (DatosInvalidosException e) {

            System.out.println(
                    "Validación correcta: " + e.getMessage()
            );
        }

        // =========================================
        // ELIMINAR EMPLEADO
        // =========================================

        servicio.eliminarEmpleado(1);

        System.out.println("Empleado eliminado.");

        // =========================================
        // VERIFICAR ELIMINACIÓN
        // =========================================

        System.out.println("Búsqueda después de eliminar:");
        System.out.println(servicio.buscarEmpleado(1));
    }
}
