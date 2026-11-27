package hotel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

/**
 * Ventana para registrar el ingreso de un huésped: fecha de ingreso,
 * nombre, apellidos y número de documento. Todos los campos son obligatorios.
 * @version 1.0/2026
 */
public class VentanaRegistro extends JDialog implements ActionListener {

    private final Habitacion habitacion;
    private JSpinner spnFecha;
    private JTextField txtNombre, txtApellidos, txtDocumento;
    private JButton btnRegistrar, btnCancelar;

    public VentanaRegistro(Dialog propietario, Habitacion habitacion) {
        super(propietario, "Registro de huésped", true);
        this.habitacion = habitacion;
        inicio(propietario);
    }

    private void inicio(Dialog propietario) {
        JLabel encabezado = new JLabel("Habitación " + habitacion.getNumero() + " - "
                + Hotel.moneda(habitacion.getPrecioPorDia()) + " por día", SwingConstants.CENTER);
        encabezado.setFont(encabezado.getFont().deriveFont(Font.BOLD, 14f));
        encabezado.setBorder(BorderFactory.createEmptyBorder(12, 10, 0, 10));

        spnFecha = Fechas.crearSpinner(LocalDate.now());
        txtNombre = new JTextField(18);
        txtApellidos = new JTextField(18);
        txtDocumento = new JTextField(18);

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(BorderFactory.createEmptyBorder(8, 16, 4, 16));
        agregarFila(formulario, 0, "Fecha de ingreso:", spnFecha);
        agregarFila(formulario, 1, "Nombre:", txtNombre);
        agregarFila(formulario, 2, "Apellidos:", txtApellidos);
        agregarFila(formulario, 3, "Documento de identidad:", txtDocumento);

        btnRegistrar = new JButton("Registrar");
        btnCancelar = new JButton("Cancelar");
        btnRegistrar.addActionListener(this);
        btnCancelar.addActionListener(this);
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        botones.add(btnRegistrar);
        botones.add(btnCancelar);

        getContentPane().add(encabezado, BorderLayout.NORTH);
        getContentPane().add(formulario, BorderLayout.CENTER);
        getContentPane().add(botones, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(propietario);
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void agregarFila(JPanel panel, int fila, String etiqueta, JComponent campo) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = fila;
        c.insets = new Insets(4, 4, 4, 4);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0;
        panel.add(new JLabel(etiqueta), c);
        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        panel.add(campo, c);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == btnCancelar) {
            dispose();
            return;
        }
        try {
            String nombre = leerTexto(txtNombre, "Nombre");
            String apellidos = leerTexto(txtApellidos, "Apellidos");
            String documento = txtDocumento.getText().trim();
            if (documento.isEmpty()) {
                throw new IllegalArgumentException("El campo \"Documento de identidad\" es obligatorio.");
            }
            if (!documento.matches("\\d{5,12}")) {
                throw new IllegalArgumentException(
                        "El documento de identidad debe contener solo números (entre 5 y 12 dígitos).");
            }
            habitacion.ocupar(new Huesped(nombre, apellidos, documento), Fechas.valor(spnFecha));
            JOptionPane.showMessageDialog(this, "Huésped registrado correctamente en la habitación "
                    + habitacion.getNumero() + ".", "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (IllegalArgumentException | IllegalStateException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String leerTexto(JTextField campo, String nombre) {
        String texto = campo.getText().trim();
        if (texto.isEmpty()) {
            throw new IllegalArgumentException("El campo \"" + nombre + "\" es obligatorio.");
        }
        if (!texto.matches("[\\p{L}' .-]+")) {
            throw new IllegalArgumentException("El campo \"" + nombre + "\" solo puede contener letras.");
        }
        return texto;
    }
}
