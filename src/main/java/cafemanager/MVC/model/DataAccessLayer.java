package MVC.model;

import MVC.model.entity.Commande;
import MVC.model.entity.Produit;
import java.util.ArrayList;

public interface DataAccessLayer{
    /* ------------- PRODUIT ---------------*/
    int addProduit(Produit produit);

    boolean updateProduit(Produit p);

    boolean deleteProduit(int codeProduit);

    Produit getProduitByCode(int codeProduit);

    ArrayList<Produit> getProduits();

    /* ------------- COMMANDE ---------------*/

    int addCommande(Commande c);

    boolean deleteCommande(int numCommande);

    Commande getCommandeByNum(int numCommande);

    ArrayList<Commande> getCommandes();

}
