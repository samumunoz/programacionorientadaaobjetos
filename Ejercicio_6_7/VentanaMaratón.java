import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaMaratón extends JFrame implements ActionListener {
    private Container contenedor;
    private JLabel lblEquipo, lblUniversidad, lblLenguaje, lblNombre, lblApellidos;
    private JTextField campoEquipo, campoUniversidad, campoLenguaje, campoNombre, campoApellidos;
    private JButton btnCrearEquipo, btnAñadirProgramador;
    private JTextArea areaEquipo;
    private EquipoMaratónProgramación equipo;

    public VentanaMaratón() {
        inicio();
        setTitle("Ejercicio 6.7 - Equipo Maratón Programación");
        setSize(450, 440);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        lblEquipo = new JLabel("Nombre equipo:");
        lblEquipo.setBounds(20, 20, 150, 23);
        campoEquipo = new JTextField();
        campoEquipo.setBounds(180, 20, 230, 23);

        lblUniversidad = new JLabel("Universidad:");
        lblUniversidad.setBounds(20, 55, 150, 23);
        campoUniversidad = new JTextField();
        campoUniversidad.setBounds(180, 55, 230, 23);

        lblLenguaje = new JLabel("Lenguaje programación:");
        lblLenguaje.setBounds(20, 90, 150, 23);
        campoLenguaje = new JTextField();
        campoLenguaje.setBounds(180, 90, 230, 23);

        btnCrearEquipo = new JButton("Crear Equipo");
        btnCrearEquipo.setBounds(140, 125, 150, 25);
        btnCrearEquipo.addActionListener(this);

        lblNombre = new JLabel("Nombre integrante:");
        lblNombre.setBounds(20, 170, 150, 23);
        campoNombre = new JTextField();
        campoNombre.setBounds(180, 170, 230, 23);

        lblApellidos = new JLabel("Apellidos integrante:");
        lblApellidos.setBounds(20, 205, 150, 23);
        campoApellidos = new JTextField();
        campoApellidos.setBounds(180, 205, 230, 23);

        btnAñadirProgramador = new JButton("Añadir Programador");
        btnAñadirProgramador.setBounds(130, 240, 170, 25);
        btnAñadirProgramador.setEnabled(false);
        btnAñadirProgramador.addActionListener(this);

        areaEquipo = new JTextArea();
        areaEquipo.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaEquipo);
        scroll.setBounds(20, 280, 390, 110);

        contenedor.add(lblEquipo);
        contenedor.add(campoEquipo);
        contenedor.add(lblUniversidad);
        contenedor.add(campoUniversidad);
        contenedor.add(lblLenguaje);
        contenedor.add(campoLenguaje);
        contenedor.add(btnCrearEquipo);
        contenedor.add(lblNombre);
        contenedor.add(campoNombre);
        contenedor.add(lblApellidos);
        contenedor.add(campoApellidos);
        contenedor.add(btnAñadirProgramador);
        contenedor.add(scroll);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCrearEquipo) {
            equipo = new EquipoMaratónProgramación(
                campoEquipo.getText(),
                campoUniversidad.getText(),
                campoLenguaje.getText()
            );
            btnAñadirProgramador.setEnabled(true);
            areaEquipo.setText("Equipo creado: " + equipo.nombreEquipo +
                               "\nUniversidad: " + equipo.universidad +
                               "\nLenguaje: " + equipo.lenguajeProgramación + "\n\nIntegrantes:\n");
        }

        if (e.getSource() == btnAñadirProgramador) {
            try {
                String nombre = campoNombre.getText();
                String apellidos = campoApellidos.getText();

                EquipoMaratónProgramación.validarCampo(nombre);
                EquipoMaratónProgramación.validarCampo(apellidos);

                Programador programador = new Programador(nombre, apellidos);
                equipo.añadir(programador);

                areaEquipo.append("- " + nombre + " " + apellidos + "\n");
                campoNombre.setText("");
                campoApellidos.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de Validación", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        VentanaMaratón ventana = new VentanaMaratón();
        ventana.setVisible(true);
    }
}
