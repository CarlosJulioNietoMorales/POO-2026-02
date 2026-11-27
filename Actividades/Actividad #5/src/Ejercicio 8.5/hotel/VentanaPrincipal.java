package hotel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Ventana principal del programa del hotel con las opciones de menú
 * Consultar habitaciones y Salida de huéspedes.
 * @version 1.0/2026
 */
public class VentanaPrincipal extends JFrame implements ActionListener {

    private final Hotel hotel = new Hotel();
    private JMenuItem itemConsultar, itemSalida;
    private JLabel lblDisponibles;

    public VentanaPrincipal() {
        super("Gestión de hotel");
        inicio();
    }

    private void inicio() {
        setSize(460, 260);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JMenuBar barra = new JMenuBar();
        itemConsultar = new JMenuItem("Consultar habitaciones");
        itemSalida = new JMenuItem("Salida de huéspedes");
        itemConsultar.addActionListener(this);
        itemSalida.addActionListener(this);
        barra.add(itemConsultar);
        barra.add(itemSalida);
        setJMenuBar(barra);

        JLabel titulo = new JLabel("Hotel - Gestión de huéspedes", SwingConstants.CENTER);
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 20f));
        JLabel tarifas = new JLabel("Habitaciones 1 a 5: " + Hotel.moneda(120000)
                + " por día  |  6 a 10: " + Hotel.moneda(160000) + " por día", SwingConstants.CENTER);
        lblDisponibles = new JLabel("", SwingConstants.CENTER);

        JPanel centro = new JPanel(new GridLayout(3, 1, 0, 8));
        centro.setBorder(BorderFactory.createEmptyBorder(30, 15, 30, 15));
        centro.add(titulo);
        centro.add(tarifas);
        centro.add(lblDisponibles);
        getContentPane().add(centro, BorderLayout.CENTER);
        actualizarEstado();
    }

    /** Actualiza la etiqueta con las habitaciones disponibles. */
    public void actualizarEstado() {
        lblDisponibles.setText("Habitaciones disponibles: " + hotel.contarDisponibles()
                + " de " + Hotel.TOTAL_HABITACIONES);
    }

    public Hotel getHotel() { return hotel; }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == itemConsultar) {
            new VentanaHabitaciones(this, hotel).setVisible(true);
        } else if (evento.getSource() == itemSalida) {
            solicitarSalida();
        }
    }

    /** Solicita el número de habitación a entregar y abre la ventana de salida. */
    private void solicitarSalida() {
        String texto = JOptionPane.showInputDialog(this,
                "Ingrese el número de la habitación a entregar:", "Salida de huéspedes",
                JOptionPane.QUESTION_MESSAGE);
        if (texto == null) {
            return; // El usuario canceló
        }
        try {
            int numero = Integer.parseInt(texto.trim());
            Habitacion habitacion = hotel.buscar(numero);
            if (habitacion.estaDisponible()) {
                throw new IllegalStateException("La habitación " + numero + " no está ocupada.");
            }
            new VentanaSalida(this, hotel, habitacion).setVisible(true);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Debe ingresar un número de habitación válido.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException | IllegalStateException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
