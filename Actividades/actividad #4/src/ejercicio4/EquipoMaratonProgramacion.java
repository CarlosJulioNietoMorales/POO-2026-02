package ejercicio4;

public class EquipoMaratonProgramacion {

    public static final int MINIMO = 2;
    public static final int MAXIMO = 3;
    public static final int LONGITUD_MAXIMA = 20;

    private final String nombreEquipo;
    private final String universidad;
    private final String lenguajeProgramacion;
    private final Programador[] programadores = new Programador[MAXIMO];
    private int tamanoEquipo = 0; // inicialmente el equipo no tiene integrantes

    public EquipoMaratonProgramacion(String nombreEquipo, String universidad, String lenguajeProgramacion) {
        this.nombreEquipo = nombreEquipo;
        this.universidad = universidad;
        this.lenguajeProgramacion = lenguajeProgramacion;
    }

    /** Determina si el arreglo de programadores está lleno. */
    public boolean estaLleno() {
        return tamanoEquipo == programadores.length;
    }

    /** Añade un programador; si el equipo está lleno lanza la excepción correspondiente. */
    public void anadir(Programador programador) throws Exception {
        if (estaLleno()) {
            throw new Exception("El equipo está completo. No se pudo agregar programador.");
        }
        programadores[tamanoEquipo] = programador;
        tamanoEquipo++;
    }

    /** Verifica que el equipo tenga el mínimo de integrantes requerido. */
    public void verificarMinimo() throws Exception {
        if (tamanoEquipo < MINIMO) {
            throw new Exception("El equipo debe tener mínimo " + MINIMO + " programadores.");
        }
    }

    /** Valida un campo: obligatorio, sin dígitos y con longitud menor a 20 caracteres. */
    public static void validarCampo(String campo) throws Exception {
        if (campo == null || campo.trim().isEmpty()) {
            throw new Exception("El campo no puede estar vacío.");
        }
        for (int j = 0; j < campo.length(); j++) {
            if (Character.isDigit(campo.charAt(j))) {
                throw new Exception("El nombre no puede tener dígitos.");
            }
        }
        if (campo.length() >= LONGITUD_MAXIMA) {
            throw new Exception("La longitud debe ser inferior a 20 caracteres.");
        }
    }

    public String getNombreEquipo() { return nombreEquipo; }
    public String getUniversidad() { return universidad; }
    public String getLenguajeProgramacion() { return lenguajeProgramacion; }
    public int getTamanoEquipo() { return tamanoEquipo; }
    public Programador[] getProgramadores() { return programadores; }
}
