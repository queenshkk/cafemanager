package MVC.model;

import MVC.model.entity.Produit;
import java.util.ArrayList;

public interface DataAccessLayer{
    int addProduit(Produit produit);

    boolean updateProduit(Produit p);

    boolean deleteProduit(int codeProduit);

    boolean deleteProduit(Produit p);

    Produit getProduitById(int codeProduit);

    ArrayList<Produit> getList();
}
