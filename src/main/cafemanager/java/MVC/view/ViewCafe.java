package MVC.view;

import MVC.controller.Controller;
import MVC.model.entity.Commande;
import MVC.model.entity.Produit;
import java.util.ArrayList;

public interface ViewProduits {
    Produit promptForNewProduit();

    Produit promptForUpdateProduit(Produit p);

    Integer promptForProduitId();


    Commande promptForNewCommande();

    Integer promptForCommandeId();



    void showMessage(String message);

    void showErrorMessage(String message);

    void displayProduits(ArrayList<Produit> produits);

    void displayCommandes(ArrayList<Commande> commandes);

    void run();

    void setController(Controller c);
}
