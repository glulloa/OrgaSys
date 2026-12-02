/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

public class EmpleadoPorHora extends Empleado {

    private double tarifaPorHora;
    private double horasMensuales;

    public EmpleadoPorHora() {
    }

    public EmpleadoPorHora(double tarifaPorHora, double horasMensuales) {
        this.tarifaPorHora = tarifaPorHora;
        this.horasMensuales = horasMensuales;
    }

    public double getTarifaPorHora() {
        return tarifaPorHora;
    }

    public void setTarifaPorHora(double tarifaPorHora) {
        this.tarifaPorHora = tarifaPorHora;
    }

    public double getHorasMensuales() {
        return horasMensuales;
    }

    public void setHorasMensuales(double horasMensuales) {
        this.horasMensuales = horasMensuales;
    }

    @Override
    public double calcularSalario() {
        if (horasMensuales <= 160) {
            return tarifaPorHora * horasMensuales;
        } else {
            double salarioNormal = tarifaPorHora * 160;
            double horasExtra = horasMensuales - 160;
            double pagoHorasExtra = horasExtra * tarifaPorHora * 1.5;

            return salarioNormal + pagoHorasExtra;
        }
    }

    @Override
    public String toString() {
        return "EmpleadoPorHora{" +
                "tarifaPorHora=" + tarifaPorHora +
                ", horasMensuales=" + horasMensuales +
                ", salario=" + calcularSalario() +
                '}';
    }
}
