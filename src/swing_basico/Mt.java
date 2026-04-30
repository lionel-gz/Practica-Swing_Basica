/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package swing_basico;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;


public class Mt extends JFrame{
    
    private JLabel labelMouse;
    private JLabel labelTecla;
    private JTextField campoTexto;

    public Mt() {
        
        super("Mouse y Teclado");

        setSize(500, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout(10, 10));

        labelMouse = new JLabel("Mueva el mouse dentro de la ventana");
        labelMouse.setFont(new Font("Arial", Font.PLAIN, 16));

        labelTecla = new JLabel("Presione una tecla");
        labelTecla.setFont(new Font("Arial", Font.PLAIN, 16));

        campoTexto = new JTextField();
        campoTexto.setFont(new Font("Arial", Font.PLAIN, 16));

        JPanel panelCentro = new JPanel(new BorderLayout(10, 10));
        panelCentro.add(labelMouse, BorderLayout.NORTH);
        panelCentro.add(campoTexto, BorderLayout.CENTER);
        panelCentro.add(labelTecla, BorderLayout.SOUTH);

        add(panelCentro, BorderLayout.CENTER);

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                labelMouse.setText("Mouse en: X=" + e.getX() + " Y=" + e.getY());
            }
        });

        campoTexto.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent evt) {
                labelTecla.setText("Tecla presionada: " + evt.getKeyChar());
            }
        });
    }
}
