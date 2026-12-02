/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

public abstract class Empleado extends Persona implements Pagable {

    private Pais pais;
    private Departamento departamento;
    private Cargo cargo;

    public Empleado() {
    }

    public Empleado(int id, String nombre, String apellido, String identidad,
                   Pais pais, Departamento departamento, Cargo cargo) {

        super(id, nombre, apellido, identidad);

        this.pais = pais;
        this.departamento = departamento;
        this.cargo = cargo;
    }

    public Pais getPais() {
        return pais;
    }

    public void setPais(Pais pais) {
        this.pais = pais;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    @Override
    public abstract double calcularSalario();

    @Override
    public String toString() {
        return "Empleado{" +
                "pais=" + pais +
                ", departamento=" + departamento +
                ", cargo=" + cargo +
                '}';
    }
}