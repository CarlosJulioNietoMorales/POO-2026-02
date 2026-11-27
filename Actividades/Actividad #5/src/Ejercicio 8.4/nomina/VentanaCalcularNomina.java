package nomina;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Ventana que muestra en una tabla el nombre, apellidos y sueldo mensual
 * de cada empleado y, en la parte inferior, el total de la nómina.
 * @version 1.0/2026
 */
public class VentanaCalcularNomina extends JDialog {

    public VentanaCalcularNomina(VentanaPrincipal principal, Nomina nomina) {
        super(principal, "Calcular nómina", true);

        String[] columnas = {"Nombre", "Apellidos", "Sueldo mensual"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) { return false; }
        };
        for (Empleado e : nomina.getEmpleados()) {
            modelo.addRow(new Object[]{e.getNombre(), e.getApellidos(),
                    Nomina.moneda(e.calcularSalarioMensual())});
        }
        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(24);
        DefaultTableCellRenderer derecha = new DefaultTableCellRenderer();
        derecha.setHorizontalAlignment(SwingConstants.RIGHT);
        tabla.getColumnModel().getColumn(2).setCellRenderer(derecha);

        JLabel total = new JLabel("Total nómina de la empresa: " + Nomina.moneda(nomina.calcularTotal()));
        total.setFont(total.getFont().deriveFont(Font.BOLD, 14f));
        JButton cerrar = new JButton("Cerrar");
        cerrar.addActionListener(e -> dispose());

        JPanel inferior = new JPanel(new BorderLayout());
        inferior.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        inferior.add(total, BorderLayout.CENTER);
        inferior.add(cerrar, BorderLayout.EAST);

        getContentPane().add(new JScrollPane(tabla), BorderLayout.CENTER);
        getContentPane().add(inferior, BorderLayout.SOUTH);
        setSize(560, 280);
        setLocationRelativeTo(principal);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }
}
