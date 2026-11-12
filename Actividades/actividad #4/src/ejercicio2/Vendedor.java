package ejercicio2;

public class Vendedor {

    public static final int EDAD_MINIMA = 18;
    public static final int EDAD_MAXIMA = 120;

    private String nombre;
    private String apellidos;
    private int edad;

    public Vendedor(String nombre, String apellidos) {
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    /** Devuelve los datos del vendedor (la versión de consola los imprimía). */
    public String imprimir() {
        return "Nombre del vendedor = " + nombre + "\n"
             + "Apellidos del vendedor = " + apellidos + "\n"
             + "Edad del vendedor = " + edad;
    }

    /** Verifica que la edad esté entre 0 y 120 y que sea mayor de edad; si cumple, la asigna. */
    public void verificarEdad(int edad) {
        if (edad < 0 || edad > EDAD_MAXIMA) {
            throw new IllegalArgumentException("La edad no puede ser negativa ni mayor a 120");
        }
        if (edad < EDAD_MINIMA) {
            throw new IllegalArgumentException("El vendedor debe ser mayor de 18 años");
        }
        this.edad = edad;
    }

    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public int getEdad() { return edad; }
}
