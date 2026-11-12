package ejercicio3;


public class CalculosNumericos {

    /** ln(valor). El valor debe ser positivo; de lo contrario lanza ArithmeticException. */
    public static double calcularLogaritmoNeperiano(double valor) {
        if (valor <= 0) {
            throw new ArithmeticException("El valor debe ser un número positivo");
        }
        return Math.log(valor);
    }

    /** Raíz cuadrada. El valor no puede ser negativo; de lo contrario lanza ArithmeticException. */
    public static double calcularRaizCuadrada(double valor) {
        if (valor < 0) {
            throw new ArithmeticException("El valor debe ser un número positivo");
        }
        return Math.sqrt(valor);
    }
}
