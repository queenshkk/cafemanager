package MVC;

import MVC.controller.Controller;
import MVC.model.authentication.Authenticator;

import MVC.model.authentication.PropertiesAuthenticator;
import MVC.model.dao.DAOCafeSerialized;
import MVC.view.GUI.JDialogLogin;

import javax.swing.*;
import MVC.view.GUI.JFrameCafe;
import com.formdev.flatlaf.FlatDarculaLaf;

import java.io.File;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        FlatDarculaLaf.setup();

        Authenticator authenticator=new PropertiesAuthenticator();

        JDialogLogin dialog=new JDialogLogin(null, true);
        dialog.setVisible(true);

        if(dialog.isAuthenticated()){
            String login=dialog.getLogin();
            String password=dialog.getPassword();

            if(authenticator.authenticate(login, password)){
                JOptionPane.showMessageDialog(null, "Connexion réussie !");

                Controller controller=new Controller(new DAOCafeSerialized(new File("cafemanager.ser")), new JFrameCafe());
                controller.run();
            }
            else{
                JOptionPane.showMessageDialog(null, "Login/mot de passe incorrect!", "Erreur", JOptionPane.ERROR_MESSAGE);

            }
        }


    }
}
