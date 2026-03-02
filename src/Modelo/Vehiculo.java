public class Vehiculo {
    private String marca, modelo;
    private int anio;
    private double avaluo;
    private TipoUso tipoUso;

    // Constructor y getters
    public Vehiculo(String marca, String modelo, int anio, int cilindraje, double avaluo, TipoUso tipoUso) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.avaluo = avaluo;
        this.tipoUso = tipoUso;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnio() {
        return anio;
    }

    public double getAvaluo() {
        return avaluo;
    }

    public TipoUso getTipoUso() {
        return tipoUso;
    }
}
