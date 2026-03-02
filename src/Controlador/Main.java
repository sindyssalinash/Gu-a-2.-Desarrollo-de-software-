public class Main {
    public static void main(String[] args) {
        VistaImpuestos vista = new VistaImpuestos();
        CalculadoraImpuestos modelo = new CalculadoraImpuestos();
        new ControladorImpuestos(vista, modelo);

        vista.setVisible(true);
    }
}