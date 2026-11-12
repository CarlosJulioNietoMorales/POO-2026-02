package ejercicio5;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class LeerArchivo {

    /** Devuelve el contenido del archivo, línea por línea. Lanza IOException si no se puede leer. */
    public static String leer(String nombreArchivo) throws IOException {
        FileInputStream archivo = new FileInputStream(nombreArchivo); // flujo de bytes
        try {
            InputStreamReader conversor = new InputStreamReader(archivo, StandardCharsets.UTF_8); // bytes -> caracteres
            BufferedReader filtro = new BufferedReader(conversor); // lectura eficiente por líneas
            StringBuilder contenido = new StringBuilder();
            String linea = filtro.readLine();
            while (linea != null) {
                contenido.append(linea).append("\n");
                linea = filtro.readLine();
            }
            filtro.close(); // cierra el archivo
            return contenido.toString();
        } finally {
            archivo.close();
        }
    }
}
