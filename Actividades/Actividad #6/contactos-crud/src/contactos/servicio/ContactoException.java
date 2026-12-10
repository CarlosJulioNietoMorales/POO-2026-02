package contactos.servicio;

/**
 * Error de negocio: datos inválidos, contacto duplicado, contacto inexistente
 * o fallo al acceder al archivo. El mensaje se puede mostrar directamente al usuario.
 */
public class ContactoException extends Exception {

    public ContactoException(String mensaje) {
        super(mensaje);
    }

    public ContactoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
