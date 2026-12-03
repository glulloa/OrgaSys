package modelo;

/**
 * Empleado con salario mensual fijo.
 */
public class EmpleadoPermanente extends Empleado {

    private double salarioMensual;

    public EmpleadoPermanente() {
    }

    public EmpleadoPermanente(double salarioMensual) {
        setSalarioMensual(salarioMensual);
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }

    public void setSalarioMensual(double salarioMensual) {
        validarValorNoNegativo(salarioMensual, "salario mensual");
        this.salarioMensual = salarioMensual;
    }

    private void validarValorNoNegativo(double valor, String campo) {
        if (!Double.isFinite(valor) || valor < 0) {
            throw new IllegalArgumentException(
                    "El " + campo + " debe ser un número válido y no negativo.");
        }
    }

    @Override
    public double calcularSalario() {
        double ihss = salarioMensual * 0.035;
        double rap = salarioMensual * 0.015;
        return salarioMensual - ihss - rap;
    }

    @Override
    public String toString() {
        return "EmpleadoPermanente{"
                + "salarioMensual=" + salarioMensual
                + ", salarioNeto=" + calcularSalario()
                + '}';
    }
}