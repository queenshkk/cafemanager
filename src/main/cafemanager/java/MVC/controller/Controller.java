package MVC.controller;

import MVC.model.DataAccessLayer;
import MVC.model.DataAccessCommandes;
import MVC.model.entity.Produit;
import MVC.model.entity.Commande;
import MVC.view.ViewProduits;
import MVC.view.ViewCommandes;
import java.awt.event.*;
import java.util.ArrayList;

public final class Controller implements ActionListener{
    private DataAccessLayer modelProduits;
    private DataAccessCommandes modelCommandes;

    private ViewProduits viewProduits;
    private ViewCommandes viewCommandes;

    public Controller(DataAccessLayer modelProduits, DataAccessCommandes modelCommandes, ViewProduits viewProduits, ViewCommandes viewCommandes){
        this.modelProduits=modelProduits;
        this.modelCommandes=modelCommandes;

        this.viewProduits=viewProduits;
        this.viewCommandes=viewCommandes;

        this.viewProduits.setController(this);
        this.viewCommandes.setController(this);
    }

    public void run(){
        viewCommandes.setProduits(modelProduits.getList());

        viewProduits.displayProduits(modelProduits.getList());
        viewProduits.run();

        viewCommandes.displayCommandes(modelCommandes.getList());
        viewCommandes.run();
    }

    @Override
    public void actionPerformed(ActionEvent e){
        /*--------------------PRODUITS------------------*/
        if(e.getActionCommand()==ControllerActions.ADD){
            Produit p=viewProduits.promptForNewProduit();
            if(p!=null){
                modelProduits.addProduit(p);
                ArrayList<Produit> produits=modelProduits.getList();
                viewProduits.displayProduits(produits);
                viewProduits.showMessage("Ajout produit effectué avec succès !");
            }
        }

        if(e.getActionCommand()==ControllerActions.DELETE){
            Integer id=viewProduits.promptForProduitId();
            if(id==null){
                viewProduits.showErrorMessage("Vous devez sélectionner un produit !");
                return;
            }
            if(modelProduits.deleteProduit(id)){
                viewProduits.displayProduits(modelProduits.getList());
                viewProduits.showMessage("Suppression produit effectué avec succès !");
            }
            else{
                viewProduits.showErrorMessage("Erreur de suppression...");
            }
        }

        if(e.getActionCommand()==ControllerActions.UPDATE){
            Integer id=viewProduits.promptForProduitId();
            if(id==null){
                viewProduits.showErrorMessage("Vous devez sélectionner un produit !");
                return;
            }

            Produit p=modelProduits.getProduitById(id);
            if(p==null){
                viewProduits.showErrorMessage("Erreur de modification...");
                return;
            }

            Produit updateP= viewProduits.promptForUpdateProduit(p);
            modelProduits.updateProduit(updateP);
            viewProduits.displayProduits(modelProduits.getList());
            viewProduits.showMessage("Modification produit effectuée avec succès !");
        }

        /*--------------------COMMANDES------------------*/

        if(e.getActionCommand()==ControllerActions.ADD_COMMANDE){
            viewCommandes.setProduits(modelProduits.getList());

            Commande c=viewCommandes.promptForNewCommande();
            if(c!=null){
                modelCommandes.addCommande(c);
                ArrayList<Commande> commandes=modelCommandes.getList();
                viewCommandes.displayCommandes(commandes);
                viewCommandes.showMessage("Ajout commande effectué avec succès !");
            }
        }

        if(e.getActionCommand()==ControllerActions.DELETE_COMMANDE){
            Integer id=viewCommandes.promptForCommandeId();
            if(id==null){
                viewCommandes.showErrorMessage("Vous devez sélectionner une commande !");
                return;
            }
            if(modelCommandes.deleteCommande(id)){
                viewCommandes.displayCommandes(modelCommandes.getList());
                viewCommandes.showMessage("Suppression commande effectué avec succès !");
            }
            else{
                viewCommandes.showErrorMessage("Erreur de suppression...");
            }
        }

        if(e.getActionCommand()==ControllerActions.UPDATE_COMMANDE){
            Integer id=viewCommandes.promptForCommandeId();
            if(id==null){
                viewCommandes.showErrorMessage("Vous devez sélectionner une commande !");
                return;
            }

            Commande c=modelCommandes.getCommandeById(id);
            if(c==null){
                viewCommandes.showErrorMessage("Erreur de modification...");
                return;
            }
            viewCommandes.setProduits(modelProduits.getList());

            Commande updateC= viewCommandes.promptForUpdateCommande(c);
            modelCommandes.updateCommande(updateC);
            viewCommandes.displayCommandes(modelCommandes.getList());
            viewCommandes.showMessage("Modification commande effectuée avec succès !");
        }
    }
}
