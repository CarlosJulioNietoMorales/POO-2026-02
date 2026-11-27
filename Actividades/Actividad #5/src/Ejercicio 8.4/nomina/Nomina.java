package nomina;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/**
 * Administra la lista de empleados de la empresa, calcula el total de la
 * nómina y genera el archivo de texto "Nómina.txt".
 * @version 1.0/2026
 */
public class Nomina {

    public static final String NOMBRE_ARCHIVO = "Nómina.txt";

    private final List<Empleado> empleados = new ArrayList<>();

    public void agregar(Empleado empleado) { empleados.add(empleado); }

    public List<Empleado> getEmpleados() { return Collections.unmodifiableList(empleados); }

    public boolean estaVacia() { return empleados.isEmpty(); }

    /** @return La suma de los salarios mensuales de todos los empleados */
    public double calcularTotal() {
        double total = 0;
        for (Empleado e : empleados) {
            total += e.calcularSalarioMensual();
        }
        return total;
    }

    /** Da formato de moneda colombiana a un valor. */
    public static String moneda(double valor) {
        return NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CO")).format(valor);
    }

    /**
     * Genera el archivo "Nómina.txt" en la carpeta indicada.
     * @param carpeta Carpeta donde se creará el archivo
     * @return El archivo generado
     * @throws IOException Si ocurre un error al escribir el archivo
     */
    public File guardarArchivo(File carpeta) throws IOException {
        File archivo = new File(carpeta, NOMBRE_ARCHIVO);
        try (PrintWriter salida = new PrintWriter(archivo, StandardCharsets.UTF_8)) {
            for (Empleado e : empleados) {
                salida.println("Nombre = " + e.getNombre());
                salida.println("Apellidos = " + e.getApellidos());
                salida.println("Cargo = " + e.getCargo());
                salida.println("Género = " + e.getGenero());
                salida.println("Salario por día = " + moneda(e.getSalarioPorDia()));
                salida.println("Días trabajados = " + e.getDiasTrabajados());
                salida.println("Otros ingresos = " + moneda(e.getOtrosIngresos()));
                salida.println("Pagos salud = " + moneda(e.getPagosSalud()));
                salida.println("Aportes pensiones = " + moneda(e.getAportePensiones()));
                salida.println("Sueldo mensual = " + moneda(e.calcularSalarioMensual()));
                salida.println();
            }
            salida.println("Total nómina = " + moneda(calcularTotal()));
        }
        return archivo;
    }
}
