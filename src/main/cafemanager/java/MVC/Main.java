package MVC;

import MVC.controller.Controller;
import MVC.model.authentication.Authenticator;
import MVC.model.authentication.MapAuthenticator;
import MVC.model.dao.DAOCommandes;
import MVC.model.dao.DAOProduits;
import MVC.view.GUI.JDialogLogin;
import MVC.view.GUI.JFrameCafe;
import MVC.view.GUI.JFrameCommandes;
import MVC.view.GUI.JFrameProduits;
import MVC.model.DataAccessCommandes;
import MVC.model.DataAccessLayer;
import MVC.view.console.ViewProduitsConsole;
import MVC.view.console.ViewCommandesConsole;
import MVC.view.ViewCommandes;
import MVC.view.ViewProduits;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Authenticator authenticator = new MapAuthenticator();

        JDialogLogin loginDialog = new JDialogLogin(null, authenticator);

        loginDialog.setVisible(true);

        if(loginDialog.isAuthenticated()) {
            Controller controller=new Controller(new DAOProduits(), new DAOCommandes(), new JFrameCafe(), new JFrameCafe());
            controller.run();
        }

    }
}
