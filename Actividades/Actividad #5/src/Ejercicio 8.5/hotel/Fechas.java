package hotel;

import javax.swing.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/**
 * Utilidades para trabajar con fechas en los componentes gráficos.
 * @version 1.0/2026
 */
public class Fechas {

    public static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private Fechas() { }

    public static LocalDate aLocalDate(Date fecha) {
        return fecha.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    public static Date aDate(LocalDate fecha) {
        return Date.from(fecha.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    /** Crea un JSpinner de fecha con formato dd/MM/yyyy. */
    public static JSpinner crearSpinner(LocalDate inicial) {
        JSpinner spinner = new JSpinner(new SpinnerDateModel(aDate(inicial), null, null,
                java.util.Calendar.DAY_OF_MONTH));
        spinner.setEditor(new JSpinner.DateEditor(spinner, "dd/MM/yyyy"));
        return spinner;
    }

    public static LocalDate valor(JSpinner spinner) {
        return aLocalDate((Date) spinner.getValue());
    }
}
