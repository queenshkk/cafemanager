package MVC.controller;

import MVC.model.DataAccessLayer;
import MVC.model.entity.Produit;
import MVC.model.entity.Commande;
import MVC.view.ViewCafe;
import java.awt.event.*;
import java.util.ArrayList;

public final class Controller implements ActionListener{
    private DataAccessLayer model;
    private ViewCafe view;

    public Controller(DataAccessLayer model, ViewCafe view){
        this.model=model;
        this.view=view;
        this.view.setController(this);
    }

    public void run(){
        view.displayProduits(model.getProduits());
        view.displayCommandes(model.getCommandes());

        view.run();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand() == ControllerActions.ADD_PRODUIT) {
            Produit p = view.promptForNewProduit();
            if (p != null) {
                model.addProduit(p);
                ArrayList<Produit> produits=model.getProduits();
                view.displayProduits(produits);
                view.showMessage("Produit ajouté avec succès !");
            }
        }

        if (e.getActionCommand() == ControllerActions.DELETE_PRODUIT) {
            Integer codeProduit = view.promptForProduitId();
            if (codeProduit == null) {
                view.showErrorMessage("Vous devez sélectionner un produit !");
                return;
            }
            if (model.deleteProduit(codeProduit)) {
                view.displayProduits(model.getProduits());
                view.showMessage("Produit supprimé avec succès !");
            } else {
                view.showErrorMessage("Erreur de suppression...");
            }
        }

        if (e.getActionCommand() == ControllerActions.UPDATE_PRODUIT) {
            Integer codeProduit = view.promptForProduitId();
            if (codeProduit == null) {
                view.showErrorMessage("Vous devez sélectionner un produit !");
                return;
            }

            Produit p = model.getProduitByCode(codeProduit);
            if (p == null) {
                view.showErrorMessage("Erreur de modification...");
                return;
            }

            Produit updateP = view.promptForUpdateProduit(p);
            model.updateProduit(updateP);
            view.displayProduits(model.getProduits());
            view.showMessage("Produit modifié avec succès !");
        }


        if (e.getActionCommand() == ControllerActions.ADD_COMMANDE) {
            Commande c = view.promptForNewCommande();

            if (c != null) {
                model.addCommande(c);
                ArrayList<Commande> commandes = model.getCommandes();
                view.displayCommandes(commandes);
                view.showMessage("Commande ajoutée avec succès !");
            }
        }

        if (e.getActionCommand() == ControllerActions.DELETE_COMMANDE) {
            Integer numCommande = view.promptForCommandeId();
            if (numCommande == null) {
                view.showErrorMessage("Vous devez sélectionner une commande !");
                return;
            }

            if (model.deleteCommande(numCommande)) {
                view.displayCommandes(model.getCommandes());
                view.showMessage("Commande supprimée avec succès !");
            } else {
                view.showErrorMessage("Erreur de suppression...");
            }
        }
    }
}
