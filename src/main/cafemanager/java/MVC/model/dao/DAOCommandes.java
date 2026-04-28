package MVC.model.dao;

import MVC.model.DataAccessCommandes;
import MVC.model.entity.*;
import MVC.model.entity.ProduitException;
import java.time.LocalDate;
import java.util.ArrayList;

public class DAOCommandes implements  DataAccessCommandes{
    private ArrayList<Commande> commandes;
    private static int idCourant=-1;

    public DAOCommandes(){
        commandes=new ArrayList<>();
    }

    @Override
    public int addCommande(Commande commande){
        if(commande == null) return -1;

        commande.setNumCommande(idCourant);
        idCourant++;

        commandes.add(commande.clone());

        return commande.getNumCommande();
    }

    @Override
    public boolean updateCommande(Commande c){
        for(int i=0; i<commandes.size(); i++){
            if(commandes.get(i).getNumCommande()==c.getNumCommande()){
                commandes.set(i, c);
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean deleteCommande(int numCommande){
        for(Commande c:commandes) {
            if(c.getNumCommande()==numCommande) {
                commandes.remove(c);
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean deleteCommande(Commande c){
        for(Commande commande:commandes){
            if(commande.equals(c)){
                commandes.remove(c);
                return true;
            }
        }

        return false;
    }

    @Override
    public Commande getCommandeById(int numCommande){
        for(Commande c:commandes) {
            if(c.getNumCommande()==numCommande) {
                return c.clone();
            }
        }

        return null;
    }

    @Override
    public String toString() {
        return "DAOCommandes{" +
                "commandes = " + commandes +
                "}";
    }

    @Override
    public ArrayList<Commande> getList(){
        ArrayList<Commande> copy=new ArrayList<>();

        for(Commande c:commandes) {
            copy.add(c.clone());
        }

        return copy;
    }

    public static void main(String[] args){
        DataAccessCommandes dao=new DAOCommandes();
        try{
            Employe employe1 = new Employe(1, "Dupont", "Jean", "Serveur");
            Employe employe2 = new Employe(2, "Martin", "Paul", "Caissier");

            TableCafe table1 = new TableCafe(1, 4, true);
            TableCafe table2 = new TableCafe(2, 2, true);

            Produit espresso = new Produit("Espresso", 2.5f, 50, "espresso.jpg");
            espresso.setCodeProduit(1);

            Produit lungo = new Produit("Lungo", 2.99f, 40, "lungo.jpg");
            lungo.setCodeProduit(2);

            Produit latte = new Produit("Latte Machiatto", 3.5f, 30, "latte-machiatto.jpg");
            latte.setCodeProduit(3);

            LigneCommande ligne1 = new LigneCommande(espresso, 2);
            LigneCommande ligne2 = new LigneCommande(lungo, 1);
            LigneCommande ligne3 = new LigneCommande(latte, 3);

            ArrayList<LigneCommande> lignesCommande1 = new ArrayList<>();
            lignesCommande1.add(ligne1);
            lignesCommande1.add(ligne2);

            ArrayList<LigneCommande> lignesCommande2 = new ArrayList<>();
            lignesCommande2.add(ligne3);

            Commande commande1 = new Commande(-1, employe1, table1, LocalDate.now(), lignesCommande1, "en attente");

            Commande commande2 = new Commande(-1, employe2, table2, LocalDate.now(), lignesCommande2, "payée"
            );

            int id1 = dao.addCommande(commande1);
            int id2 = dao.addCommande(commande2);

            System.out.println("Après ajout :");
            System.out.println(dao);

            Commande c = dao.getCommandeById(id1);
            System.out.println("Commande ayant l'id " + id1 + " = " + c);

            c.setStatut("servie");
            dao.updateCommande(c);

            System.out.println("Après modification :");
            System.out.println(dao);

            dao.deleteCommande(id2);

            System.out.println("Après suppression :");
            System.out.println(dao);
        }catch(ProduitException | CommandeException | TableException e){
            System.out.println("Erreur : " + e.getMessage());
        }
    }

}
