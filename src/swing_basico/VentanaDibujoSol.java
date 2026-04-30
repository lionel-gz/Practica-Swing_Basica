/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package swing_basico;
import javax.swing.JFrame;


public class VentanaDibujoSol extends JFrame{

    public VentanaDibujoSol() {
        super("Dibujo con Swing");

        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        add(new DibujoSol());
    }
}
