/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package swing_basico;
import swing_basico.Controlador.Controlador;
import swing_basico.Vista.Vista;
import swing_basico.Modelo.Modelo;


public class Swing_Basico {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new VentanaDibujoSol().setVisible(true);
        });
    }
    
}
