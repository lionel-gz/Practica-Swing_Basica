/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package swing_basico;
import javax.swing.*;
import java.awt.*;

public class VentanaSaludo extends JFrame{
    
    private JTextField campoNombre;
    private JButton botonSaludar;

    public VentanaSaludo() {
        super("Ventana Saludo");

        setSize(450, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new FlowLayout(FlowLayout.CENTER, 15, 25));

        getContentPane().setBackground(new Color(245, 245, 245));

        JLabel etiqueta = new JLabel("Nombre:");
        etiqueta.setFont(new Font("Arial", Font.BOLD, 14));

        campoNombre = new JTextField(18);
        campoNombre.setFont(new Font("Arial", Font.PLAIN, 14));

        botonSaludar = new JButton("Saludar");
        botonSaludar.setFocusPainted(false);

        botonSaludar.addActionListener(e -> saludar());
        campoNombre.addActionListener(e -> saludar());

        add(etiqueta);
        add(campoNombre);
        add(botonSaludar);
    }

    private void saludar() {
        String nombre = campoNombre.getText().trim();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Por favor, ingresá tu nombre.",
                    "Campo vacío",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "¡Hola, " + nombre + "!",
                "Saludo",
                JOptionPane.INFORMATION_MESSAGE
        );

        campoNombre.setText("");
        campoNombre.requestFocus();
    }
}
