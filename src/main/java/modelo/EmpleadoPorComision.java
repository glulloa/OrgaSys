/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

public class EmpleadoPorComision extends Empleado {

    private double salarioBase;
    private double ventasMensuales;
    private double porcentajeComision;

    public EmpleadoPorComision() {
    }

    public EmpleadoPorComision(double salarioBase, double ventasMensuales, double porcentajeComision) {
        this.salarioBase = salarioBase;
        this.ventasMensuales = ventasMensuales;
        this.porcentajeComision = porcentajeComision;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public double getVentasMensuales() {
        return ventasMensuales;
    }

    public void setVentasMensuales(double ventasMensuales) {
        this.ventasMensuales = ventasMensuales;
    }

    public double getPorcentajeComision() {
        return porcentajeComision;
    }

    public void setPorcentajeComision(double porcentajeComision) {
        this.porcentajeComision = porcentajeComision;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (ventasMensuales * porcentajeComision);
    }

    @Override
    public String toString() {
        return "EmpleadoPorComision{" +
                "salarioBase=" + salarioBase +
                ", ventasMensuales=" + ventasMensuales +
                ", porcentajeComision=" + porcentajeComision +
                ", salario=" + calcularSalario() +
                '}';
    }
}
