package hotel;

/**
 * Huésped del hotel.
 * @version 1.0/2026
 */
public class Huesped {

    private final String nombre;
    private final String apellidos;
    private final String documento;

    public Huesped(String nombre, String apellidos, String documento) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.documento = documento;
    }

    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public String getDocumento() { return documento; }

    @Override
    public String toString() { return nombre + " " + apellidos; }
}
