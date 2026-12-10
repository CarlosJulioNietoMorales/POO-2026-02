package contactos.modelo;

/**
 * Entidad que representa un contacto (amigo) con nombre y número de teléfono.
 */
public class Contacto {

    private final String nombre;
    private String telefono;

    public Contacto(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return nombre + " (" + telefono + ")";
    }
}
