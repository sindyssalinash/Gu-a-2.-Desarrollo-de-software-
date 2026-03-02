public class CalculadoraImpuestos {
    public double calcular(Vehiculo v) {
        double tasa = ConfiguracionTarifas.obtenerTasa(v.getAvaluo());

        double impuestoBase = v.getAvaluo() * tasa;
        if (v.getTipoUso() == TipoUso.PUBLICO) {
            impuestoBase *= 0.90;
        }
        return impuestoBase;
    }
}
