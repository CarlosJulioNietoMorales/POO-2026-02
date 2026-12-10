package contactos.vista;

import contactos.modelo.Contacto;
import contactos.servicio.ContactoException;
import contactos.servicio.ContactoServicio;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;

/**
 * Formulario principal: campos Nombre y Teléfono, botones Create, Read,
 * Update y Delete, y una tabla con los contactos guardados en el archivo.
 */
public class VentanaContactos extends JFrame {

    private static final Color VERDE = new Color(0x1B7F3B);
    private static final Color ROJO = new Color(0xB3261E);

    private final ContactoServicio servicio;

    private final JTextField txtNombre = new JTextField(22);
    private final JTextField txtTelefono = new JTextField(22);

    private final JButton btnCreate = new JButton("Create");
    private final JButton btnRead = new JButton("Read");
    private final JButton btnUpdate = new JButton("Update");
    private final JButton btnDelete = new JButton("Delete");
    private final JButton btnLimpiar = new JButton("Limpiar");

    private final DefaultTableModel modeloTabla = new DefaultTableModel(new String[]{"Nombre", "Teléfono"}, 0) {
        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };
    private final JTable tabla = new JTable(modeloTabla);
    private final JLabel lblEstado = new JLabel(" ");

    public VentanaContactos(ContactoServicio servicio) {
        super("Contactos - CRUD con archivo de texto");
        this.servicio = servicio;

        asignarNombres();
        construirInterfaz();
        asignarEventos();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);

        leer();
    }

    // ---------------------------------------------------------------- interfaz

    private void asignarNombres() {
        txtNombre.setName("txtNombre");
        txtTelefono.setName("txtTelefono");
        btnCreate.setName("btnCreate");
        btnRead.setName("btnRead");
        btnUpdate.setName("btnUpdate");
        btnDelete.setName("btnDelete");
        btnLimpiar.setName("btnLimpiar");
        tabla.setName("tablaContactos");
    }

    private void construirInterfaz() {
        JPanel raiz = new JPanel(new BorderLayout(0, 12));
        raiz.setBorder(BorderFactory.createEmptyBorder(16, 16, 12, 16));

        JLabel titulo = new JLabel("Agenda de contactos");
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 20f));

        JPanel norte = new JPanel(new BorderLayout(0, 10));
        norte.add(titulo, BorderLayout.NORTH);
        norte.add(construirFormulario(), BorderLayout.CENTER);
        norte.add(construirBotones(), BorderLayout.SOUTH);

        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setRowHeight(24);
        tabla.getTableHeader().setReorderingAllowed(false);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setPreferredSize(new Dimension(520, 220));

        lblEstado.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));

        raiz.add(norte, BorderLayout.NORTH);
        raiz.add(scroll, BorderLayout.CENTER);
        raiz.add(lblEstado, BorderLayout.SOUTH);
        setContentPane(raiz);
    }

    private JPanel construirFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0;
        c.gridy = 0;
        panel.add(new JLabel("Nombre:"), c);
        c.gridx = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtNombre, c);

        c.gridx = 0;
        c.gridy = 1;
        c.weightx = 0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Teléfono:"), c);
        c.gridx = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtTelefono, c);

        JLabel ayuda = new JLabel("<html>Read busca por nombre (vacío = todos). "
                + "Update y Delete usan el nombre como identificador.</html>");
        ayuda.setForeground(Color.GRAY);
        ayuda.setFont(ayuda.getFont().deriveFont(11f));
        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 2;
        panel.add(ayuda, c);
        return panel;
    }

    private JPanel construirBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        panel.add(btnCreate);
        panel.add(btnRead);
        panel.add(btnUpdate);
        panel.add(btnDelete);
        panel.add(btnLimpiar);
        return panel;
    }

    private void asignarEventos() {
        btnCreate.addActionListener(e -> crear());
        btnRead.addActionListener(e -> leer());
        btnUpdate.addActionListener(e -> actualizar());
        btnDelete.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiar());

        // Al seleccionar una fila se copian sus datos a los campos del formulario.
        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (!e.getValueIsAdjusting() && fila >= 0) {
                txtNombre.setText(String.valueOf(modeloTabla.getValueAt(fila, 0)));
                txtTelefono.setText(String.valueOf(modeloTabla.getValueAt(fila, 1)));
            }
        });
    }

    // ------------------------------------------------------------- operaciones

    /** Create */
    private void crear() {
        try {
            String nombre = txtNombre.getText().trim();
            servicio.crear(nombre, txtTelefono.getText());
            limpiarCampos();
            mostrar(servicio.listar());
            exito("Contacto creado: " + nombre);
        } catch (ContactoException ex) {
            error(ex.getMessage());
        }
    }

    /** Read */
    private void leer() {
        try {
            String filtro = txtNombre.getText().trim();
            List<Contacto> contactos = filtro.isEmpty() ? servicio.listar() : servicio.buscar(filtro);
            mostrar(contactos);
            if (filtro.isEmpty()) {
                exito(contactos.size() + " contacto(s) en el archivo.");
            } else {
                exito(contactos.size() + " contacto(s) cuyo nombre contiene \"" + filtro + "\".");
            }
        } catch (ContactoException ex) {
            error(ex.getMessage());
        }
    }

    /** Update */
    private void actualizar() {
        try {
            String nombre = txtNombre.getText().trim();
            servicio.actualizar(nombre, txtTelefono.getText());
            limpiarCampos();
            mostrar(servicio.listar());
            exito("Teléfono actualizado: " + nombre);
        } catch (ContactoException ex) {
            error(ex.getMessage());
        }
    }

    /** Delete */
    private void eliminar() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            error("Indique el nombre del contacto a eliminar.");
            return;
        }
        int opcion = JOptionPane.showConfirmDialog(this,
                "¿Eliminar el contacto \"" + nombre + "\"?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (opcion != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            servicio.eliminar(nombre);
            limpiarCampos();
            mostrar(servicio.listar());
            exito("Contacto eliminado: " + nombre);
        } catch (ContactoException ex) {
            error(ex.getMessage());
        }
    }

    private void limpiar() {
        limpiarCampos();
        leer();
    }

    // ----------------------------------------------------------------- ayudas

    private void mostrar(List<Contacto> contactos) {
        modeloTabla.setRowCount(0);
        for (Contacto c : contactos) {
            modeloTabla.addRow(new Object[]{c.getNombre(), c.getTelefono()});
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtTelefono.setText("");
        tabla.clearSelection();
    }

    private void exito(String mensaje) {
        lblEstado.setForeground(VERDE);
        lblEstado.setText(mensaje);
    }

    private void error(String mensaje) {
        lblEstado.setForeground(ROJO);
        lblEstado.setText(mensaje);
    }
}
