/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Empresa {

    private String nombre;

    private List<Departamento> departamentos;
    private List<Empleado> empleados;
    private List<Proyecto> proyectos;

    private Map<Integer, Departamento> departamentosPorId;
    private Map<Integer, Empleado> empleadosPorId;
    private Map<Integer, Proyecto> proyectosPorId;

    public Empresa() {
        departamentos = new ArrayList<>();
        empleados = new ArrayList<>();
        proyectos = new ArrayList<>();

        departamentosPorId = new HashMap<>();
        empleadosPorId = new HashMap<>();
        proyectosPorId = new HashMap<>();
    }

    public Empresa(String nombre) {
        this();
        this.nombre = nombre;
    }

    public void agregarDepartamento(Departamento departamento) {
        departamentos.add(departamento);
        departamentosPorId.put(departamento.getId(), departamento);
    }

    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
        empleadosPorId.put(empleado.getId(), empleado);
    }

    public void agregarProyecto(Proyecto proyecto) {
        proyectos.add(proyecto);
        proyectosPorId.put(proyecto.getId(), proyecto);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Departamento> getDepartamentos() {
        return Collections.unmodifiableList(departamentos);
    }

    public List<Empleado> getEmpleados() {
        return Collections.unmodifiableList(empleados);
    }

    public List<Proyecto> getProyectos() {
        return Collections.unmodifiableList(proyectos);
    }

    public Map<Integer, Departamento> getDepartamentosPorId() {
        return Collections.unmodifiableMap(departamentosPorId);
    }

    public Map<Integer, Empleado> getEmpleadosPorId() {
        return Collections.unmodifiableMap(empleadosPorId);
    }

    public Map<Integer, Proyecto> getProyectosPorId() {
        return Collections.unmodifiableMap(proyectosPorId);
    }

    @Override
    public String toString() {
        return "Empresa{"
                + "nombre='" + nombre + '\''
                + ", departamentos=" + departamentos.size()
                + ", empleados=" + empleados.size()
                + ", proyectos=" + proyectos.size()
                + '}';
    }
}