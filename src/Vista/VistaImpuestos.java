import javax.swing.*;
import java.awt.*;

public class VistaImpuestos extends JFrame {
    public JTextField txtMarca = new JTextField(10);
    public JTextField txtAnio = new JTextField(10);
    public JTextField txtModelo = new JTextField(10);
    public JTextField txtAvaluo = new JTextField(10);
    public JComboBox<TipoUso> cbUso = new JComboBox<>(TipoUso.values());
    // ... otros botones
    public JButton btnCalcular = new JButton("Calcular Impuesto");
    public JButton btnConfig = new JButton("Actualizar Tarifas"); // NUEVO BOTÓN
    public JButton btnSalir = new JButton("Salir"); // Nuevo botón

    public VistaImpuestos() {
        setTitle("Liquidación de Impuestos");
        setSize(300, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        // Cambiamos el GridLayout a 7 filas para que quepa el nuevo botón
        setLayout(new GridLayout(9, 2, 10, 10));

        add(new JLabel(" Marca:"));
        add(txtMarca);
        add(new JLabel(" Modelo:"));
        add(txtModelo);
        add(new JLabel(" Año:"));
        add(txtAnio);
        add(new JLabel(" Avalúo ($):"));
        add(txtAvaluo);
        add(new JLabel(" Uso:"));
        add(cbUso);
        add(new JLabel(""));
        // ... otros componentes
        add(new JLabel(""));
        add(btnCalcular);
        add(new JLabel(""));
        add(btnConfig); // Agregamos el botón de configuración
        add(new JLabel(""));
        add(btnSalir); // Añadir botón salir

        setLocationRelativeTo(null);
    }
}