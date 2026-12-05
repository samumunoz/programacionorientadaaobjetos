import javax.swing.*;
import java.awt.*;

public class VentanaExcepciones extends JFrame {
    private JTextField txtNumerador, txtDenominador, txtTexto;
    private JCheckBox chkObjetoNulo;
    private JTextArea areaSalida;

    public VentanaExcepciones() {
        setTitle("Ejercicio 6.4 - Manejo de Excepciones");
        setSize(450, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(4, 2, 5, 5));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));

        panelCampos.add(new JLabel("Numerador:"));
        txtNumerador = new JTextField("10000");
        panelCampos.add(txtNumerador);

        panelCampos.add(new JLabel("Denominador:"));
        txtDenominador = new JTextField("0");
        panelCampos.add(txtDenominador);

        panelCampos.add(new JLabel("Texto (para longitud):"));
        txtTexto = new JTextField("Hola Java");
        panelCampos.add(txtTexto);

        chkObjetoNulo = new JCheckBox("Simular objeto String = null");
        panelCampos.add(new JLabel("Prueba NullPointer:"));
        panelCampos.add(chkObjetoNulo);

        JPanel panelBotones = new JPanel();
        JButton btnDividir = new JButton("Probar División");
        JButton btnTexto = new JButton("Probar Texto");
        JButton btnLimpiar = new JButton("Limpiar");
        panelBotones.add(btnDividir);
        panelBotones.add(btnTexto);
        panelBotones.add(btnLimpiar);

        areaSalida = new JTextArea();
        areaSalida.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaSalida);

        add(panelCampos, BorderLayout.NORTH);
        add(panelBotones, BorderLayout.CENTER);
        add(scroll, BorderLayout.SOUTH);
        scroll.setPreferredSize(new Dimension(430, 150));

        // Evento División (Primer try-catch del libro)
        btnDividir.addActionListener(e -> {
            try {
                areaSalida.append("Ingresando al primer try (División)...\n");
                double num = Double.parseDouble(txtNumerador.getText());
                double den = Double.parseDouble(txtDenominador.getText());
                if (den == 0) {
                    throw new ArithmeticException("División por cero no permitida");
                }
                double cociente = num / den;
                areaSalida.append("Resultado: " + cociente + "\n");
            } catch (ArithmeticException ex) {
                areaSalida.append("Excepción capturada: " + ex.getMessage() + "\n");
            } catch (NumberFormatException ex) {
                areaSalida.append("Error de formato: Ingrese números válidos.\n");
            } finally {
                areaSalida.append("Ingresando al finally de división.\n----------------------------------\n");
            }
        });

        // Evento NullPointerException (Segundo try-catch del libro)
        btnTexto.addActionListener(e -> {
            try {
                areaSalida.append("Ingresando al segundo try (Objeto)...\n");
                String objeto = chkObjetoNulo.isSelected() ? null : txtTexto.getText();
                areaSalida.append("Longitud del texto: " + objeto.length() + "\n");
            } catch (NullPointerException ex) {
                areaSalida.append("Excepción capturada: El objeto es nulo (NullPointerException).\n");
            } finally {
                areaSalida.append("Ingresando al finally de objeto.\n----------------------------------\n");
            }
        });

        btnLimpiar.addActionListener(e -> areaSalida.setText(""));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaExcepciones().setVisible(true));
    }
}
