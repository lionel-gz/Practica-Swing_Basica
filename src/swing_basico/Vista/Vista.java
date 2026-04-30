
package swing_basico.Vista;
import javax.swing.*;
import java.awt.*;


public class Vista extends JFrame{
    private JLabel labelContador;
    private JButton btnSumar;
    private JButton btnRestar;
    private JButton btnReset;

    public Vista() {
        super("Contador MVC");

        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        labelContador = new JLabel("0", SwingConstants.CENTER);
        labelContador.setFont(new Font("Arial", Font.BOLD, 32));

        btnSumar = new JButton("Sumar");
        btnRestar = new JButton("Restar");
        btnReset = new JButton("Reset");

        JPanel panelBotones = new JPanel(new GridLayout(1, 3, 10, 10));
        panelBotones.add(btnSumar);
        panelBotones.add(btnRestar);
        panelBotones.add(btnReset);

        add(labelContador, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    
    
    public JLabel getLabelContador() {
        return labelContador;
    }

    public JButton getBtnSumar() {
        return btnSumar;
    }

    public JButton getBtnRestar() {
        return btnRestar;
    }

    public JButton getBtnReset() {
        return btnReset;
    }
}
