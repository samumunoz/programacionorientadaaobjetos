import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.InputMismatchException;
import java.util.Scanner;

public class VentanaCálculos extends JFrame implements ActionListener {
    private Container contenedor;
    private JLabel lblValor, lblLogaritmo, lblRaiz;
    private JTextField campoValor, campoLogaritmo, campoRaiz;
    private JButton btnCalcular, btnLimpiar;

    public VentanaCálculos() {
        inicio();
        setTitle("Ejercicio 6.6 - Cálculos Numéricos");
        setSize(400, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        lblValor = new JLabel("Valor numérico:");
        lblValor.setBounds(20, 20, 140, 23);
        campoValor = new JTextField();
        campoValor.setBounds(170, 20, 190, 23);

        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(70, 60, 110, 25);
        btnCalcular.addActionListener(this);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(200, 60, 110, 25);
        btnLimpiar.addActionListener(this);

        lblLogaritmo = new JLabel("Logaritmo neperiano:");
        lblLogaritmo.setBounds(20, 105, 140, 23);
        campoLogaritmo = new JTextField();
        campoLogaritmo.setEditable(false);
        campoLogaritmo.setBounds(170, 105, 190, 23);

        lblRaiz = new JLabel("Raíz cuadrada:");
        lblRaiz.setBounds(20, 145, 140, 23);
        campoRaiz = new JTextField();
        campoRaiz.setEditable(false);
        campoRaiz.setBounds(170, 145, 190, 23);

        contenedor.add(lblValor);
        contenedor.add(campoValor);
        contenedor.add(btnCalcular);
        contenedor.add(btnLimpiar);
        contenedor.add(lblLogaritmo);
        contenedor.add(campoLogaritmo);
        contenedor.add(lblRaiz);
        contenedor.add(campoRaiz);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCalcular) {
            Scanner teclado = new Scanner(campoValor.getText());
            try {
                double valor = teclado.nextDouble();
                double logaritmo = CálculosNuméricos.calcularLogaritmoNeperiano(valor);
                double raiz = CálculosNuméricos.calcularRaízCuadrada(valor);

                campoLogaritmo.setText(String.valueOf(logaritmo));
                campoRaiz.setText(String.valueOf(raiz));
            } catch (ArithmeticException ex) {
                JOptionPane.showMessageDialog(this, "El valor debe ser un número positivo.", "ArithmeticException", JOptionPane.ERROR_MESSAGE);
                campoLogaritmo.setText("");
                campoRaiz.setText("");
            } catch (InputMismatchException ex) {
                JOptionPane.showMessageDialog(this, "El valor debe ser numérico.", "InputMismatchException", JOptionPane.ERROR_MESSAGE);
                campoLogaritmo.setText("");
                campoRaiz.setText("");
            }
        }

        if (e.getSource() == btnLimpiar) {
            campoValor.setText("");
            campoLogaritmo.setText("");
            campoRaiz.setText("");
        }
    }

    public static void main(String[] args) {
        VentanaCálculos ventana = new VentanaCálculos();
        ventana.setVisible(true);
    }
}
