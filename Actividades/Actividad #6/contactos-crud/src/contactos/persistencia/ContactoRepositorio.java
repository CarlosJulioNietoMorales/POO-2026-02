package contactos.persistencia;

import contactos.modelo.Contacto;

import java.io.IOException;
import java.util.List;

/**
 * Contrato de persistencia para los contactos (operaciones CRUD).
 */
public interface ContactoRepositorio {

    /** Create: agrega un contacto al final del almacenamiento. */
    void agregar(Contacto contacto) throws IOException;

    /** Read: devuelve todos los contactos almacenados. */
    List<Contacto> listar() throws IOException;

    /** Update: cambia el teléfono del contacto con ese nombre. @return false si no existe. */
    boolean actualizar(Contacto contacto) throws IOException;

    /** Delete: elimina el contacto con ese nombre. @return false si no existe. */
    boolean eliminar(String nombre) throws IOException;
}
