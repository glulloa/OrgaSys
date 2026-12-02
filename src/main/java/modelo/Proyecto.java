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

public class Proyecto implements Identificable<Integer> {

    private int id;
    private String nombre;
    private double presupuesto;
    private LocalDate inicio;
    private LocalDate fin;

    public Proyecto() {
    }

    public Proyecto(int id, String nombre, double presupuesto,
            LocalDate inicio, LocalDate fin) {
        this.id = id;
        this.nombre = nombre;
        this.presupuesto = presupuesto;
        this.inicio = inicio;
        this.fin = fin;
    }

    @Override
    public Integer getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(double presupuesto) {
        this.presupuesto = presupuesto;
    }

    public LocalDate getInicio() {
        return inicio;
    }

    public void setInicio(LocalDate inicio) {
        this.inicio = inicio;
    }

    public LocalDate getFin() {
        return fin;
    }

    public void setFin(LocalDate fin) {
        this.fin = fin;
    }

    @Override
    public String toString() {
        return "Proyecto{"
                + "id=" + id
                + ", nombre='" + nombre + '\''
                + ", presupuesto=" + presupuesto
                + ", inicio=" + inicio
                + ", fin=" + fin
                + '}';
    }
}