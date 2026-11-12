package ejercicio5;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import javax.swing.*;

public class FrmLeerArchivo extends JFrame {

    private final JTextField txtRuta = new JTextField("prueba.txt", 26);
    private final JTextArea txtContenido = new JTextArea(10, 36);
    private final JLabel lblEstado = new JLabel(" ");
    private final JButton btnExaminar = new JButton("Examinar...");
    private final JButton btnLeer = new JButton("Leer archivo");
    private final JButton btnLimpiar = new JButton("Limpiar");

    public FrmLeerArchivo() {
        super("Ejercicio 6.8 - Lectura de archivos");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        txtRuta.setName("txtRuta");
        txtContenido.setName("txtContenido");
        lblEstado.setName("lblEstado");
        btnExaminar.setName("btnExaminar");
        btnLeer.setName("btnLeer");
        btnLimpiar.setName("btnLimpiar");

        txtContenido.setEditable(false);
        txtContenido.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        JPanel pnlRuta = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlRuta.setBorder(BorderFactory.createTitledBorder("Archivo de texto"));
        pnlRuta.add(new JLabel("Ruta:"));
        pnlRuta.add(txtRuta);
        pnlRuta.add(btnExaminar);

        JScrollPane scroll = new JScrollPane(txtContenido);
        scroll.setBorder(BorderFactory.createTitledBorder("Contenido"));

        JPanel pnlBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pnlBotones.add(btnLeer);
        pnlBotones.add(btnLimpiar);
        JPanel abajo = new JPanel(new BorderLayout());
        abajo.add(lblEstado, BorderLayout.NORTH);
        abajo.add(pnlBotones, BorderLayout.SOUTH);

        JPanel raiz = new JPanel(new BorderLayout(6, 6));
        raiz.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        raiz.add(pnlRuta, BorderLayout.NORTH);
        raiz.add(scroll, BorderLayout.CENTER);
        raiz.add(abajo, BorderLayout.SOUTH);
        setContentPane(raiz);

        btnExaminar.addActionListener(e -> examinar());
        btnLeer.addActionListener(e -> leer());
        btnLimpiar.addActionListener(e -> {
            txtContenido.setText("");
            mostrarEstado(" ", false);
        });
        pack();
        setLocationRelativeTo(null);
    }

    private void examinar() {
        JFileChooser selector = new JFileChooser(new File("."));
        if (selector.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            txtRuta.setText(selector.getSelectedFile().getPath());
        }
    }

    private void leer() {
        try {
            String contenido = LeerArchivo.leer(txtRuta.getText().trim());
            txtContenido.setText(contenido);
            txtContenido.setCaretPosition(0);
            int lineas = contenido.isEmpty() ? 0 : contenido.split("\n", -1).length - 1;
            mostrarEstado("Archivo leído correctamente (" + lineas + " líneas).", false);
        } catch (IOException e) {
            txtContenido.setText("");
            mostrarEstado("No se pudo leer el archivo.", true);
        }
    }

    private void mostrarEstado(String mensaje, boolean error) {
        lblEstado.setForeground(error ? new Color(0xB71C1C) : new Color(0x1B5E20));
        lblEstado.setText(mensaje);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                for (UIManager.LookAndFeelInfo i : UIManager.getInstalledLookAndFeels()) {
                    if ("Nimbus".equals(i.getName())) UIManager.setLookAndFeel(i.getClassName());
                }
            } catch (Exception ignorada) { }
            new FrmLeerArchivo().setVisible(true);
        });
    }
}
