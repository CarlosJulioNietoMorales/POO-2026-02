package nomina;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Cuadro de diálogo modal para ingresar los datos de un nuevo empleado.
 * @version 1.0/2026
 */
public class VentanaAgregarEmpleado extends JDialog implements ActionListener {

    private final Nomina nomina;
    private final VentanaPrincipal principal;
    private JTextField txtNombre, txtApellidos, txtSalario, txtOtros, txtSalud, txtPension;
    private JList<Empleado.Cargo> lstCargo;
    private JCheckBox chkMasculino, chkFemenino;
    private JSpinner spnDias;
    private JButton btnGuardar, btnCancelar;

    public VentanaAgregarEmpleado(VentanaPrincipal principal, Nomina nomina) {
        super(principal, "Agregar empleado", true);
        this.principal = principal;
        this.nomina = nomina;
        inicio();
    }

    private void inicio() {
        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(BorderFactory.createEmptyBorder(14, 16, 6, 16));

        txtNombre = new JTextField(18);
        txtApellidos = new JTextField(18);
        lstCargo = new JList<>(Empleado.Cargo.values());
        lstCargo.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        lstCargo.setVisibleRowCount(3);
        chkMasculino = new JCheckBox("Masculino");
        chkFemenino = new JCheckBox("Femenino");
        // Los dos CheckBox funcionan de forma excluyente
        chkMasculino.addActionListener(e -> { if (chkMasculino.isSelected()) chkFemenino.setSelected(false); });
        chkFemenino.addActionListener(e -> { if (chkFemenino.isSelected()) chkMasculino.setSelected(false); });
        JPanel panelGenero = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelGenero.add(chkMasculino);
        panelGenero.add(chkFemenino);
        txtSalario = new JTextField(18);
        spnDias = new JSpinner(new SpinnerNumberModel(30, 1, 31, 1));
        txtOtros = new JTextField(18);
        txtSalud = new JTextField(18);
        txtPension = new JTextField(18);

        agregarFila(formulario, 0, "Nombre:", txtNombre);
        agregarFila(formulario, 1, "Apellidos:", txtApellidos);
        agregarFila(formulario, 2, "Cargo:", new JScrollPane(lstCargo));
        agregarFila(formulario, 3, "Género:", panelGenero);
        agregarFila(formulario, 4, "Salario por día ($):", txtSalario);
        agregarFila(formulario, 5, "Días trabajados (1-31):", spnDias);
        agregarFila(formulario, 6, "Otros ingresos ($):", txtOtros);
        agregarFila(formulario, 7, "Pagos por salud ($):", txtSalud);
        agregarFila(formulario, 8, "Aporte pensiones ($):", txtPension);

        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");
        btnGuardar.addActionListener(this);
        btnCancelar.addActionListener(this);
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        botones.add(btnGuardar);
        botones.add(btnCancelar);

        getContentPane().add(formulario, BorderLayout.CENTER);
        getContentPane().add(botones, BorderLayout.SOUTH);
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

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == btnCancelar) {
            dispose();
            return;
        }
        try {
            Empleado empleado = leerEmpleado();
            if (empleado.calcularSalarioMensual() < 0) {
                int respuesta = JOptionPane.showConfirmDialog(this,
                        "El sueldo mensual calculado es negativo (" + Nomina.moneda(empleado.calcularSalarioMensual())
                                + ").\n¿Desea agregar el empleado de todas formas?",
                        "Confirmar", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
                if (respuesta != JOptionPane.YES_OPTION) {
                    return;
                }
            }
            nomina.agregar(empleado);
            principal.actualizarEstado();
            JOptionPane.showMessageDialog(this, "Empleado agregado correctamente.",
                    "Empleado agregado", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Lee y valida los campos del formulario. */
    private Empleado leerEmpleado() {
        String nombre = leerTexto(txtNombre, "Nombre");
        String apellidos = leerTexto(txtApellidos, "Apellidos");
        Empleado.Cargo cargo = lstCargo.getSelectedValue();
        if (cargo == null) {
            throw new IllegalArgumentException("Debe seleccionar un cargo.");
        }
        Empleado.Genero genero;
        if (chkMasculino.isSelected()) {
            genero = Empleado.Genero.MASCULINO;
        } else if (chkFemenino.isSelected()) {
            genero = Empleado.Genero.FEMENINO;
        } else {
            throw new IllegalArgumentException("Debe seleccionar el género.");
        }
        double salario = leerNumero(txtSalario, "Salario por día");
        if (salario <= 0) {
            throw new IllegalArgumentException("El salario por día debe ser mayor que cero.");
        }
        int dias = (Integer) spnDias.getValue();
        double otros = leerNumero(txtOtros, "Otros ingresos");
        double salud = leerNumero(txtSalud, "Pagos por salud");
        double pension = leerNumero(txtPension, "Aporte pensiones");
        return new Empleado(nombre, apellidos, cargo, genero, salario, dias, otros, salud, pension);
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

    private double leerNumero(JTextField campo, String nombre) {
        String texto = campo.getText().trim();
        if (texto.isEmpty()) {
            throw new IllegalArgumentException("El campo \"" + nombre + "\" es obligatorio.");
        }
        double valor;
        try {
            valor = Double.parseDouble(texto);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El campo \"" + nombre + "\" debe ser un número válido.");
        }
        if (valor < 0) {
            throw new IllegalArgumentException("El campo \"" + nombre + "\" no puede ser negativo.");
        }
        return valor;
    }
}
