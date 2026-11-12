package ejercicio2;

import java.awt.*;
import javax.swing.*;

public class FrmVendedor extends JFrame {

    private final JTextField txtNombre = new JTextField(20);
    private final JTextField txtApellidos = new JTextField(20);
    private final JTextField txtEdad = new JTextField(6);
    private final JTextArea txtDatos = new JTextArea(4, 28);
    private final JLabel lblEstado = new JLabel(" ");
    private final JButton btnCrear = new JButton("Crear vendedor");
    private final JButton btnLimpiar = new JButton("Limpiar");

    public FrmVendedor() {
        super("Ejercicio 6.5 - Vendedor");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        txtNombre.setName("txtNombre");
        txtApellidos.setName("txtApellidos");
        txtEdad.setName("txtEdad");
        txtDatos.setName("txtDatos");
        lblEstado.setName("lblEstado");
        btnCrear.setName("btnCrear");
        btnLimpiar.setName("btnLimpiar");
        construirInterfaz();
        btnCrear.addActionListener(e -> crearVendedor());
        btnLimpiar.addActionListener(e -> limpiar());
        pack();
        setLocationRelativeTo(null);
    }

    private void construirInterfaz() {
        txtDatos.setEditable(false);
        txtDatos.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBorder(BorderFactory.createTitledBorder("Datos del vendedor"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 6, 4, 6);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0; c.gridy = 0; pnlForm.add(new JLabel("Nombre:"), c);
        c.gridx = 1; pnlForm.add(txtNombre, c);
        c.gridx = 0; c.gridy = 1; pnlForm.add(new JLabel("Apellidos:"), c);
        c.gridx = 1; pnlForm.add(txtApellidos, c);
        c.gridx = 0; c.gridy = 2; pnlForm.add(new JLabel("Edad:"), c);
        c.gridx = 1; pnlForm.add(txtEdad, c);

        JPanel pnlBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        pnlBotones.add(btnCrear);
        pnlBotones.add(btnLimpiar);

        JScrollPane scroll = new JScrollPane(txtDatos);
        scroll.setBorder(BorderFactory.createTitledBorder("Vendedor creado (imprimir)"));

        JPanel pnlCentro = new JPanel(new BorderLayout());
        pnlCentro.add(pnlForm, BorderLayout.NORTH);
        pnlCentro.add(pnlBotones, BorderLayout.CENTER);

        JPanel raiz = new JPanel(new BorderLayout(8, 8));
        raiz.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        raiz.add(pnlCentro, BorderLayout.NORTH);
        raiz.add(scroll, BorderLayout.CENTER);
        raiz.add(lblEstado, BorderLayout.SOUTH);
        setContentPane(raiz);
    }

    private void crearVendedor() {
        try {
            String nombre = txtNombre.getText().trim();
            String apellidos = txtApellidos.getText().trim();
            if (nombre.isEmpty() || apellidos.isEmpty()) {
                throw new IllegalArgumentException("Nombre y apellidos son obligatorios");
            }
            int edad = Integer.parseInt(txtEdad.getText().trim());
            Vendedor vendedor = new Vendedor(nombre, apellidos);
            vendedor.verificarEdad(edad);
            txtDatos.setText(vendedor.imprimir());
            mostrarEstado("Vendedor creado correctamente.", false);
        } catch (NumberFormatException e) {
            txtDatos.setText("");
            mostrarEstado("Error: la edad debe ser un número entero.", true);
        } catch (IllegalArgumentException e) {
            txtDatos.setText("");
            mostrarEstado("Error: " + e.getMessage(), true);
        }
    }

    private void limpiar() {
        txtNombre.setText("");
        txtApellidos.setText("");
        txtEdad.setText("");
        txtDatos.setText("");
        mostrarEstado(" ", false);
        txtNombre.requestFocus();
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
            new FrmVendedor().setVisible(true);
        });
    }
}
