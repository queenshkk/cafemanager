package MVC.model.dao;

import MVC.model.DataAccessLayer;
import MVC.model.entity.Commande;
import MVC.model.entity.Produit;

import java.util.ArrayList;

public class DAOCafe implements DataAccessLayer {
    private ArrayList<Produit> produits;
    private ArrayList<Commande> commandes;

    private static int codeProduitCourant=1;
    private static int numCommandeCourant=1;

    public DAOProduits(){
        produits=new ArrayList<>();
    }

    @Override
    public int addProduit(Produit p){
        if(p==null) return -1;

        p.setCodeProduit(idCourant);
        idCourant++;

        produits.add(p);

        return p.getCodeProduit();
    }

    @Override
    public boolean updateProduit(Produit p){
        for(int i=0; i<produits.size(); i++){
            if(produits.get(i).getCodeProduit()==p.getCodeProduit()){
                produits.set(i, p);
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean deleteProduit(int codeProduit){
        for(Produit p:produits){
            if(p.getCodeProduit()==codeProduit){
                produits.remove(p);
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean deleteProduit(Produit p){
        for(Produit produit:produits){
            if(produit.equals(p)){
                produits.remove(produit);
                return true;
            }
        }

        return false;
    }

    @Override
    public Produit getProduitById(int codeProduit) {
        for(Produit p:produits){
            if(p.getCodeProduit()==codeProduit){
                return p.clone();
            }
        }

        return null;
    }

    @Override
    public String toString(){
        return "DAOProduits{" +
                "produits = " + produits +
                "}";
    }

    @Override
    public ArrayList<Produit> getList(){
        ArrayList<Produit> copy=new ArrayList<>();

        for(Produit p:produits){
            copy.add(p.clone());
        }

        return copy;
    }

    public static void main(String[] args){
        DataAccessLayer dao=new DAOProduits();
        try{
            dao.addProduit(new Produit("Espresso", 2.5f, 5, "espresso.jpg"));
            dao.addProduit(new Produit("Lungo", 2.99f, 5, "lungo.jpg"));
            dao.addProduit(new Produit("Cafe", 3.5f, 5, "cafe.jpg"));
            dao.addProduit(new Produit("Latte Machiatto", 3.5f, 5, "latte-machiatto.jpg"));

            System.out.println(dao);
            Produit p=dao.getProduitById(3);
            System.out.println("Article ayant l'id 3 = " + p);
            p.setQuantite(25);
            p.setPrix(5);
            dao.updateProduit(p);

            System.out.println(dao);
            dao.deleteProduit(2);
            System.out.println(dao);
        }catch(ProduitException e){
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
*/