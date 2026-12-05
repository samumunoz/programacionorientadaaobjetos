import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class VentanaLeerArchivo extends JFrame implements ActionListener {
    private Container contenedor;
    private JLabel lblRuta;
    private JTextField campoRuta;
    private JButton btnExaminar, btnLeer;
    private JTextArea areaTexto;
    private JScrollPane scroll;

    public VentanaLeerArchivo() {
        inicio();
        setTitle("Ejercicio 6.8 - Leer Archivo");
        setSize(480, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        lblRuta = new JLabel("Ruta archivo:");
        lblRuta.setBounds(20, 20, 90, 23);

        campoRuta = new JTextField("C:/prueba.txt");
        campoRuta.setBounds(110, 20, 230, 23);

        btnExaminar = new JButton("Buscar");
        btnExaminar.setBounds(350, 20, 90, 23);
        btnExaminar.addActionListener(this);

        btnLeer = new JButton("Leer Archivo");
        btnLeer.setBounds(170, 55, 130, 25);
        btnLeer.addActionListener(this);

        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        scroll = new JScrollPane(areaTexto);
        scroll.setBounds(20, 95, 420, 210);

        contenedor.add(lblRuta);
        contenedor.add(campoRuta);
        contenedor.add(btnExaminar);
        contenedor.add(btnLeer);
        contenedor.add(scroll);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnExaminar) {
            JFileChooser selector = new JFileChooser();
            int opcion = selector.showOpenDialog(this);
            if (opcion == JFileChooser.APPROVE_OPTION) {
                campoRuta.setText(selector.getSelectedFile().getAbsolutePath());
            }
        }

        if (e.getSource() == btnLeer) {
            String nombreArchivo = campoRuta.getText();
            FileInputStream archivo;
            InputStreamReader conversor;
            BufferedReader filtro;
            String línea;

            areaTexto.setText("");
            try {
                archivo = new FileInputStream(nombreArchivo);
                conversor = new InputStreamReader(archivo);
                filtro = new BufferedReader(conversor);
                línea = filtro.readLine();
                while (línea != null) {
                    areaTexto.append(línea + "\n");
                    línea = filtro.readLine();
                }
                filtro.close();
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "No se pudo leer el archivo.", "Error", JOptionPane.ERROR_MESSAGE);
                areaTexto.setText("No se pudo leer el archivo.");
            }
        }
    }

    public static void main(String[] args) {
        VentanaLeerArchivo ventana = new VentanaLeerArchivo();
        ventana.setVisible(true);
    }
}
