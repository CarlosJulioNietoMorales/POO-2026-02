package contactos;

import contactos.persistencia.ContactoArchivoRepositorio;
import contactos.servicio.ContactoServicio;
import contactos.vista.VentanaContactos;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Punto de entrada. Uso: java -cp out contactos.Main [ruta/al/archivo.txt]
 * Por defecto usa data/friendsContact.txt.
 */
public class Main {

    public static void main(String[] args) {
        Path archivo = args.length > 0 ? Paths.get(args[0]) : Paths.get("data", "friendsContact.txt");

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            } catch (Exception ignorada) {
                // si Nimbus no está disponible se usa el aspecto por defecto
            }
            try {
                ContactoServicio servicio = new ContactoServicio(new ContactoArchivoRepositorio(archivo));
                new VentanaContactos(servicio).setVisible(true);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null,
                        "No se pudo abrir el archivo de contactos:\n" + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
