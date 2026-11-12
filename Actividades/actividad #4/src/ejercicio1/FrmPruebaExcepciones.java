package ejercicio1;

import java.awt.*;
import javax.swing.*;

public class FrmPruebaExcepciones extends JFrame {

    private final JTextField txtNumerador = new JTextField(10);
    private final JTextField txtDenominador = new JTextField(10);
    private final JTextField txtResultado = new JTextField(10);
    private final JTextArea txtSalida = new JTextArea(9, 34);
    private final JLabel lblEstado = new JLabel(" ");
    private final JButton btnEjecutar = new JButton("Ejecutar programa del libro");
    private final JButton btnDividir = new JButton("Dividir");
    private final JButton btnLimpiar = new JButton("Limpiar");

    public FrmPruebaExcepciones() {
        super("Ejercicio 6.4 - Excepciones");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        nombrarComponentes();
        construirInterfaz();
        registrarEventos();
        pack();
        setLocationRelativeTo(null);
    }

    private void nombrarComponentes() {
        txtNumerador.setName("txtNumerador");
        txtDenominador.setName("txtDenominador");
        txtResultado.setName("txtResultado");
        txtSalida.setName("txtSalida");
        lblEstado.setName("lblEstado");
        btnEjecutar.setName("btnEjecutar");
        btnDividir.setName("btnDividir");
        btnLimpiar.setName("btnLimpiar");
    }

    private void construirInterfaz() {
        txtResultado.setEditable(false);
        txtSalida.setEditable(false);
        txtSalida.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        JPanel pnlLibro = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlLibro.setBorder(BorderFactory.createTitledBorder("Programa del libro (dos bloques try)"));
        pnlLibro.add(btnEjecutar);

        JPanel pnlDivision = new JPanel(new GridBagLayout());
        pnlDivision.setBorder(BorderFactory.createTitledBorder("División entera de dos números"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 6, 4, 6);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0; c.gridy = 0; pnlDivision.add(new JLabel("Numerador:"), c);
        c.gridx = 1; pnlDivision.add(txtNumerador, c);
        c.gridx = 0; c.gridy = 1; pnlDivision.add(new JLabel("Denominador:"), c);
        c.gridx = 1; pnlDivision.add(txtDenominador, c);
        c.gridx = 0; c.gridy = 2; pnlDivision.add(new JLabel("Resultado:"), c);
        c.gridx = 1; pnlDivision.add(txtResultado, c);
        c.gridx = 2; c.gridy = 0; c.gridheight = 3; c.fill = GridBagConstraints.VERTICAL;
        pnlDivision.add(btnDividir, c);

        JPanel pnlArriba = new JPanel();
        pnlArriba.setLayout(new BoxLayout(pnlArriba, BoxLayout.Y_AXIS));
        pnlArriba.add(pnlLibro);
        pnlArriba.add(pnlDivision);

        JScrollPane scroll = new JScrollPane(txtSalida);
        scroll.setBorder(BorderFactory.createTitledBorder("Salida"));

        lblEstado.setForeground(new Color(0x1B5E20));
        JPanel pnlAbajo = new JPanel(new BorderLayout());
        pnlAbajo.add(lblEstado, BorderLayout.CENTER);
        pnlAbajo.add(btnLimpiar, BorderLayout.EAST);

        JPanel raiz = new JPanel(new BorderLayout(8, 8));
        raiz.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        raiz.add(pnlArriba, BorderLayout.NORTH);
        raiz.add(scroll, BorderLayout.CENTER);
        raiz.add(pnlAbajo, BorderLayout.SOUTH);
        setContentPane(raiz);
    }

    private void registrarEventos() {
        btnEjecutar.addActionListener(e -> {
            txtSalida.setText("");
            PruebaExcepciones.ejecutarPrograma(this::escribir);
            mostrarEstado("Programa ejecutado.", false);
        });
        btnDividir.addActionListener(e -> dividir());
        btnLimpiar.addActionListener(e -> limpiar());
    }

    private void dividir() {
        try {
            escribir("Ingresando al try");
            int numerador = Integer.parseInt(txtNumerador.getText().trim());
            int denominador = Integer.parseInt(txtDenominador.getText().trim());
            int resultado = PruebaExcepciones.dividir(numerador, denominador);
            txtResultado.setText(String.valueOf(resultado));
            escribir(numerador + " / " + denominador + " = " + resultado);
            mostrarEstado("División realizada correctamente.", false);
        } catch (ArithmeticException e) {
            txtResultado.setText("");
            escribir("División por cero");
            mostrarEstado("Error: el denominador no puede ser cero.", true);
        } catch (NumberFormatException e) {
            txtResultado.setText("");
            escribir("Excepción de formato de número");
            mostrarEstado("Error: ingrese solo números enteros válidos.", true);
        } finally {
            escribir("Ingresando al finally");
        }
    }

    private void limpiar() {
        txtNumerador.setText("");
        txtDenominador.setText("");
        txtResultado.setText("");
        txtSalida.setText("");
        mostrarEstado(" ", false);
        txtNumerador.requestFocus();
    }

    private void escribir(String mensaje) {
        txtSalida.append(mensaje + "\n");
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
            new FrmPruebaExcepciones().setVisible(true);
        });
    }
}
