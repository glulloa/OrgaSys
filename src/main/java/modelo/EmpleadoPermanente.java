/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

public class EmpleadoPermanente extends Empleado {

    private double salarioMensual;

    public EmpleadoPermanente() {
    }

    public EmpleadoPermanente(double salarioMensual) {
        this.salarioMensual = salarioMensual;
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }

    public void setSalarioMensual(double salarioMensual) {
        this.salarioMensual = salarioMensual;
    }

    @Override
    public double calcularSalario() {
        double ihss = salarioMensual * 0.035;
        double rap = salarioMensual * 0.015;

        return salarioMensual - ihss - rap;
    }

    @Override
    public String toString() {
        return "EmpleadoPermanente{" +
                "salarioMensual=" + salarioMensual +
                ", salarioNeto=" + calcularSalario() +
                '}';
    }
}