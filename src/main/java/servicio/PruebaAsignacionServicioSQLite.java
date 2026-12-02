/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

/**
 *
 * @author liz
 */

import dao.EmpleadoDAO;
import dao.ProyectoDAO;
import dao.AsignacionDAO;

import modelo.Empleado;
import modelo.Proyecto;
import modelo.Asignacion;

import excepciones.ReglaNegocioException;
import excepciones.RegistroNoEncontradoException;

import java.util.List;

public class PruebaAsignacionServicioSQLite {

    public static void main(String[] args) throws Exception {

        AsignacionServicioSQLite servicio =
                new AsignacionServicioSQLite();

        EmpleadoDAO empleadoDAO = new EmpleadoDAO();
        ProyectoDAO proyectoDAO = new ProyectoDAO();
        AsignacionDAO asignacionDAO = new AsignacionDAO();

        System.out.println("\n=== PREPARAR PRUEBA ===");

        List<Empleado> empleados =
                empleadoDAO.listarTodos();

        List<Proyecto> proyectos =
                proyectoDAO.listarTodos();

        List<Asignacion> asignaciones =
                asignacionDAO.listarTodos();

        Empleado empleadoSeleccionado = null;
        Proyecto proyectoSeleccionado = null;

        // Buscar una combinación disponible
        for (Empleado empleado : empleados) {

            for (Proyecto proyecto : proyectos) {

                boolean yaAsignado = false;
                double horasActuales = 0;

                for (Asignacion asignacion : asignaciones) {

                    if (asignacion.getEmpleado().getId()
                            == empleado.getId()) {

                        horasActuales +=
                                asignacion.getHorasSemanales();

                        if (asignacion.getProyecto().getId()
                                == proyecto.getId()) {

                            yaAsignado = true;
                        }
                    }
                }

                if (!yaAsignado
                        && horasActuales + 10 <= 40) {

                    empleadoSeleccionado = empleado;
                    proyectoSeleccionado = proyecto;
                    break;
                }
            }

            if (empleadoSeleccionado != null) {
                break;
            }
        }

        if (empleadoSeleccionado == null
                || proyectoSeleccionado == null) {

            System.out.println(
                    "No se encontró una combinación disponible "
                    + "para realizar la prueba.");

            return;
        }

        System.out.println("Empleado seleccionado: "
                + empleadoSeleccionado.getNombre());

        System.out.println("Proyecto seleccionado: "
                + proyectoSeleccionado.getNombre());

        System.out.println("\n=== REGISTRAR ===");

        Asignacion asignacion = new Asignacion(
                0,
                empleadoSeleccionado,
                proyectoSeleccionado,
                10
        );

        servicio.registrarAsignacion(asignacion);

        System.out.println("Asignación registrada.");
        System.out.println("ID generado: " + asignacion.getId());

        System.out.println("\n=== BUSCAR ===");

        Asignacion encontrada =
                servicio.buscarAsignacion(asignacion.getId());

        System.out.println("ID: " + encontrada.getId());

        System.out.println("Empleado: "
                + encontrada.getEmpleado().getNombre());

        System.out.println("Proyecto: "
                + encontrada.getProyecto().getNombre());

        System.out.println("Horas: "
                + encontrada.getHorasSemanales());

        System.out.println("\n=== LISTAR ===");

        List<Asignacion> lista =
                servicio.listarAsignaciones();

        System.out.println("Cantidad de asignaciones: "
                + lista.size());

        System.out.println("\n=== ACTUALIZAR ===");

        asignacion.setHorasSemanales(12);

        servicio.actualizarAsignacion(asignacion);

        Asignacion actualizada =
                servicio.buscarAsignacion(asignacion.getId());

        System.out.println("Horas actualizadas: "
                + actualizada.getHorasSemanales());

        System.out.println("\n=== VALIDAR DUPLICADO ===");

        try {

            Asignacion duplicada = new Asignacion(
                    0,
                    empleadoSeleccionado,
                    proyectoSeleccionado,
                    5
            );

            servicio.registrarAsignacion(duplicada);

            System.out.println(
                    "ERROR: Se aceptó una asignación duplicada.");

        } catch (ReglaNegocioException e) {

            System.out.println(
                    "Validación correcta: " + e.getMessage());
        }

        System.out.println("\n=== VALIDAR HORAS ===");

        try {

            Asignacion invalida = new Asignacion(
                    0,
                    empleadoSeleccionado,
                    proyectoSeleccionado,
                    41
            );

            servicio.registrarAsignacion(invalida);

            System.out.println(
                    "ERROR: Se aceptaron horas inválidas.");

        } catch (ReglaNegocioException e) {

            System.out.println(
                    "Validación correcta: " + e.getMessage());
        }

        System.out.println("\n=== ELIMINAR ===");

        servicio.eliminarAsignacion(asignacion.getId());

        System.out.println("Asignación de prueba eliminada.");

        System.out.println("\n=== COMPROBAR ELIMINACIÓN ===");

        try {

            servicio.buscarAsignacion(asignacion.getId());

            System.out.println(
                    "ERROR: La asignación todavía existe.");

        } catch (RegistroNoEncontradoException e) {

            System.out.println(
                    "Comprobación correcta: la asignación ya no existe.");

            System.out.println(e.getMessage());
        }

        System.out.println("\n=== PRUEBA FINALIZADA ===");
    }
}