package contactos.persistencia;

import contactos.modelo.Contacto;

import java.io.IOException;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio que guarda los contactos en un archivo de texto plano.
 * <p>
 * Formato de cada línea (igual al de la guía de GeeksforGeeks):
 * <pre>Nombre!Numero</pre>
 * Para Update y Delete se reescribe el contenido usando un archivo temporal
 * ("temp.txt") que luego reemplaza al original, como en la guía.
 */
public class ContactoArchivoRepositorio implements ContactoRepositorio {

    public static final String SEPARADOR = "!";

    private final Path archivo;
    private final Path temporal;

    public ContactoArchivoRepositorio(Path archivo) throws IOException {
        this.archivo = archivo;
        this.temporal = archivo.resolveSibling("temp.txt");

        Path carpeta = archivo.toAbsolutePath().getParent();
        if (carpeta != null) {
            Files.createDirectories(carpeta);
        }
        if (!Files.exists(archivo)) {
            Files.createFile(archivo); // crea el archivo si no existe
        }
    }

    @Override
    public void agregar(Contacto contacto) throws IOException {
        List<Contacto> contactos = listar();
        contactos.add(contacto);
        guardarTodos(contactos);
    }

    @Override
    public List<Contacto> listar() throws IOException {
        List<Contacto> contactos = new ArrayList<>();
        for (String linea : leerLineas()) {
            if (linea.isBlank()) {
                continue;
            }
            String[] partes = linea.split(SEPARADOR, 2);
            if (partes.length == 2) {          // las líneas mal formadas se ignoran
                contactos.add(new Contacto(partes[0].trim(), partes[1].trim()));
            }
        }
        return contactos;
    }

    @Override
    public boolean actualizar(Contacto contacto) throws IOException {
        List<Contacto> contactos = listar();
        boolean encontrado = false;
        for (Contacto actual : contactos) {
            if (actual.getNombre().equalsIgnoreCase(contacto.getNombre())) {
                actual.setTelefono(contacto.getTelefono());
                encontrado = true;
            }
        }
        if (encontrado) {
            guardarTodos(contactos);
        }
        return encontrado;
    }

    @Override
    public boolean eliminar(String nombre) throws IOException {
        List<Contacto> contactos = listar();
        boolean eliminado = contactos.removeIf(c -> c.getNombre().equalsIgnoreCase(nombre));
        if (eliminado) {
            guardarTodos(contactos);
        }
        return eliminado;
    }

    /** Lee las líneas en UTF-8; si el archivo fue guardado en ANSI, reintenta con ISO-8859-1. */
    private List<String> leerLineas() throws IOException {
        try {
            return Files.readAllLines(archivo, StandardCharsets.UTF_8);
        } catch (CharacterCodingException e) {
            return Files.readAllLines(archivo, StandardCharsets.ISO_8859_1);
        }
    }

    /** Escribe todo en el archivo temporal y luego lo mueve sobre el original. */
    private void guardarTodos(List<Contacto> contactos) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (Contacto c : contactos) {
            lineas.add(c.getNombre() + SEPARADOR + c.getTelefono());
        }
        Files.write(temporal, lineas, StandardCharsets.UTF_8);
        Files.move(temporal, archivo, StandardCopyOption.REPLACE_EXISTING);
    }
}
