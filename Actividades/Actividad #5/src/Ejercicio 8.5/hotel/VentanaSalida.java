package hotel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

/**
 * Ventana para registrar la salida de un huésped: identifica la habitación,
 * solicita la fecha de salida, calcula los días y el total a pagar.
 * @version 1.0/2026
 */
public class VentanaSalida extends JDialog implements ActionListener {

    private final VentanaPrincipal principal;
    private final Habitacion habitacion;
    private JSpinner spnSalida;
    private JLabel lblMensaje, lblDias, lblTotal;
    private JButton btnCalcular, btnRegistrar, btnCancelar;

    public VentanaSalida(VentanaPrincipal principal, Hotel hotel, Habitacion habitacion) {
        super(principal, "Salida de huésped", true);
        this.principal = principal;
        this.habitacion = habitacion;
        inicio();
    }

    private void inicio() {
        spnSalida = Fechas.crearSpinner(habitacion.getFechaIngreso().plusDays(1));
        lblMensaje = new JLabel(" ");
        lblDias = new JLabel("-");
        lblTotal = new JLabel("-");
        btnCalcular = new JButton("Calcular");
        btnRegistrar = new JButton("Registrar salida");
        btnCancelar = new JButton("Cancelar");
        btnRegistrar.setEnabled(false);
        btnCalcular.addActionListener(this);
        btnRegistrar.addActionListener(this);
        btnCancelar.addActionListener(this);
        // Habilita el botón Calcular solo si la fecha de salida es válida
        spnSalida.addChangeListener(e -> validarFecha());

        JPanel datos = new JPanel(new GridBagLayout());
        datos.setBorder(BorderFactory.createEmptyBorder(14, 16, 4, 16));
        agregarFila(datos, 0, "Habitación:", new JLabel(habitacion.getNumero() + " ("
                + Hotel.moneda(habitacion.getPrecioPorDia()) + " por día)"));
        agregarFila(datos, 1, "Huésped:", new JLabel(habitacion.getHuesped().toString()));
        agregarFila(datos, 2, "Documento:", new JLabel(habitacion.getHuesped().getDocumento()));
        agregarFila(datos, 3, "Fecha de ingreso:", new JLabel(habitacion.getFechaIngreso().format(Fechas.FORMATO)));
        agregarFila(datos, 4, "Fecha de salida:", spnSalida);
        agregarFila(datos, 5, "", lblMensaje);
        agregarFila(datos, 6, "Total de días:", lblDias);
        agregarFila(datos, 7, "Total a pagar:", lblTotal);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        botones.add(btnCalcular);
        botones.add(btnRegistrar);
        botones.add(btnCancelar);

        getContentPane().add(datos, BorderLayout.CENTER);
        getContentPane().add(botones, BorderLayout.SOUTH);
        validarFecha();
        pack();
        setLocationRelativeTo(principal);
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

    /** Verifica que la fecha de salida sea mayor a la de ingreso. */
    private void validarFecha() {
        LocalDate salida = Fechas.valor(spnSalida);
        boolean valida = salida.isAfter(habitacion.getFechaIngreso());
        btnCalcular.setEnabled(valida);
        btnRegistrar.setEnabled(false);
        lblDias.setText("-");
        lblTotal.setText("-");
        lblMensaje.setText(valida ? " " : "La fecha de salida debe ser mayor a la de ingreso.");
        lblMensaje.setForeground(new Color(170, 0, 0));
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        Object origen = evento.getSource();
        if (origen == btnCancelar) {
            dispose();
        } else if (origen == btnCalcular) {
            LocalDate salida = Fechas.valor(spnSalida);
            lblDias.setText(String.valueOf(habitacion.calcularDias(salida)));
            lblTotal.setText(Hotel.moneda(habitacion.calcularTotal(salida)));
            btnRegistrar.setEnabled(true);
        } else if (origen == btnRegistrar) {
            int respuesta = JOptionPane.showConfirmDialog(this,
                    "¿Confirma la salida del huésped de la habitación " + habitacion.getNumero() + "?",
                    "Confirmar salida", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (respuesta == JOptionPane.YES_OPTION) {
                habitacion.liberar();
                principal.actualizarEstado();
                JOptionPane.showMessageDialog(this, "Salida registrada. La habitación "
                        + habitacion.getNumero() + " quedó disponible.", "Salida registrada",
                        JOptionPane.INFORMATION_MESSAGE);
                dispose();
            }
        }
    }
}
