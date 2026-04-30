package MVC.model.dao;

import MVC.model.DataAccessLayer;
import MVC.model.entity.*;

import java.util.ArrayList;

public class DAOCafe implements DataAccessLayer {
    protected ArrayList<Produit> produits;
    protected ArrayList<Commande> commandes;

    protected static int codeProduitCourant=1;
    protected static int numCommandeCourant=1;

    public DAOCafe(){
        produits=new ArrayList<>();
        commandes=new ArrayList<>();
    }

    @Override
    public int addProduit(Produit p){
        if(p==null) return -1;

        p.setCodeProduit(codeProduitCourant);
        codeProduitCourant++;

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
    public Produit getProduitByCode(int codeProduit) {
        for(Produit p:produits){
            if(p.getCodeProduit()==codeProduit){
                return p.clone();
            }
        }

        return null;
    }

    @Override
    public ArrayList<Produit> getProduits(){
        ArrayList<Produit> copy=new ArrayList<>();

        for(Produit p:produits){
            copy.add(p.clone());
        }

        return copy;
    }

    @Override
    public int addCommande(Commande c) {
        if(c==null) return -1;

        try {
            c.setNumCommande(numCommandeCourant);
        }catch(CommandeException e){
            return -1;
        }
        numCommandeCourant++;

        commandes.add(c);

        return c.getNumCommande();
    }

    @Override
    public boolean deleteCommande(int numCommande) {
        for (Commande c: commandes) {
            if (c.getNumCommande() == numCommande) {
                commandes.remove(c);
                return true;
            }
        }

        return false;
    }

    @Override
    public Commande getCommandeByNum(int numCommande) {
        for(Commande c:commandes){
            if(c.getNumCommande()==numCommande){
                return c.clone();
            }
        }

        return null;
    }

    @Override
    public ArrayList<Commande> getCommandes() {
        ArrayList<Commande> copy = new ArrayList<>();

        for (Commande c: commandes) {
            copy.add(c.clone());
        }

        return copy;
    }

    @Override
    public String toString() {
        return "DAOCafe{" +
                "produits=" + produits +
                ", commandes=" + commandes +
                '}';
    }


    public static void main(String[] args){
        DataAccessLayer dao=new DAOCafe();
        try{
            Produit cafe = new Boisson("Café latte", 3.50f, "images/latte.png", "moyen", true);
            Produit croissant = new Patisserie("Croissant", 1.80f, "images/croissant.png",
                    java.time.LocalDate.now(), "gluten, beurre");

            int codeCafe = dao.addProduit(cafe);
            int codeCroissant = dao.addProduit(croissant);

            System.out.println("Après ajout des produits :");
            System.out.println(dao);

            Produit produitTrouve = dao.getProduitByCode(codeCafe);
            System.out.println("Produit trouvé avec le code " + codeCafe + " : " + produitTrouve);

            Produit cafeModifie = dao.getProduitByCode(codeCafe);
            cafeModifie.setPrix(4.00f);
            dao.updateProduit(cafeModifie);

            System.out.println("Après modification du prix du café :");
            System.out.println(dao);

            dao.deleteProduit(codeCroissant);

            System.out.println("Après suppression du croissant :");
            System.out.println(dao);

            Employe employe = new Employe("Dupont", "Jean", 1, "Serveur");

            Commande commande = new Commande(1, employe, java.time.LocalDate.now());
            commande.ajouterLigne(new LigneCommande(dao.getProduitByCode(codeCafe), 2));

            int numCommande = dao.addCommande(commande);

            System.out.println("Après ajout d'une commande :");
            System.out.println(dao);

            Commande commandeTrouvee = dao.getCommandeByNum(numCommande);
            System.out.println("Commande trouvée avec le numéro " + numCommande + " : " + commandeTrouvee);

            dao.deleteCommande(numCommande);

            System.out.println("Après suppression de la commande :");
            System.out.println(dao);

        } catch (ProduitException e) {
            System.out.println("Erreur produit : " + e.getMessage());
        } catch (CommandeException e) {
            System.out.println("Erreur commande : " + e.getMessage());
        }
    }
}
