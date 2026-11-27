package nomina;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;

/**
 * Ventana principal del programa de nómina. Contiene la barra de menú con
 * las opciones: Agregar empleado, Calcular nómina y Guardar archivo.
 * @version 1.0/2026
 */
public class VentanaPrincipal extends JFrame implements ActionListener {

    private final Nomina nomina = new Nomina();
    private JMenuItem itemAgregar, itemCalcular, itemGuardar;
    private JLabel lblEstado;

    public VentanaPrincipal() {
        super("Nómina de empleados");
        inicio();
    }

    private void inicio() {
        setSize(460, 260);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        JMenuBar barra = new JMenuBar();
        itemAgregar = new JMenuItem("Agregar empleado");
        itemCalcular = new JMenuItem("Calcular nómina");
        itemGuardar = new JMenuItem("Guardar archivo");
        for (JMenuItem item : new JMenuItem[]{itemAgregar, itemCalcular, itemGuardar}) {
            item.addActionListener(this);
            barra.add(item);
        }
        setJMenuBar(barra);

        JLabel titulo = new JLabel("Sistema de nómina de empleados", SwingConstants.CENTER);
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 20f));
        JLabel ayuda = new JLabel("Use la barra de menú para gestionar la nómina.", SwingConstants.CENTER);
        lblEstado = new JLabel("", SwingConstants.CENTER);

        JPanel centro = new JPanel(new GridLayout(3, 1, 0, 8));
        centro.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));
        centro.add(titulo);
        centro.add(ayuda);
        centro.add(lblEstado);
        getContentPane().add(centro, BorderLayout.CENTER);
        actualizarEstado();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) { salir(); }
        });
    }

    /** Actualiza la etiqueta con el número de empleados registrados. */
    public void actualizarEstado() {
        lblEstado.setText("Empleados registrados: " + nomina.getEmpleados().size());
    }

    public Nomina getNomina() { return nomina; }

    @Override
    public void actionPerformed(ActionEvent evento) {
        Object origen = evento.getSource();
        if (origen == itemAgregar) {
            new VentanaAgregarEmpleado(this, nomina).setVisible(true);
        } else if (origen == itemCalcular) {
            if (nomina.estaVacia()) {
                JOptionPane.showMessageDialog(this, "Aún no hay empleados registrados.",
                        "Sin empleados", JOptionPane.WARNING_MESSAGE);
            } else {
                new VentanaCalcularNomina(this, nomina).setVisible(true);
            }
        } else if (origen == itemGuardar) {
            guardarArchivo();
        }
    }

    private void guardarArchivo() {
        if (nomina.estaVacia()) {
            JOptionPane.showMessageDialog(this, "No hay datos de nómina para guardar.",
                    "Sin empleados", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Seleccione la carpeta donde se guardará " + Nomina.NOMBRE_ARCHIVO);
        selector.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (selector.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File carpeta = selector.getSelectedFile();
            try {
                File archivo = nomina.guardarArchivo(carpeta);
                JOptionPane.showMessageDialog(this, "Archivo guardado en:\n" + archivo.getAbsolutePath(),
                        "Archivo guardado", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "No fue posible guardar el archivo:\n" + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void salir() {
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Desea salir del programa?\nLos datos no guardados se perderán.",
                "Confirmar salida", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (respuesta == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            // Se usa el aspecto por defecto
        }
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
