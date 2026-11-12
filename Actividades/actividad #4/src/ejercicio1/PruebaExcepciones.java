package ejercicio1;

import java.util.function.Consumer;

public class PruebaExcepciones {

    /** Primer bloque try del libro: división entera por cero. */
    public static void primerTry(Consumer<String> salida) {
        try {
            salida.accept("Ingresando al primer try");
            double cociente = 10000 / 0; // Se lanza ArithmeticException
            salida.accept("Después de la división"); // Nunca se ejecuta
        } catch (ArithmeticException e) {
            salida.accept("División por cero");
        } finally {
            salida.accept("Ingresando al primer finally");
        }
    }

    /** Segundo bloque try del libro: se invoca un método sobre una referencia null. */
    public static void segundoTry(Consumer<String> salida) {
        try {
            salida.accept("Ingresando al segundo try");
            Object objeto = null;
            objeto.toString(); // Se lanza NullPointerException
            salida.accept("Imprimiendo objeto"); // Nunca se ejecuta
        } catch (ArithmeticException e) {
            salida.accept("División por cero"); // No es de este tipo
        } catch (Exception e) {
            salida.accept("Ocurrió una excepción");
        } finally {
            salida.accept("Ingresando al segundo finally");
        }
    }

 
    public static void ejecutarPrograma(Consumer<String> salida) {
        primerTry(salida);
        segundoTry(salida);
    }

    /** División entera; lanza ArithmeticException si el denominador es 0. */
    public static int dividir(int numerador, int denominador) {
        return numerador / denominador;
    }
}
