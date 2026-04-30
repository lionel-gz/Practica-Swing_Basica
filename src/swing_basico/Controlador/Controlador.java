/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package swing_basico.Controlador;
import swing_basico.Vista.Vista;
import swing_basico.Modelo.Modelo;

public class Controlador {
    
    
    private Modelo modelo;
    private Vista vista;

    public Controlador(Modelo modelo,Vista vista) {
        this.modelo = modelo;
        this.vista = vista;

        this.vista.getBtnSumar().addActionListener(e -> {
            modelo.incrementar();
            actualizarVista();
        });

        this.vista.getBtnRestar().addActionListener(e -> {
            modelo.decrementar();
            actualizarVista();
        });

        this.vista.getBtnReset().addActionListener(e -> {
            modelo.reiniciar();
            actualizarVista();
        });

        actualizarVista();
    }

    private void actualizarVista() {
        vista.getLabelContador().setText(String.valueOf(modelo.getValor()));
    }
    
}


/* para ejecutar : (esto iria en el main)

javax.swing.SwingUtilities.invokeLater(() -> {
            ContadorModel model = new ContadorModel();
            ContadorView view = new ContadorView();
            new ContadorController(model, view);

            view.setVisible(true);
        });



*/
