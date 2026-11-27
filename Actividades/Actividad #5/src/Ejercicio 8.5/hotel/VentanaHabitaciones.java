package hotel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

/**
 * Presenta las diez habitaciones con su estado y permite seleccionar
 * la habitación a ocupar.
 * @version 1.0/2026
 */
public class VentanaHabitaciones extends JDialog implements ActionListener {

    private final VentanaPrincipal principal;
    private final Hotel hotel;
    private final List<JLabel> etiquetasEstado = new ArrayList<>();
    private JTextField txtNumero;
    private JButton btnOcupar, btnCerrar;

    public VentanaHabitaciones(VentanaPrincipal principal, Hotel hotel) {
        super(principal, "Consultar habitaciones", true);
        this.principal = principal;
        this.hotel = hotel;
        inicio();
    }

    private void inicio() {
        // Cuadrícula de 5 filas x 2 columnas con las habitaciones
        JPanel cuadricula = new JPanel(new GridLayout(5, 2, 10, 10));
        cuadricula.setBorder(BorderFactory.createEmptyBorder(14, 14, 6, 14));
        for (Habitacion h : hotel.getHabitaciones()) {
            JPanel tarjeta = new JPanel(new GridLayout(3, 1));
            tarjeta.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.GRAY),
                    BorderFactory.createEmptyBorder(4, 10, 4, 10)));
            JLabel numero = new JLabel("Habitación " + h.getNumero());
            numero.setFont(numero.getFont().deriveFont(Font.BOLD));
            JLabel precio = new JLabel(Hotel.moneda(h.getPrecioPorDia()) + " por día");
            JLabel estado = new JLabel();
            etiquetasEstado.add(estado);
            tarjeta.add(numero);
            tarjeta.add(precio);
            tarjeta.add(estado);
            cuadricula.add(tarjeta);
        }

        txtNumero = new JTextField(4);
        btnOcupar = new JButton("Ocupar habitación");
        btnCerrar = new JButton("Cerrar");
        btnOcupar.addActionListener(this);
        btnCerrar.addActionListener(this);
        JPanel seleccion = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 10));
        seleccion.add(new JLabel("Número de habitación a ocupar:"));
        seleccion.add(txtNumero);
        seleccion.add(btnOcupar);
        seleccion.add(btnCerrar);

        getContentPane().add(cuadricula, BorderLayout.CENTER);
        getContentPane().add(seleccion, BorderLayout.SOUTH);
        actualizar();
        pack();
        setLocationRelativeTo(principal);
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    /** Refresca el estado (disponible / no disponible) de cada habitación. */
    public void actualizar() {
        for (Habitacion h : hotel.getHabitaciones()) {
            JLabel estado = etiquetasEstado.get(h.getNumero() - 1);
            if (h.estaDisponible()) {
                estado.setText("Disponible");
                estado.setForeground(new Color(0, 110, 0));
            } else {
                estado.setText("No disponible");
                estado.setForeground(new Color(170, 0, 0));
            }
        }
        principal.actualizarEstado();
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == btnCerrar) {
            dispose();
            return;
        }
        try {
            int numero = Integer.parseInt(txtNumero.getText().trim());
            Habitacion habitacion = hotel.buscar(numero);
            if (!habitacion.estaDisponible()) {
                throw new IllegalStateException("La habitación " + numero + " está ocupada. "
                        + "Seleccione una habitación disponible.");
            }
            new VentanaRegistro(this, habitacion).setVisible(true);
            actualizar();
            txtNumero.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Debe ingresar un número de habitación válido.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException | IllegalStateException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
