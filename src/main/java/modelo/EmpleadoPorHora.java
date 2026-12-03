package modelo;

/**
 * Empleado remunerado según tarifa y horas trabajadas al mes.
 */
public class EmpleadoPorHora extends Empleado {

    private double tarifaPorHora;
    private double horasMensuales;

    public EmpleadoPorHora() {
    }

    public EmpleadoPorHora(double tarifaPorHora, double horasMensuales) {
        setTarifaPorHora(tarifaPorHora);
        setHorasMensuales(horasMensuales);
    }

    public double getTarifaPorHora() {
        return tarifaPorHora;
    }

    public void setTarifaPorHora(double tarifaPorHora) {
        validarValorNoNegativo(tarifaPorHora, "tarifa por hora");
        this.tarifaPorHora = tarifaPorHora;
    }

    public double getHorasMensuales() {
        return horasMensuales;
    }

    public void setHorasMensuales(double horasMensuales) {
        validarValorNoNegativo(horasMensuales, "horas mensuales");
        this.horasMensuales = horasMensuales;
    }

    private void validarValorNoNegativo(double valor, String campo) {
        if (!Double.isFinite(valor) || valor < 0) {
            throw new IllegalArgumentException(
                    "El valor de " + campo
                    + " debe ser un número válido y no negativo.");
        }
    }

    @Override
    public double calcularSalario() {
        if (horasMensuales <= 160) {
            return tarifaPorHora * horasMensuales;
        }

        double salarioNormal = tarifaPorHora * 160;
        double horasExtra = horasMensuales - 160;
        double pagoHorasExtra = horasExtra * tarifaPorHora * 1.5;

        return salarioNormal + pagoHorasExtra;
    }

    @Override
    public String toString() {
        return "EmpleadoPorHora{"
                + "tarifaPorHora=" + tarifaPorHora
                + ", horasMensuales=" + horasMensuales
                + ", salario=" + calcularSalario()
                + '}';
    }
}

