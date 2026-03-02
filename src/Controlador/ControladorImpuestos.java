import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class ControladorImpuestos {
    private VistaImpuestos vista;
    private CalculadoraImpuestos modelo;

    public ControladorImpuestos(VistaImpuestos vista, CalculadoraImpuestos modelo) {
        this.vista = vista;
        this.modelo = modelo;

        this.vista.btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // Extraer datos de la vista
                    String marca = vista.txtMarca.getText().trim();
                    String modeloTxt = vista.txtModelo.getText().trim();
                    String anioTxt = vista.txtAnio.getText().trim();
                    String avaluoTxt = vista.txtAvaluo.getText().trim();

                    if (marca.isEmpty() || modeloTxt.isEmpty() || anioTxt.isEmpty() || avaluoTxt.isEmpty()) {
                        JOptionPane.showMessageDialog(vista, "Por favor complete todos los campos.");
                        return;
                    }

                    int anio = Integer.parseInt(anioTxt);
                    double avaluo = Double.parseDouble(avaluoTxt);
                    TipoUso uso = (TipoUso) vista.cbUso.getSelectedItem();

                    // Crear objeto y calcular
                    Vehiculo v = new Vehiculo(marca, modeloTxt, anio, 1600, avaluo, uso);
                    double total = modelo.calcular(v);

                    String resumen = String.format(
                            "<html>" +
                                    "<h2 style='color: blue;'>Resumen de Liquidación</h2>" +
                                    "<hr>" +
                                    "<b>Marca:</b> %s<br>" +
                                    "<b>Modelo:</b> %s<br>" +
                                    "<b>Año:</b> %d<br>" + // Se añade la línea del año
                                    "<b>Avalúo:</b> $%,.2f<br>" +
                                    "<b>Uso:</b> %s<br>" +
                                    "<hr>" +
                                    "<h3 style='color: red;'>Total a Pagar: $%,.2f</h3>" +
                                    "</html>",
                            v.getMarca(),
                            v.getModelo(),
                            v.getAnio(),
                            v.getAvaluo(),
                            v.getTipoUso(),
                            total);

                    JOptionPane.showMessageDialog(vista, resumen, "Cálculo Exitoso", JOptionPane.INFORMATION_MESSAGE);

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(vista, "Por favor ingrese valores numéricos válidos.");
                }
            }
        });

        // NUEVO: Listener para el botón Salir
        this.vista.btnSalir.addActionListener(e -> {
            int confirmacion = JOptionPane.showConfirmDialog(
                    vista,
                    "¿Está seguro que desea salir?",
                    "Confirmar salida",
                    JOptionPane.YES_NO_OPTION);

            if (confirmacion == JOptionPane.YES_OPTION) {
                System.exit(0); // Cierra la aplicación completamente
            }
        });

        // Dentro del constructor del Controlador
        this.vista.btnConfig.addActionListener(e -> {
            DialogoTarifas diag = new DialogoTarifas(vista);

            diag.btnGuardar.addActionListener(ev -> {
                try {
                    // Actualizamos los valores globales del modelo
                    ConfiguracionTarifas.rango1 = Double.parseDouble(diag.txtRango.getText());
                    ConfiguracionTarifas.tasa1 = Double.parseDouble(diag.txtTasa1.getText());
                    ConfiguracionTarifas.tasa2 = Double.parseDouble(diag.txtTasa2.getText());

                    JOptionPane.showMessageDialog(diag, "Tarifas actualizadas según nueva regulación.");
                    diag.dispose(); // Cerrar ventanita
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(diag, "Error: Ingrese solo números.");
                }
            });

            diag.setVisible(true);
        });

    }
}