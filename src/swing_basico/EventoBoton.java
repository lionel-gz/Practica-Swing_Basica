/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package swing_basico;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author dell
 */
public class EventoBoton extends JFrame{
    
     private JButton boton;
    private JLabel contadorLabel;
    private int contador = 0;

    public EventoBoton() {
        super("Evento boton");

        setSize(350, 180);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));

        getContentPane().setBackground(new Color(240, 248, 255));

        boton = new JButton("Pulsame");
        boton.setFont(new Font("Arial", Font.BOLD, 14));
        boton.setFocusPainted(false);

        contadorLabel = new JLabel("Clicks: 0");
        contadorLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        boton.addActionListener(e -> cambiarEstado());

        add(boton);
        add(contadorLabel);
    }

    private void cambiarEstado() {
        contador++;

        boton.setText("¡Gracias!");
        boton.setBackground(new Color(144, 238, 144));
        contadorLabel.setText("Clicks: " + contador);
    }
    
}
