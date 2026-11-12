package ejercicio4;

import java.awt.*;
import javax.swing.*;

public class FrmEquipoMaraton extends JFrame {

    private final JTextField txtEquipo = new JTextField(18);
    private final JTextField txtUniversidad = new JTextField(18);
    private final JTextField txtLenguaje = new JTextField(18);
    private final JTextField txtNombreProg = new JTextField(18);
    private final JTextField txtApellidosProg = new JTextField(18);
    private final JTextArea txtIntegrantes = new JTextArea(4, 30);
    private final JLabel lblEstado = new JLabel(" ");
    private final JButton btnCrearEquipo = new JButton("Crear equipo");
    private final JButton btnAnadir = new JButton("Añadir integrante");
    private final JButton btnFinalizar = new JButton("Finalizar inscripción");
    private final JButton btnNuevo = new JButton("Nuevo equipo");

    private EquipoMaratonProgramacion equipo;

    public FrmEquipoMaraton() {
        super("Ejercicio 6.7 - Equipo de maratón de programación");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        txtEquipo.setName("txtEquipo");
        txtUniversidad.setName("txtUniversidad");
        txtLenguaje.setName("txtLenguaje");
        txtNombreProg.setName("txtNombreProg");
        txtApellidosProg.setName("txtApellidosProg");
        txtIntegrantes.setName("txtIntegrantes");
        lblEstado.setName("lblEstado");
        btnCrearEquipo.setName("btnCrearEquipo");
        btnAnadir.setName("btnAnadir");
        btnFinalizar.setName("btnFinalizar");
        btnNuevo.setName("btnNuevo");
        construirInterfaz();
        habilitarIntegrantes(false);
        btnCrearEquipo.addActionListener(e -> crearEquipo());
        btnAnadir.addActionListener(e -> anadirIntegrante());
        btnFinalizar.addActionListener(e -> finalizar());
        btnNuevo.addActionListener(e -> nuevoEquipo());
        pack();
        setLocationRelativeTo(null);
    }

    private void construirInterfaz() {
        txtIntegrantes.setEditable(false);

        JPanel pnlEquipo = new JPanel(new GridBagLayout());
        pnlEquipo.setBorder(BorderFactory.createTitledBorder("Datos del equipo"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(3, 6, 3, 6);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0; c.gridy = 0; pnlEquipo.add(new JLabel("Nombre del equipo:"), c);
        c.gridx = 1; pnlEquipo.add(txtEquipo, c);
        c.gridx = 0; c.gridy = 1; pnlEquipo.add(new JLabel("Universidad:"), c);
        c.gridx = 1; pnlEquipo.add(txtUniversidad, c);
        c.gridx = 0; c.gridy = 2; pnlEquipo.add(new JLabel("Lenguaje:"), c);
        c.gridx = 1; pnlEquipo.add(txtLenguaje, c);
        c.gridx = 2; c.gridy = 0; c.gridheight = 3; c.fill = GridBagConstraints.VERTICAL;
        pnlEquipo.add(btnCrearEquipo, c);

        JPanel pnlProg = new JPanel(new GridBagLayout());
        pnlProg.setBorder(BorderFactory.createTitledBorder("Integrante (mínimo 2, máximo 3)"));
        c = new GridBagConstraints();
        c.insets = new Insets(3, 6, 3, 6);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0; c.gridy = 0; pnlProg.add(new JLabel("Nombre:"), c);
        c.gridx = 1; pnlProg.add(txtNombreProg, c);
        c.gridx = 0; c.gridy = 1; pnlProg.add(new JLabel("Apellidos:"), c);
        c.gridx = 1; pnlProg.add(txtApellidosProg, c);
        c.gridx = 2; c.gridy = 0; c.gridheight = 2; c.fill = GridBagConstraints.VERTICAL;
        pnlProg.add(btnAnadir, c);

        JScrollPane scroll = new JScrollPane(txtIntegrantes);
        scroll.setBorder(BorderFactory.createTitledBorder("Integrantes del equipo"));

        JPanel pnlBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pnlBotones.add(btnFinalizar);
        pnlBotones.add(btnNuevo);

        JPanel arriba = new JPanel();
        arriba.setLayout(new BoxLayout(arriba, BoxLayout.Y_AXIS));
        arriba.add(pnlEquipo);
        arriba.add(pnlProg);

        JPanel abajo = new JPanel(new BorderLayout());
        abajo.add(lblEstado, BorderLayout.NORTH);
        abajo.add(pnlBotones, BorderLayout.SOUTH);

        JPanel raiz = new JPanel(new BorderLayout(6, 6));
        raiz.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        raiz.add(arriba, BorderLayout.NORTH);
        raiz.add(scroll, BorderLayout.CENTER);
        raiz.add(abajo, BorderLayout.SOUTH);
        setContentPane(raiz);
    }

    private void crearEquipo() {
        String nombre = txtEquipo.getText().trim();
        String universidad = txtUniversidad.getText().trim();
        String lenguaje = txtLenguaje.getText().trim();
        if (nombre.isEmpty() || universidad.isEmpty() || lenguaje.isEmpty()) {
            mostrarEstado("Error: todos los datos del equipo son obligatorios.", true);
            return;
        }
        equipo = new EquipoMaratonProgramacion(nombre, universidad, lenguaje);
        txtEquipo.setEditable(false);
        txtUniversidad.setEditable(false);
        txtLenguaje.setEditable(false);
        btnCrearEquipo.setEnabled(false);
        habilitarIntegrantes(true);
        mostrarEstado("Equipo \"" + nombre + "\" creado. Ingrese sus integrantes.", false);
    }

    private void anadirIntegrante() {
        try {
            String nombre = txtNombreProg.getText().trim();
            String apellidos = txtApellidosProg.getText().trim();
            EquipoMaratonProgramacion.validarCampo(nombre);     // sin dígitos, longitud < 20
            EquipoMaratonProgramacion.validarCampo(apellidos);
            equipo.anadir(new Programador(nombre, apellidos));  // lanza excepción si está lleno
            actualizarIntegrantes();
            txtNombreProg.setText("");
            txtApellidosProg.setText("");
            mostrarEstado("Integrante añadido (" + equipo.getTamanoEquipo() + " de "
                    + EquipoMaratonProgramacion.MAXIMO + ").", false);
            if (equipo.estaLleno()) {
                btnAnadir.setEnabled(false);
                mostrarEstado("Equipo completo: " + equipo.getTamanoEquipo() + " integrantes.", false);
            }
        } catch (Exception e) {
            mostrarEstado("Error: " + e.getMessage(), true);
        }
    }

    private void finalizar() {
        if (equipo == null) {
            mostrarEstado("Error: primero cree el equipo.", true);
            return;
        }
        try {
            equipo.verificarMinimo();
            mostrarEstado("Inscripción finalizada: " + equipo.getNombreEquipo() + " ("
                    + equipo.getUniversidad() + ", " + equipo.getLenguajeProgramacion() + ").", false);
        } catch (Exception e) {
            mostrarEstado("Error: " + e.getMessage(), true);
        }
    }

    private void nuevoEquipo() {
        equipo = null;
        for (JTextField t : new JTextField[]{txtEquipo, txtUniversidad, txtLenguaje, txtNombreProg, txtApellidosProg}) {
            t.setText("");
        }
        txtEquipo.setEditable(true);
        txtUniversidad.setEditable(true);
        txtLenguaje.setEditable(true);
        btnCrearEquipo.setEnabled(true);
        txtIntegrantes.setText("");
        habilitarIntegrantes(false);
        mostrarEstado(" ", false);
    }

    private void actualizarIntegrantes() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < equipo.getTamanoEquipo(); i++) {
            sb.append(i + 1).append(". ").append(equipo.getProgramadores()[i]).append("\n");
        }
        txtIntegrantes.setText(sb.toString());
    }

    private void habilitarIntegrantes(boolean si) {
        txtNombreProg.setEnabled(si);
        txtApellidosProg.setEnabled(si);
        btnAnadir.setEnabled(si);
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
            new FrmEquipoMaraton().setVisible(true);
        });
    }
}
