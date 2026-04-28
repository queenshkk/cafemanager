package MVC;

import MVC.controller.Controller;
import MVC.model.dao.DAOCommandes;
import MVC.model.dao.DAOProduits;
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
        Controller controller=new Controller(new DAOProduits(), new DAOCommandes(), new JFrameProduits(), new JFrameCommandes());

        //Controller controller=new Controller(new DAOProduits(), new DAOCommandes(), new ViewProduitsConsole(), new ViewCommandesConsole());
        controller.run();
    }
}
