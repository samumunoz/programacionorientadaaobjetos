import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaVendedor extends JFrame implements ActionListener {
    private Container contenedor;
    private JLabel lblNombre, lblApellidos, lblEdad;
    private JTextField campoNombre, campoApellidos, campoEdad;
    private JButton btnGuardar, btnLimpiar;
    private JTextArea areaDatos;

    public VentanaVendedor() {
        inicio();
        setTitle("Ejercicio 6.5 - Vendedor");
        setSize(380, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 20, 100, 23);
        campoNombre = new JTextField();
        campoNombre.setBounds(130, 20, 210, 23);

        lblApellidos = new JLabel("Apellidos:");
        lblApellidos.setBounds(20, 55, 100, 23);
        campoApellidos = new JTextField();
        campoApellidos.setBounds(130, 55, 210, 23);

        lblEdad = new JLabel("Edad:");
        lblEdad.setBounds(20, 90, 100, 23);
        campoEdad = new JTextField();
        campoEdad.setBounds(130, 90, 210, 23);

        btnGuardar = new JButton("Verificar y Mostrar");
        btnGuardar.setBounds(45, 130, 150, 25);
        btnGuardar.addActionListener(this);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(215, 130, 100, 25);
        btnLimpiar.addActionListener(this);

        areaDatos = new JTextArea();
        areaDatos.setEditable(false);
        areaDatos.setBounds(20, 175, 320, 90);

        contenedor.add(lblNombre);
        contenedor.add(campoNombre);
        contenedor.add(lblApellidos);
        contenedor.add(campoApellidos);
        contenedor.add(lblEdad);
        contenedor.add(campoEdad);
        contenedor.add(btnGuardar);
        contenedor.add(btnLimpiar);
        contenedor.add(areaDatos);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnGuardar) {
            try {
                String n = campoNombre.getText();
                String a = campoApellidos.getText();
                int edad = Integer.parseInt(campoEdad.getText());

                Vendedor vendedor = new Vendedor(n, a);
                vendedor.verificarEdad(edad);
                areaDatos.setText(vendedor.imprimir());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "La edad debe ser un número entero.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Excepción", JOptionPane.ERROR_MESSAGE);
                areaDatos.setText("");
            }
        }
        if (e.getSource() == btnLimpiar) {
            campoNombre.setText("");
            campoApellidos.setText("");
            campoEdad.setText("");
            areaDatos.setText("");
        }
    }

    public static void main(String[] args) {
        VentanaVendedor ventana = new VentanaVendedor();
        ventana.setVisible(true);
    }
}
