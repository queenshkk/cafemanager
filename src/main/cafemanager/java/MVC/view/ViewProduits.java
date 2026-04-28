package MVC.view;

import MVC.controller.Controller;
import MVC.model.entity.Produit;
import java.util.ArrayList;

public interface ViewProduits {
    Produit promptForNewProduit();

    Produit promptForUpdateProduit(Produit p);

    Integer promptForProduitId();

    void showMessage(String message);

    void showErrorMessage(String message);

    void displayProduits(ArrayList<Produit> produits);

    void run();

    void setController(Controller c);
}
