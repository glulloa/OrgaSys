/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

import dao.EmpleadoDAO;
import dao.PaisDAO;
import dao.DepartamentoDAO;
import dao.CargoDAO;

import java.util.List;

public class PruebaEmpleadoDAO {

    public static void main(String[] args) throws java.sql.SQLException {

        EmpleadoDAO empleadoDAO = new EmpleadoDAO();
        PaisDAO paisDAO = new PaisDAO();
        DepartamentoDAO departamentoDAO = new DepartamentoDAO();
        CargoDAO cargoDAO = new CargoDAO();

        System.out.println("=== PRUEBA DE EMPLEADO DAO ===");

        // ==========================================
        // 1. PREPARAR PAIS, DEPARTAMENTO Y CARGO
        // ==========================================

        Pais pais = null;

        for (Pais p : paisDAO.listarTodos()) {
            if (p.getNombre().equals("Pais Prueba Empleado")) {
                pais = p;
                break;
            }
        }

        if (pais == null) {
            pais = new Pais(0, "PTE", "Pais Prueba Empleado");
            paisDAO.insertar(pais);

            for (Pais p : paisDAO.listarTodos()) {
                if (p.getNombre().equals("Pais Prueba Empleado")) {
                    pais = p;
                    break;
                }
            }
        }

        Departamento departamento = null;

        for (Departamento d : departamentoDAO.listarTodos()) {
            if (d.getNombre().equals("Departamento Prueba Empleado")) {
                departamento = d;
                break;
            }
        }

        if (departamento == null) {
            Departamento nuevoDepartamento =
                    new Departamento(0, "Departamento Prueba Empleado", 100000);

            departamentoDAO.insertar(nuevoDepartamento);

            for (Departamento d : departamentoDAO.listarTodos()) {
                if (d.getNombre().equals("Departamento Prueba Empleado")) {
                    departamento = d;
                    break;
                }
            }
        }

        Cargo cargo = null;

        for (Cargo c : cargoDAO.listarTodos()) {
            if (c.getNombre().equals("Cargo Prueba Empleado")) {
                cargo = c;
                break;
            }
        }

        if (cargo == null) {
            Cargo nuevoCargo = new Cargo(0, "Cargo Prueba Empleado", 20000);
            cargoDAO.insertar(nuevoCargo);

            for (Cargo c : cargoDAO.listarTodos()) {
                if (c.getNombre().equals("Cargo Prueba Empleado")) {
                    cargo = c;
                    break;
                }
            }
        }

        if (pais == null || departamento == null || cargo == null) {
            System.out.println("No se pudieron preparar los datos auxiliares.");
            return;
        }

        System.out.println("Pais, departamento y cargo preparados.");

        // ==========================================
        // 2. CREAR EMPLEADO PERMANENTE
        // ==========================================

        EmpleadoPermanente permanente = new EmpleadoPermanente(25000);

        permanente.setNombre("Empleado");
        permanente.setApellido("Permanente Prueba");
        permanente.setIdentidad("IDENTIDAD-TEST-001");
        permanente.setPais(pais);
        permanente.setDepartamento(departamento);
        permanente.setCargo(cargo);

        boolean insertadoPermanente = empleadoDAO.insertar(permanente);

        System.out.println("Permanente insertado: " + insertadoPermanente);
        System.out.println("ID permanente: " + permanente.getId());

        // ==========================================
        // 3. CREAR EMPLEADO POR HORA
        // ==========================================

        EmpleadoPorHora porHora = new EmpleadoPorHora(150, 170);

        porHora.setNombre("Empleado");
        porHora.setApellido("Por Hora Prueba");
        porHora.setIdentidad("IDENTIDAD-TEST-002");
        porHora.setPais(pais);
        porHora.setDepartamento(departamento);
        porHora.setCargo(cargo);

        boolean insertadoPorHora = empleadoDAO.insertar(porHora);

        System.out.println("Por hora insertado: " + insertadoPorHora);
        System.out.println("ID por hora: " + porHora.getId());

        // ==========================================
        // 4. CREAR EMPLEADO POR COMISION
        // ==========================================

        EmpleadoPorComision porComision =
                new EmpleadoPorComision(15000, 50000, 0.10);

        porComision.setNombre("Empleado");
        porComision.setApellido("Por Comision Prueba");
        porComision.setIdentidad("IDENTIDAD-TEST-003");
        porComision.setPais(pais);
        porComision.setDepartamento(departamento);
        porComision.setCargo(cargo);

        boolean insertadoComision = empleadoDAO.insertar(porComision);

        System.out.println("Por comision insertado: " + insertadoComision);
        System.out.println("ID por comision: " + porComision.getId());

        // ==========================================
        // 5. LISTAR EMPLEADOS
        // ==========================================

        System.out.println("\n=== LISTA DE EMPLEADOS ===");

        List<Empleado> empleados = empleadoDAO.listarTodos();

        for (Empleado e : empleados) {
            System.out.println(
                    "ID: " + e.getId()
                    + " | Nombre: " + e.getNombre()
                    + " " + e.getApellido()
                    + " | Identidad: " + e.getIdentidad()
                    + " | Tipo: " + e.getClass().getSimpleName()
                    + " | Salario: " + e.calcularSalario()
            );
        }

        // ==========================================
        // 6. BUSCAR EMPLEADO PERMANENTE
        // ==========================================

        System.out.println("\n=== BUSCAR EMPLEADO ===");

        Empleado encontrado =
                empleadoDAO.buscarPorId(permanente.getId());

        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado.getNombre()
                    + " " + encontrado.getApellido());

            System.out.println("Clase recuperada: "
                    + encontrado.getClass().getSimpleName());

            System.out.println("Salario calculado: "
                    + encontrado.calcularSalario());
        }

        // ==========================================
        // 7. ACTUALIZAR EMPLEADO PERMANENTE
        // ==========================================

        System.out.println("\n=== ACTUALIZAR EMPLEADO ===");

        permanente.setApellido("Permanente Actualizado");
        permanente.setSalarioMensual(30000);

        boolean actualizado = empleadoDAO.actualizar(permanente);

        System.out.println("Actualizado: " + actualizado);

        // ==========================================
        // 8. ELIMINAR EMPLEADOS DE PRUEBA
        // ==========================================

        System.out.println("\n=== ELIMINAR EMPLEADOS DE PRUEBA ===");

        boolean eliminadoPermanente =
                empleadoDAO.eliminar(permanente.getId());

        boolean eliminadoPorHora =
                empleadoDAO.eliminar(porHora.getId());

        boolean eliminadoComision =
                empleadoDAO.eliminar(porComision.getId());

        System.out.println("Permanente eliminado: " + eliminadoPermanente);
        System.out.println("Por hora eliminado: " + eliminadoPorHora);
        System.out.println("Por comision eliminado: " + eliminadoComision);

        System.out.println("\n=== PRUEBA FINALIZADA ===");
    }
}
