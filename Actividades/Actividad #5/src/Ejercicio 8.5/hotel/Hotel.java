package hotel;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/**
 * Hotel con diez habitaciones simples: las cinco primeras cuestan $120.000
 * por día y las otras cinco $160.000 por día.
 * @version 1.0/2026
 */
public class Hotel {

    public static final int TOTAL_HABITACIONES = 10;

    private final List<Habitacion> habitaciones = new ArrayList<>();

    public Hotel() {
        for (int i = 1; i <= TOTAL_HABITACIONES; i++) {
            habitaciones.add(new Habitacion(i, i <= 5 ? 120000 : 160000));
        }
    }

    public List<Habitacion> getHabitaciones() { return Collections.unmodifiableList(habitaciones); }

    /**
     * @param numero Número de habitación (1 a 10)
     * @return La habitación correspondiente
     */
    public Habitacion buscar(int numero) {
        if (numero < 1 || numero > TOTAL_HABITACIONES) {
            throw new IllegalArgumentException("El número de habitación debe estar entre 1 y "
                    + TOTAL_HABITACIONES + ".");
        }
        return habitaciones.get(numero - 1);
    }

    public int contarDisponibles() {
        int cantidad = 0;
        for (Habitacion h : habitaciones) {
            if (h.estaDisponible()) cantidad++;
        }
        return cantidad;
    }

    /** Da formato de moneda colombiana a un valor. */
    public static String moneda(double valor) {
        return NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CO")).format(valor);
    }
}
