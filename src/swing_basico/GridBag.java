
package swing_basico;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author dell
 */

public class GridBag extends JFrame{
    
    public GridBag() {
        super("Login");

        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        JLabel lblUsuario = new JLabel("Usuario :");
        JLabel lblClave = new JLabel("Contraseña :");

        JTextField txtUsuario = new JTextField(15);
        JPasswordField txtClave = new JPasswordField(15);

        JCheckBox chkRecordar = new JCheckBox("Recordarme");
        JButton btnLogin = new JButton("Iniciar sesión");

        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        add(lblUsuario, gbc);

        gbc.gridx = 1;
        add(txtUsuario, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        add(lblClave, gbc);

        gbc.gridx = 1;
        add(txtClave, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        add(chkRecordar, gbc);

        gbc.gridx = 1;
        gbc.gridy = 3;
        add(btnLogin, gbc);

        btnLogin.addActionListener(e -> {
            String usuario = txtUsuario.getText();
            String clave = new String(txtClave.getPassword());

            if (usuario.equals("admin") && clave.equals("1234")) {
                JOptionPane.showMessageDialog(this, "Inicio de sesión correcto");
            } else {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos");
            }
        });
    }
}
