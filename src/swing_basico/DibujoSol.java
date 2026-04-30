/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package swing_basico;

import javax.swing.*;
import java.awt.*;
import java.awt.Graphics;
import java.awt.Color;

public class DibujoSol extends JPanel{
     @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Cielo
        g.setColor(new Color(135, 206, 235));
        g.fillRect(0, 0, getWidth(), getHeight());

        // Pasto
        g.setColor(new Color(80, 180, 80));
        g.fillRect(0, getHeight() - 100, getWidth(), 100);

        // Sol
        g.setColor(Color.YELLOW);
        g.fillOval(280, 40, 120, 120);

        // Rayos
        g.setColor(Color.ORANGE);
        for (int i = 0; i < 360; i += 20) {
            int x1 = 340;
            int y1 = 100;
            int x2 = (int) (340 + 90 * Math.cos(Math.toRadians(i)));
            int y2 = (int) (100 + 90 * Math.sin(Math.toRadians(i)));
            g.drawLine(x1, y1, x2, y2);
        }

        // Ojos
        g.setColor(Color.BLACK);
        g.fillOval(315, 80, 10, 10);
        g.fillOval(355, 80, 10, 10);

        // Sonrisa
        g.drawArc(320, 95, 40, 20, 180, 180);

        // Nube izquierda
        g.setColor(Color.WHITE);
        g.fillOval(60, 50, 50, 40);
        g.fillOval(90, 35, 60, 50);
        g.fillOval(130, 50, 50, 40);

        // Nube derecha
        g.fillOval(430, 60, 50, 40);
        g.fillOval(460, 45, 60, 50);
        g.fillOval(500, 60, 50, 40);
    }
}
