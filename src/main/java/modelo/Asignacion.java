/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

public class Asignacion implements Identificable<Integer> {

    private int id;
    private Empleado empleado;
    private Proyecto proyecto;
    private double horasSemanales;

    public Asignacion() {
    }

    public Asignacion(int id, Empleado empleado, Proyecto proyecto,
            double horasSemanales) {
        this.id = id;
        this.empleado = empleado;
        this.proyecto = proyecto;
        this.horasSemanales = horasSemanales;
    }

    @Override
    public Integer getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public Proyecto getProyecto() {
        return proyecto;
    }

    public void setProyecto(Proyecto proyecto) {
        this.proyecto = proyecto;
    }

    public double getHorasSemanales() {
        return horasSemanales;
    }

    public void setHorasSemanales(double horasSemanales) {
        this.horasSemanales = horasSemanales;
    }

    @Override
    public String toString() {
        return "Asignacion{"
                + "id=" + id
                + ", empleado=" + empleado
                + ", proyecto=" + proyecto
                + ", horasSemanales=" + horasSemanales
                + '}';
    }
}