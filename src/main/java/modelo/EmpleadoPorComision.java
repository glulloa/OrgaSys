package modelo;

/**
 * Empleado con salario base y comisión sobre sus ventas mensuales.
 * El porcentaje se expresa como fracción: 0.10 representa el 10 %.
 */
public class EmpleadoPorComision extends Empleado {

    private double salarioBase;
    private double ventasMensuales;
    private double porcentajeComision;

    public EmpleadoPorComision() {
    }

    public EmpleadoPorComision(double salarioBase, double ventasMensuales,
                               double porcentajeComision) {
        setSalarioBase(salarioBase);
        setVentasMensuales(ventasMensuales);
        setPorcentajeComision(porcentajeComision);
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        validarValorNoNegativo(salarioBase, "salario base");
        this.salarioBase = salarioBase;
    }

    public double getVentasMensuales() {
        return ventasMensuales;
    }

    public void setVentasMensuales(double ventasMensuales) {
        validarValorNoNegativo(ventasMensuales, "ventas mensuales");
        this.ventasMensuales = ventasMensuales;
    }

    public double getPorcentajeComision() {
        return porcentajeComision;
    }

    public void setPorcentajeComision(double porcentajeComision) {
        if (!Double.isFinite(porcentajeComision)
                || porcentajeComision < 0
                || porcentajeComision > 1) {
            throw new IllegalArgumentException(
                    "El porcentaje de comisión debe estar entre 0.0 y 1.0. "
                    + "Ejemplo: 0.10 representa el 10 %.");
        }
        this.porcentajeComision = porcentajeComision;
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
        return salarioBase + (ventasMensuales * porcentajeComision);
    }

    @Override
    public String toString() {
        return "EmpleadoPorComision{"
                + "salarioBase=" + salarioBase
                + ", ventasMensuales=" + ventasMensuales
                + ", porcentajeComision=" + porcentajeComision
                + ", salario=" + calcularSalario()
                + '}';
    }
}