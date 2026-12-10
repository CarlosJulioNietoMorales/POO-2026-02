package contactos.servicio;

import contactos.modelo.Contacto;
import contactos.persistencia.ContactoArchivoRepositorio;
import contactos.persistencia.ContactoRepositorio;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Lógica de negocio: valida los datos y coordina las operaciones CRUD
 * sobre el repositorio.
 */
public class ContactoServicio {

    private static final Pattern TELEFONO = Pattern.compile("\\d{7,15}");
    private static final int MAX_NOMBRE = 60;

    private final ContactoRepositorio repositorio;

    public ContactoServicio(ContactoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    /** Create */
    public void crear(String nombre, String telefono) throws ContactoException {
        Contacto nuevo = validar(nombre, telefono);
        try {
            for (Contacto existente : repositorio.listar()) {
                if (existente.getNombre().equalsIgnoreCase(nuevo.getNombre())) {
                    throw new ContactoException("Ya existe un contacto con el nombre \""
                            + existente.getNombre() + "\".");
                }
                if (existente.getTelefono().equals(nuevo.getTelefono())) {
                    throw new ContactoException("Ese teléfono ya pertenece a " + existente.getNombre() + ".");
                }
            }
            repositorio.agregar(nuevo);
        } catch (IOException e) {
            throw errorDeArchivo(e);
        }
    }

    /** Read: todos los contactos. */
    public List<Contacto> listar() throws ContactoException {
        try {
            return repositorio.listar();
        } catch (IOException e) {
            throw errorDeArchivo(e);
        }
    }

    /** Read: contactos cuyo nombre contiene el texto indicado (sin distinguir mayúsculas). */
    public List<Contacto> buscar(String fragmento) throws ContactoException {
        String filtro = fragmento == null ? "" : fragmento.trim().toLowerCase(Locale.ROOT);
        List<Contacto> resultado = new ArrayList<>();
        for (Contacto c : listar()) {
            if (c.getNombre().toLowerCase(Locale.ROOT).contains(filtro)) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    /** Update: cambia el teléfono del contacto identificado por su nombre. */
    public void actualizar(String nombre, String telefono) throws ContactoException {
        Contacto datos = validar(nombre, telefono);
        try {
            for (Contacto existente : repositorio.listar()) {
                boolean otroContacto = !existente.getNombre().equalsIgnoreCase(datos.getNombre());
                if (otroContacto && existente.getTelefono().equals(datos.getTelefono())) {
                    throw new ContactoException("Ese teléfono ya pertenece a " + existente.getNombre() + ".");
                }
            }
            if (!repositorio.actualizar(datos)) {
                throw new ContactoException("No existe un contacto con el nombre \"" + datos.getNombre() + "\".");
            }
        } catch (IOException e) {
            throw errorDeArchivo(e);
        }
    }

    /** Delete */
    public void eliminar(String nombre) throws ContactoException {
        if (nombre == null || nombre.isBlank()) {
            throw new ContactoException("Indique el nombre del contacto a eliminar.");
        }
        try {
            if (!repositorio.eliminar(nombre.trim())) {
                throw new ContactoException("No existe un contacto con el nombre \"" + nombre.trim() + "\".");
            }
        } catch (IOException e) {
            throw errorDeArchivo(e);
        }
    }

    private Contacto validar(String nombre, String telefono) throws ContactoException {
        String n = nombre == null ? "" : nombre.trim();
        String t = telefono == null ? "" : telefono.trim();

        if (n.isEmpty()) {
            throw new ContactoException("El nombre es obligatorio.");
        }
        if (n.contains(ContactoArchivoRepositorio.SEPARADOR) || n.contains("\n") || n.contains("\r")) {
            throw new ContactoException("El nombre no puede contener el carácter '"
                    + ContactoArchivoRepositorio.SEPARADOR + "'.");
        }
        if (n.length() > MAX_NOMBRE) {
            throw new ContactoException("El nombre no puede superar " + MAX_NOMBRE + " caracteres.");
        }
        if (!TELEFONO.matcher(t).matches()) {
            throw new ContactoException("El teléfono debe tener entre 7 y 15 dígitos (solo números).");
        }
        return new Contacto(n, t);
    }

    private ContactoException errorDeArchivo(IOException e) {
        return new ContactoException("No se pudo acceder al archivo de contactos: " + e.getMessage(), e);
    }
}
