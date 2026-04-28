package MVC.view;

import MVC.controller.Controller;
import MVC.model.entity.Commande;
import MVC.model.entity.Produit;

import java.util.ArrayList;

public interface ViewCommandes {
    Commande promptForNewCommande();

    Commande promptForUpdateCommande(Commande commande);

    Integer promptForCommandeId();

    void displayCommandes(ArrayList<Commande> commandes);

    void setProduits(ArrayList<Produit> produits);

    void showMessage(String message);

    void showErrorMessage(String message);

    void setController(Controller controller);

    void run();
}
