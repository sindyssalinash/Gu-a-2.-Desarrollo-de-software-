public class ConfiguracionTarifas {
    public static double rango1 = 54050000;
    public static double tasa1 = 0.015;
    public static double tasa2 = 0.025;
    // Estos valores ahora pueden cambiar en tiempo de ejecución

    /**
     * Retorna la tasa aplicable para el avalúo dado.
     * Si se agregan más rangos, ampliar este método.
     */
    public static double obtenerTasa(double avaluo) {
        if (avaluo < rango1) {
            return tasa1;
        } else {
            return tasa2;
        }
    }
}
