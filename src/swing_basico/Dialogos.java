package swing_basico;
import javax.swing.*;
import java.awt.*;

public class Dialogos extends JFrame{
    
    public Dialogos() {
        super("Dialogos");

        setSize(400, 150);
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new FlowLayout(FlowLayout.CENTER, 15, 30));

        JButton btnMensaje = new JButton("Mensaje");
        JButton btnEntrada = new JButton("Entrada");
        JButton btnConfirmacion = new JButton("Confirmar");

        btnMensaje.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                    this,
                    "Este es un mensaje informativo.",
                    "Mensaje",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        btnEntrada.addActionListener(e -> {
            String nombre = JOptionPane.showInputDialog(
                    this,
                    "Ingresá tu nombre:"
            );

            if (nombre != null && !nombre.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Hola, " + nombre + "!");
            }
        });

        btnConfirmacion.addActionListener(e -> {
            int opcion = JOptionPane.showConfirmDialog(
                    this,
                    "¿Deseás continuar?",
                    "Confirmación",
                    JOptionPane.YES_NO_OPTION
            );

            if (opcion == JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(this, "Continuando...");
            } else {
                JOptionPane.showMessageDialog(this, "Operación cancelada.");
            }
        });

        
        
        add(btnMensaje);
        
        add(btnEntrada);
        
        add(btnConfirmacion);
    }
}
