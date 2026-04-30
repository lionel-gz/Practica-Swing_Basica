
package swing_basico;
import javax.swing.*;
import java.awt.*;

public class FormularioU extends JFrame{
    
    private JTextField campoNombre;
    private JTextField campoDni;
    private JTextField campoDia;
    private JTextField campoMes;
    private JTextField campoAnio;
    private JTextField campoEmail;
    private JTextField campoTelefono;

    public FormularioU() {
        super("Formulario de Usuario");

        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        
        JPanel panelFecha = new JPanel();
        panelFecha.add(campoDia = new JTextField(2));
        panelFecha.add(new JLabel("/"));
        panelFecha.add(campoMes = new JTextField(2));
        panelFecha.add(new JLabel("/"));
        panelFecha.add(campoAnio = new JTextField(4));

        
        JPanel panelDatos = new JPanel(new GridLayout(5, 2, 8, 8));

        panelDatos.add(new JLabel("Nombre:"));
        panelDatos.add(campoNombre = new JTextField());

        panelDatos.add(new JLabel("DNI:"));
        panelDatos.add(campoDni = new JTextField());

        panelDatos.add(new JLabel("Fecha Nac.:"));
        panelDatos.add(panelFecha);

        panelDatos.add(new JLabel("Email:"));
        panelDatos.add(campoEmail = new JTextField());

        panelDatos.add(new JLabel("Teléfono:"));
        panelDatos.add(campoTelefono = new JTextField());

        // Panel botones
        JPanel panelBotones = new JPanel();

        JButton btnAceptar = new JButton("Aceptar");
        JButton btnCancelar = new JButton("Cancelar");

        btnAceptar.addActionListener(e -> validarFormulario());
        btnCancelar.addActionListener(e -> limpiarCampos());

        panelBotones.add(btnAceptar);
        panelBotones.add(btnCancelar);

        add(panelDatos, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private void validarFormulario() {
        if (campoNombre.getText().trim().isEmpty() || campoDni.getText().trim().isEmpty() || campoEmail.getText().trim().isEmpty() || campoTelefono.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Completá todos los campos obligatorios.",
                    "Error",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
            
        }

        JOptionPane.showMessageDialog(
                this,
                "El usuario se ha registrado correctamente.",
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void limpiarCampos() {
        campoNombre.setText("");
        campoDni.setText("");
        campoDia.setText("");
        campoMes.setText("");
        campoAnio.setText("");
        campoEmail.setText("");
        campoTelefono.setText("");
    }
}
