/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

/**
 *
 * @author liz
 */

import dao.PaisDAO;
import dao.DepartamentoDAO;
import dao.CargoDAO;
import modelo.Empleado;
import modelo.EmpleadoPermanente;
import modelo.Pais;
import modelo.Departamento;
import modelo.Cargo;
import excepciones.DatosInvalidosException;

import java.util.List;

public class PruebaEmpleadoServicioSQLite {

    public static void main(String[] args) throws Exception {

        EmpleadoServicioSQLite servicio =
                new EmpleadoServicioSQLite();

        PaisDAO paisDAO = new PaisDAO();
        DepartamentoDAO departamentoDAO = new DepartamentoDAO();
        CargoDAO cargoDAO = new CargoDAO();

        System.out.println("=== PRUEBA EMPLEADO SERVICIO SQLITE ===");

        // 1. BUSCAR DATOS AUXILIARES
        Pais pais = null;
        Departamento departamento = null;
        Cargo cargo = null;

        for (Pais p : paisDAO.listarTodos()) {
            if ("Pais Prueba Empleado".equals(p.getNombre())) {
                pais = p;
                break;
            }
        }

        for (Departamento d : departamentoDAO.listarTodos()) {
            if ("Departamento Prueba Empleado".equals(d.getNombre())) {
                departamento = d;
                break;
            }
        }

        for (Cargo c : cargoDAO.listarTodos()) {
            if ("Cargo Prueba Empleado".equals(c.getNombre())) {
                cargo = c;
                break;
            }
        }

        if (pais == null || departamento == null || cargo == null) {
            System.out.println(
                    "Faltan datos auxiliares para la prueba.");
            return;
        }

        // 2. REGISTRAR EMPLEADO
        String identidad = "SERV-" + System.currentTimeMillis();

        EmpleadoPermanente empleado =
                new EmpleadoPermanente(28000);

        empleado.setNombre("Prueba");
        empleado.setApellido("Servicio SQLite");
        empleado.setIdentidad(identidad);
        empleado.setPais(pais);
        empleado.setDepartamento(departamento);
        empleado.setCargo(cargo);

        System.out.println("\n=== REGISTRAR ===");

        servicio.registrarEmpleado(empleado);

        System.out.println("Empleado registrado.");
        System.out.println("ID generado: " + empleado.getId());

        // 3. BUSCAR
        System.out.println("\n=== BUSCAR ===");

        Empleado encontrado =
                servicio.buscarEmpleado(empleado.getId());

        System.out.println("Encontrado: "
                + encontrado.getNombre() + " "
                + encontrado.getApellido());

        System.out.println("Tipo: "
                + encontrado.getClass().getSimpleName());

        // 4. LISTAR
        System.out.println("\n=== LISTAR ===");

        List<Empleado> empleados =
                servicio.listarEmpleados();

        System.out.println("Cantidad de empleados: "
                + empleados.size());

        // 5. ACTUALIZAR
        System.out.println("\n=== ACTUALIZAR ===");

        empleado.setApellido("Servicio Actualizado");
        empleado.setSalarioMensual(32000);

        servicio.actualizarEmpleado(empleado);

        Empleado actualizado =
                servicio.buscarEmpleado(empleado.getId());

        System.out.println("Apellido actualizado: "
                + actualizado.getApellido());

        System.out.println("Salario neto: "
                + actualizado.calcularSalario());

        // 6. VALIDACIÓN: NOMBRE OBLIGATORIO
        System.out.println("\n=== VALIDAR NOMBRE ===");

        EmpleadoPermanente empleadoInvalido =
                new EmpleadoPermanente(20000);

        empleadoInvalido.setNombre("");
        empleadoInvalido.setApellido("Empleado");
        empleadoInvalido.setIdentidad(
                "INVALIDO-" + System.currentTimeMillis());
        empleadoInvalido.setPais(pais);
        empleadoInvalido.setDepartamento(departamento);
        empleadoInvalido.setCargo(cargo);

        try {

            servicio.registrarEmpleado(empleadoInvalido);

            System.out.println(
                    "ERROR: Se aceptó un empleado sin nombre.");

        } catch (DatosInvalidosException e) {

            System.out.println(
                    "Validación correcta: " + e.getMessage());
        }

        // 7. ELIMINAR
        System.out.println("\n=== ELIMINAR ===");

        servicio.eliminarEmpleado(empleado.getId());

        System.out.println("Empleado de prueba eliminado.");

        System.out.println("\n=== PRUEBA FINALIZADA ===");
    }
}