/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prueba3hilos;
import javax.swing.*;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Insets;
import java.awt.Color;

/**
 *
 * @author Abril
 */
public class VentanaVisual extends JFrame {

    private Font defFont = new Font("Georgia", Font.BOLD, 24);
    private Font subFont = new Font("Georgia", Font.PLAIN, 14);

    private JProgressBar[] barras = new JProgressBar[3];

    private JButton botonIniciar;
    private JButton botonParar;
    private JTextArea bitacora;

    private ControladorDescargas controlador;

    public VentanaVisual() {
        this.setSize(new Dimension(700, 700));
        this.setTitle("Descarga Multiple");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        controlador = new ControladorDescargas(this);
        
        JPanel ventana = new JPanel();
        ventana.setBackground(Color.GRAY);
        GridBagLayout layout = new GridBagLayout();
        ventana.setLayout(layout);
        this.add(ventana);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(8, 10, 8, 10);
        
        JLabel label = new JLabel("Descarga Multiple");
        label.setFont(defFont);
        ventana.add(label, gbc);
        
        //barras
        for (int i = 0; i < 3; i++) {
            gbc.gridy++;
            JLabel archivo = new JLabel("Archivo " + (i + 1));
            archivo.setFont(subFont);
            ventana.add(archivo, gbc);
            gbc.gridy++;
            
            barras[i] = new JProgressBar(0, 100);
            barras[i].setPreferredSize(new Dimension(350, 30));
            barras[i].setStringPainted(true);
            ventana.add(barras[i], gbc);
        }

        gbc.gridy++;
        gbc.gridwidth = 1;

        botonIniciar = new JButton("Iniciar descargas");
        botonIniciar.setFont(subFont);
        botonIniciar.addActionListener(e -> {
            controlador.iniciarDescargas();
        });
        
        ventana.add(botonIniciar, gbc);

        gbc.gridx = 1;
        botonParar = new JButton("Cancelar");
        botonParar.setFont(subFont);
        botonParar.setEnabled(false);
        botonParar.addActionListener(e -> {
            controlador.cancelarDescargas();
        });
        ventana.add(botonParar, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        JLabel tituloBitacora = new JLabel("Bitacora");
        tituloBitacora.setFont(subFont);
        ventana.add(tituloBitacora, gbc);

        gbc.gridy++;
        bitacora = new JTextArea();
        bitacora.setFont(subFont);
        bitacora.setEditable(false);

        JScrollPane scroll = new JScrollPane(bitacora);
        scroll.setPreferredSize(new Dimension(450, 170));
        ventana.add(scroll, gbc);
    }
        public void actualizarBarra(int archivo, int progreso) {
            SwingUtilities.invokeLater(() -> {
                barras[archivo - 1].setValue(progreso);
            });
        }

        public void agregarMensaje(String mensaje) {
            SwingUtilities.invokeLater(() -> {
                bitacora.append(mensaje + "\n");
                bitacora.setCaretPosition(
                        bitacora.getDocument().getLength());
            });
        }

        public void reiniciar() {
            SwingUtilities.invokeLater(() -> {
                for (int i = 0; i < 3; i++) {
                    barras[i].setValue(0);
                }

                bitacora.setText("");
            });
        }

        public void presionadoUno(boolean ejecutando) {
            SwingUtilities.invokeLater(() -> {
                botonIniciar.setEnabled(!ejecutando);
                botonParar.setEnabled(ejecutando);
            });
        }
}