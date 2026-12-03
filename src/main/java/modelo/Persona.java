package modelo;

/**
 * Clase base para las personas del sistema.
 * Mantiene sus atributos encapsulados y normaliza los textos recibidos.
 */
public abstract class Persona implements Identificable<Integer> {

    private int id;
    private String nombre;
    private String apellido;
    private String identidad;

    public Persona() {
    }

    public Persona(int id, String nombre, String apellido, String identidad) {
        setId(id);
        setNombre(nombre);
        setApellido(apellido);
        setIdentidad(identidad);
    }

    @Override
    public Integer getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El ID no puede ser negativo.");
        }
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = normalizarTexto(nombre);
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = normalizarTexto(apellido);
    }

    public String getIdentidad() {
        return identidad;
    }

    public void setIdentidad(String identidad) {
        this.identidad = normalizarTexto(identidad);
    }

    private String normalizarTexto(String valor) {
        return valor == null ? null : valor.trim();
    }

    @Override
    public String toString() {
        return "Persona{"
                + "id=" + id
                + ", nombre='" + nombre + "'"
                + ", apellido='" + apellido + "'"
                + ", identidad='" + identidad + "'"
                + '}';
    }
}
