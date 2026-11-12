package ejercicio3;

import java.awt.*;
import javax.swing.*;

public class FrmCalculosNumericos extends JFrame {

    private final JTextField txtValor = new JTextField(12);
    private final JTextField txtLogaritmoNeperiano = new JTextField(12);
    private final JTextField txtRaizCuadrada = new JTextField(12);
    private final JTextArea txtErrores = new JTextArea(5, 32);
    private final JButton btnCalcular = new JButton("Calcular");
    private final JButton btnLimpiar = new JButton("Limpiar");

    public FrmCalculosNumericos() {
        super("Ejercicio 6.6 - Cálculos numéricos");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        txtValor.setName("txtValor");
        txtLogaritmoNeperiano.setName("txtLogaritmoNeperiano");
        txtRaizCuadrada.setName("txtRaizCuadrada");
        txtErrores.setName("txtErrores");
        btnCalcular.setName("btnCalcular");
        btnLimpiar.setName("btnLimpiar");

        txtLogaritmoNeperiano.setEditable(false);
        txtRaizCuadrada.setEditable(false);
        txtErrores.setEditable(false);
        txtErrores.setForeground(new Color(0xB71C1C));
        txtErrores.setLineWrap(true);
        txtErrores.setWrapStyleWord(true);
        txtErrores.setOpaque(false);

        JPanel pnl = new JPanel(new GridBagLayout());
        pnl.setBorder(BorderFactory.createTitledBorder("Datos"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 6, 4, 6);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0; c.gridy = 0; pnl.add(new JLabel("Valor:"), c);
        c.gridx = 1; pnl.add(txtValor, c);
        c.gridx = 0; c.gridy = 1; pnl.add(new JLabel("Logaritmo neperiano:"), c);
        c.gridx = 1; pnl.add(txtLogaritmoNeperiano, c);
        c.gridx = 0; c.gridy = 2; pnl.add(new JLabel("Raíz cuadrada:"), c);
        c.gridx = 1; pnl.add(txtRaizCuadrada, c);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        botones.add(btnCalcular);
        botones.add(btnLimpiar);

        JPanel raiz = new JPanel(new BorderLayout(8, 8));
        raiz.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        raiz.add(pnl, BorderLayout.NORTH);
        raiz.add(botones, BorderLayout.CENTER);
        raiz.add(txtErrores, BorderLayout.SOUTH);
        setContentPane(raiz);

        btnCalcular.addActionListener(e -> calcular());
        btnLimpiar.addActionListener(e -> limpiar());
        pack();
        setLocationRelativeTo(null);
    }

    private void calcular() {
        txtLogaritmoNeperiano.setText("");
        txtRaizCuadrada.setText("");
        txtErrores.setText("");
        StringBuilder errores = new StringBuilder();
        try {
            double valor = Double.parseDouble(txtValor.getText().trim().replace(',', '.'));
            try {
                txtLogaritmoNeperiano.setText(String.format("%.6f", CalculosNumericos.calcularLogaritmoNeperiano(valor)));
            } catch (ArithmeticException e) {
                errores.append("El valor debe ser un número positivo para calcular el logaritmo\n");
            }
            try {
                txtRaizCuadrada.setText(String.format("%.6f", CalculosNumericos.calcularRaizCuadrada(valor)));
            } catch (ArithmeticException e) {
                errores.append("El valor debe ser un número positivo para calcular la raíz cuadrada");
            }
        } catch (NumberFormatException e) {
            errores.append("El valor debe ser numérico para calcular el logaritmo y la raíz cuadrada");
        }
        txtErrores.setText(errores.toString().trim());
    }

    private void limpiar() {
        txtValor.setText("");
        txtLogaritmoNeperiano.setText("");
        txtRaizCuadrada.setText("");
        txtErrores.setText("");
        txtValor.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                for (UIManager.LookAndFeelInfo i : UIManager.getInstalledLookAndFeels()) {
                    if ("Nimbus".equals(i.getName())) UIManager.setLookAndFeel(i.getClassName());
                }
            } catch (Exception ignorada) { }
            new FrmCalculosNumericos().setVisible(true);
        });
    }
}
