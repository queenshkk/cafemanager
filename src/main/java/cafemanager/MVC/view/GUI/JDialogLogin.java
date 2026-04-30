package MVC.view.GUI;
import javax.swing.*;
import java.awt.*;


public class JDialogLogin extends JDialog{

    private JPanel mainPanel;
    private JTextField loginField;
    private JPasswordField passwordField;
    private JButton connexionButton;
    private JButton annulerButton;

    private boolean authenticated;

    public JDialogLogin(JFrame parent, boolean modal) {
        super(parent,"Login...", modal);

        authenticated=false;

        setSize(350, 150);
        setContentPane(mainPanel);
        setLocationRelativeTo(null);

        connexionButton.addActionListener(e -> {
            authenticated=true;
            setVisible(false);
        });

        annulerButton.addActionListener(e -> {
            authenticated=false;
            setVisible(false);
        });

    }

    public String getLogin() {
        return loginField.getText();
    }

    public String getPassword() {
        return new String(passwordField.getPassword());
    }

    public boolean isAuthenticated() {
        return authenticated;
    }

    public static void main(String[] arg){
        JDialogLogin dialog=new JDialogLogin(null, true);
        dialog.setVisible(true);

        if (dialog.isAuthenticated()) {
            System.out.println("Login : " + dialog.getLogin());
            System.out.println("Mot de passe : " + dialog.getPassword());
        } else {
            System.out.println("Connexion annulée");
        }
    }



}
