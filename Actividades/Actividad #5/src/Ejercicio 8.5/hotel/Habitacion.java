package hotel;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Habitación simple del hotel. Guarda el huésped y la fecha de ingreso
 * mientras está ocupada.
 * @version 1.0/2026
 */
public class Habitacion {

    private final int numero;
    private final double precioPorDia;
    private Huesped huesped;
    private LocalDate fechaIngreso;

    public Habitacion(int numero, double precioPorDia) {
        this.numero = numero;
        this.precioPorDia = precioPorDia;
    }

    public boolean estaDisponible() { return huesped == null; }

    public void ocupar(Huesped huesped, LocalDate fechaIngreso) {
        if (!estaDisponible()) {
            throw new IllegalStateException("La habitación " + numero + " no está disponible.");
        }
        this.huesped = huesped;
        this.fechaIngreso = fechaIngreso;
    }

    public void liberar() {
        if (estaDisponible()) {
            throw new IllegalStateException("La habitación " + numero + " no está ocupada.");
        }
        huesped = null;
        fechaIngreso = null;
    }

    /**
     * @param fechaSalida Fecha de salida del huésped (mayor a la de ingreso)
     * @return El total de días de alojamiento
     */
    public long calcularDias(LocalDate fechaSalida) {
        if (!fechaSalida.isAfter(fechaIngreso)) {
            throw new IllegalArgumentException("La fecha de salida debe ser mayor a la fecha de ingreso.");
        }
        return ChronoUnit.DAYS.between(fechaIngreso, fechaSalida);
    }

    /** @return El total a pagar por el alojamiento */
    public double calcularTotal(LocalDate fechaSalida) {
        return calcularDias(fechaSalida) * precioPorDia;
    }

    public int getNumero() { return numero; }
    public double getPrecioPorDia() { return precioPorDia; }
    public Huesped getHuesped() { return huesped; }
    public LocalDate getFechaIngreso() { return fechaIngreso; }
}
