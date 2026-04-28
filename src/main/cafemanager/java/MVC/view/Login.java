package MVC.view;


import MVC.model.authentication.User;
import com.formdev.flatlaf.FlatDarculaLaf;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JDialog {

    private JPanel mainPanel;
    private JTextField loginField;
    private JPasswordField passwordField;
    private JButton seConnecterButton;
    private JButton annulerButton;

    private User user;

    public Login(){
        FlatDarculaLaf.setup();
        setTitle("Connexion");
        setModal(true);
        setResizable(false);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setContentPane(mainPanel);
        setBounds(200, 200, 400, 150);

        seConnecterButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String login=loginField.getText();
                String password=String.valueOf(passwordField.getPassword());
                user=new User(login, password);
                setVisible(false);
            }
        });

        annulerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                user=null;
                setVisible(false);
            }
        });
    }

    public User getUser(){
        return user;
    }

    public static void main(String[] arg){
        Login fenetre=new Login();
        fenetre.setVisible(true);
    }

    public String getLogin(){
        return loginField.getText();
    }

    public String getPassword(){
        return new String(passwordField.getPassword());
    }


}
