import javax.swing.*;
import java.awt.*;

public class DialogoTarifas extends JDialog {
    public JTextField txtRango = new JTextField(String.valueOf(ConfiguracionTarifas.rango1));
    public JTextField txtTasa1 = new JTextField(String.valueOf(ConfiguracionTarifas.tasa1));
    public JTextField txtTasa2 = new JTextField(String.valueOf(ConfiguracionTarifas.tasa2));
    public JButton btnGuardar = new JButton("Actualizar");

    public DialogoTarifas(JFrame padre) {
        super(padre, "Actualizar Regulaciones", true);
        setLayout(new GridLayout(4, 2, 5, 5));
        add(new JLabel("Límite Rango 1:"));
        add(txtRango);
        add(new JLabel("Tasa para rango menor (%):"));
        add(txtTasa1);
        add(new JLabel("Tasa para rango mayor (%):"));
        add(txtTasa2);
        add(new JLabel(""));
        add(btnGuardar);
        pack();
        setLocationRelativeTo(padre);
    }
}