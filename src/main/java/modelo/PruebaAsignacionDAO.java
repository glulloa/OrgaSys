/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

import dao.AsignacionDAO;
import dao.EmpleadoDAO;
import dao.PaisDAO;
import dao.DepartamentoDAO;
import dao.CargoDAO;
import dao.ProyectoDAO;

import java.time.LocalDate;
import java.util.List;

public class PruebaAsignacionDAO {

    public static void main(String[] args) throws java.sql.SQLException {

        AsignacionDAO asignacionDAO = new AsignacionDAO();
        EmpleadoDAO empleadoDAO = new EmpleadoDAO();
        PaisDAO paisDAO = new PaisDAO();
        DepartamentoDAO departamentoDAO = new DepartamentoDAO();
        CargoDAO cargoDAO = new CargoDAO();
        ProyectoDAO proyectoDAO = new ProyectoDAO();

        System.out.println("=== PRUEBA ASIGNACION DAO ===");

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

        Departamento departamento = null;

        for (Departamento d : departamentoDAO.listarTodos()) {
            if (d.getNombre().equals("Departamento Prueba Empleado")) {
                departamento = d;
                break;
            }
        }

        Cargo cargo = null;

        for (Cargo c : cargoDAO.listarTodos()) {
            if (c.getNombre().equals("Cargo Prueba Empleado")) {
                cargo = c;
                break;
            }
        }

        if (pais == null || departamento == null || cargo == null) {
            System.out.println("Faltan datos auxiliares.");
            return;
        }

        // ==========================================
        // 2. CREAR EMPLEADO DE PRUEBA
        // ==========================================

        String identidadUnica = "ASIG-" + System.currentTimeMillis();

        EmpleadoPermanente empleado = new EmpleadoPermanente(25000);

        empleado.setNombre("Empleado");
        empleado.setApellido("Prueba Asignacion");
        empleado.setIdentidad(identidadUnica);
        empleado.setPais(pais);
        empleado.setDepartamento(departamento);
        empleado.setCargo(cargo);

        boolean empleadoInsertado = empleadoDAO.insertar(empleado);

        System.out.println("Empleado insertado: " + empleadoInsertado);
        System.out.println("ID empleado: " + empleado.getId());

        // ==========================================
        // 3. CREAR PROYECTOS DE PRUEBA
        // ==========================================

        String sufijo = String.valueOf(System.currentTimeMillis());

        Proyecto proyecto1 = new Proyecto(
                0,
                "Proyecto Asignacion 1 " + sufijo,
                50000,
                LocalDate.now(),
                LocalDate.now().plusMonths(3)
        );

        Proyecto proyecto2 = new Proyecto(
                0,
                "Proyecto Asignacion 2 " + sufijo,
                30000,
                LocalDate.now(),
                LocalDate.now().plusMonths(2)
        );

        boolean proyecto1Insertado = proyectoDAO.insertar(proyecto1);
        boolean proyecto2Insertado = proyectoDAO.insertar(proyecto2);

        System.out.println("Proyecto 1 insertado: " + proyecto1Insertado);
        System.out.println("ID proyecto 1: " + proyecto1.getId());

        System.out.println("Proyecto 2 insertado: " + proyecto2Insertado);
        System.out.println("ID proyecto 2: " + proyecto2.getId());

        // ==========================================
        // 4. INSERTAR ASIGNACION DE 30 HORAS
        // ==========================================

        Asignacion asignacion1 = new Asignacion(
                0,
                empleado,
                proyecto1,
                30
        );

        boolean insertada1 = asignacionDAO.insertar(asignacion1);

        System.out.println("\n=== INSERTAR ASIGNACION ===");
        System.out.println("Asignacion de 30 horas: " + insertada1);
        System.out.println("ID asignacion: " + asignacion1.getId());

        // ==========================================
        // 5. PROBAR ASIGNACION DUPLICADA
        // ==========================================

        System.out.println("\n=== PROBAR DUPLICADO ===");

        Asignacion duplicada = new Asignacion(
                0,
                empleado,
                proyecto1,
                5
        );

        boolean insertadaDuplicada = asignacionDAO.insertar(duplicada);

        System.out.println("Asignacion duplicada aceptada: "
                + insertadaDuplicada);

        // ==========================================
        // 6. PROBAR LIMITE DE 40 HORAS
        // ==========================================

        System.out.println("\n=== PROBAR LIMITE DE HORAS ===");

        Asignacion asignacionExceso = new Asignacion(
                0,
                empleado,
                proyecto2,
                15
        );

        boolean excesoAceptado = asignacionDAO.insertar(asignacionExceso);

        System.out.println("Asignacion de 15 horas aceptada: "
                + excesoAceptado);

        // ==========================================
        // 7. LISTAR ASIGNACIONES
        // ==========================================

        System.out.println("\n=== LISTA DE ASIGNACIONES ===");

        List<Asignacion> asignaciones = asignacionDAO.listarTodos();

        for (Asignacion a : asignaciones) {
            System.out.println(
                    "ID: " + a.getId()
                    + " | Empleado: " + a.getEmpleado().getNombre()
                    + " " + a.getEmpleado().getApellido()
                    + " | Proyecto: " + a.getProyecto().getNombre()
                    + " | Horas: " + a.getHorasSemanales()
            );
        }

        // ==========================================
        // 8. BUSCAR ASIGNACION
        // ==========================================

        System.out.println("\n=== BUSCAR ASIGNACION ===");

        Asignacion encontrada =
                asignacionDAO.buscarPorId(asignacion1.getId());

        if (encontrada != null) {
            System.out.println("Asignacion encontrada.");
            System.out.println("ID: " + encontrada.getId());
            System.out.println("Empleado: "
                    + encontrada.getEmpleado().getNombre()
                    + " " + encontrada.getEmpleado().getApellido());
            System.out.println("Proyecto: "
                    + encontrada.getProyecto().getNombre());
            System.out.println("Horas: "
                    + encontrada.getHorasSemanales());
        }

        // ==========================================
        // 9. ACTUALIZAR ASIGNACION
        // ==========================================

        System.out.println("\n=== ACTUALIZAR ASIGNACION ===");

        asignacion1.setHorasSemanales(35);

        boolean actualizada = asignacionDAO.actualizar(asignacion1);

        System.out.println("Actualizada a 35 horas: " + actualizada);

        // ==========================================
        // 10. PROBAR ACTUALIZACION EXCEDIDA
        // ==========================================

        System.out.println("\n=== PROBAR ACTUALIZACION EXCEDIDA ===");

        asignacion1.setHorasSemanales(41);

        boolean actualizacionExcedida =
                asignacionDAO.actualizar(asignacion1);

        System.out.println("Actualizacion a 41 horas aceptada: "
                + actualizacionExcedida);

        // ==========================================
        // 11. ELIMINAR ASIGNACION DE PRUEBA
        // ==========================================

        System.out.println("\n=== ELIMINAR ASIGNACION ===");

        boolean eliminada =
                asignacionDAO.eliminar(asignacion1.getId());

        System.out.println("Asignacion eliminada: " + eliminada);

        System.out.println("\n=== PRUEBA FINALIZADA ===");
    }
}

