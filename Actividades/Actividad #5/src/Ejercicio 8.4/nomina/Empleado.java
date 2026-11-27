package nomina;

/**
 * Representa un empleado de la empresa con los datos necesarios para
 * calcular su salario mensual.
 * @version 1.0/2026
 */
public class Empleado {

    /** Cargos posibles de un empleado. */
    public enum Cargo {
        DIRECTIVO("Directivo"), ESTRATEGICO("Estratégico"), OPERATIVO("Operativo");

        private final String etiqueta;

        Cargo(String etiqueta) { this.etiqueta = etiqueta; }

        @Override
        public String toString() { return etiqueta; }
    }

    /** Géneros posibles de un empleado. */
    public enum Genero {
        MASCULINO("Masculino"), FEMENINO("Femenino");

        private final String etiqueta;

        Genero(String etiqueta) { this.etiqueta = etiqueta; }

        @Override
        public String toString() { return etiqueta; }
    }

    private final String nombre;
    private final String apellidos;
    private final Cargo cargo;
    private final Genero genero;
    private final double salarioPorDia;
    private final int diasTrabajados;
    private final double otrosIngresos;
    private final double pagosSalud;
    private final double aportePensiones;

    public Empleado(String nombre, String apellidos, Cargo cargo, Genero genero,
                    double salarioPorDia, int diasTrabajados, double otrosIngresos,
                    double pagosSalud, double aportePensiones) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cargo = cargo;
        this.genero = genero;
        this.salarioPorDia = salarioPorDia;
        this.diasTrabajados = diasTrabajados;
        this.otrosIngresos = otrosIngresos;
        this.pagosSalud = pagosSalud;
        this.aportePensiones = aportePensiones;
    }

    /**
     * Salario mensual = (días trabajados * sueldo por día) + otros ingresos
     * - pagos por salud - aporte pensiones.
     * @return El salario mensual del empleado
     */
    public double calcularSalarioMensual() {
        return (diasTrabajados * salarioPorDia) + otrosIngresos - pagosSalud - aportePensiones;
    }

    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public Cargo getCargo() { return cargo; }
    public Genero getGenero() { return genero; }
    public double getSalarioPorDia() { return salarioPorDia; }
    public int getDiasTrabajados() { return diasTrabajados; }
    public double getOtrosIngresos() { return otrosIngresos; }
    public double getPagosSalud() { return pagosSalud; }
    public double getAportePensiones() { return aportePensiones; }
}
