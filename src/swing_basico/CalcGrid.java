package swing_basico;
import javax.swing.*;
import java.awt.*;

public class CalcGrid extends JFrame{
    
    private JTextField display;

    public CalcGrid() {
        
        super("Calculadora Grid");

        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout(10, 10));

        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);

        JPanel panelBotones = new JPanel(new GridLayout(4, 3, 8, 8));

        String[] b = {
            "1", "2", "3",
            "4", "5", "6",
            "7", "8", "9",
            "C", "0", "#"
        };

        for (String tx : b) {
            
            JButton boton = new JButton(tx);
            boton.setFont(new Font("Arial", Font.BOLD, 18));

            boton.addActionListener(e -> manejarEntrada(tx));

            panelBotones.add(boton);
        }

        add(display, BorderLayout.NORTH);
        add(panelBotones, BorderLayout.CENTER);
    }

    private void manejarEntrada(String texto) {
        if (texto.equals("C")) {
            display.setText("");
        } else {
            display.setText(display.getText() + texto);
        }
    }
    
}
