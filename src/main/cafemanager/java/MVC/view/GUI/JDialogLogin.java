package MVC.view.GUI;


import MVC.model.authentication.Authenticator;
import MVC.model.authentication.MapAuthenticator;
import com.formdev.flatlaf.FlatDarculaLaf;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JDialogLogin extends JDialog {

    private JPanel mainPanel;
    private JTextField loginField;
    private JPasswordField passwordField;
    private JButton connexionButton;
    private JButton annulerButton;

    private boolean authenticated;

    public JDialogLogin(JFrame parent, Authenticator authenticator){
        super(parent, "Connexion", true);

        FlatDarculaLaf.setup();
        authenticated=false;

        setResizable(false);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setContentPane(mainPanel);
        setBounds(200, 200, 400, 150);

        connexionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String login=loginField.getText();
                String password=String.valueOf(passwordField.getPassword());

                if(authenticator.authenticate(login, password)) {
                    authenticated = true;
                    setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(JDialogLogin.this, "Login ou mot de passe incorrect.", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        annulerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                authenticated = false;
                setVisible(false);
            }
        });
    }

    public boolean isAuthenticated() {
        return authenticated;
    }

    public static void main(String[] arg){
        Authenticator authenticator = new MapAuthenticator();

        JDialogLogin fenetre=new JDialogLogin(null, authenticator);
        fenetre.setVisible(true);
    }



}
