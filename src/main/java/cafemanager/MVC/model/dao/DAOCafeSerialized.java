package MVC.model.dao;

import MVC.model.DataAccessLayer;
import MVC.model.entity.*;

import java.io.*;
import java.util.ArrayList;

public class DAOCafeSerialized implements DataAccessLayer {
    private ArrayList<Produit> produits;
    private ArrayList<Commande> commandes;

    private static int codeProduitCourant;
    private static int numCommandeCourant;

    private File fichier;

    public DAOCafeSerialized(File fichier) {
        this.fichier = fichier;

        if (fichier.exists()) {
            readData();
        } else {
            produits = new ArrayList<>();
            commandes = new ArrayList<>();
            codeProduitCourant = 1;
            numCommandeCourant = 1;
            importerProduitsCSV("produits.csv");

            writeData();
        }
    }

    @Override
    public int addProduit(Produit p){
        if(p==null) return -1;

        p.setCodeProduit(codeProduitCourant);
        codeProduitCourant++;

        produits.add(p);
        writeData();
        return p.getCodeProduit();
    }

    @Override
    public boolean updateProduit(Produit p){
        for(int i=0; i<produits.size(); i++){
            if(produits.get(i).getCodeProduit()==p.getCodeProduit()){
                produits.set(i, p);
                writeData();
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
                writeData();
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
        writeData();

        return c.getNumCommande();
    }

    @Override
    public boolean deleteCommande(int numCommande) {
        for (Commande c: commandes) {
            if (c.getNumCommande() == numCommande) {
                commandes.remove(c);
                writeData();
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

    private void writeData() {
        try {
            FileOutputStream fos = new FileOutputStream(fichier);
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            oos.writeInt(codeProduitCourant);
            oos.writeInt(numCommandeCourant);
            oos.writeObject(produits);
            oos.writeObject(commandes);

            oos.close();
            fos.close();

        } catch (IOException e) {
            System.out.println("Erreur Ecriture Data : " + e.getMessage());
        }
    }

    private void readData() {
        try {
            FileInputStream fis = new FileInputStream(fichier);
            ObjectInputStream ois = new ObjectInputStream(fis);

            codeProduitCourant = ois.readInt();
            numCommandeCourant = ois.readInt();

            produits = (ArrayList<Produit>) ois.readObject();
            commandes = (ArrayList<Commande>) ois.readObject();

            ois.close();
            fis.close();

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erreur Lecture Data : " + e.getMessage());
            produits = new ArrayList<>();
            commandes = new ArrayList<>();
            codeProduitCourant = 1;
            numCommandeCourant = 1;
        }
    }

    public void importerProduitsCSV(String nomFichier) {
        ProduitCsvReader reader = new ProduitCsvReader(nomFichier);
        ArrayList<Produit> produitsImportes = reader.read();

        for (Produit p : produitsImportes) {
            addProduit(p);
        }
    }

    public static void main(String[] args) {
        File fichier = new File("cafemanager.ser");
        System.out.println("Fichier = " + fichier.getAbsolutePath());

        DataAccessLayer dao = new DAOCafeSerialized(fichier);

        try {
            Produit cafe = new Boisson("Cafe latte", 3.50f, "images/latte.png", "M", true);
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

            System.out.println("\n--- Test relecture fichier ---");

            DataAccessLayer daoRecharge = new DAOCafeSerialized(fichier);

            System.out.println("DAO rechargé depuis le fichier :");
            System.out.println(daoRecharge);

        } catch (ProduitException e) {
            System.out.println("Erreur produit : " + e.getMessage());
        } catch (CommandeException e) {
            System.out.println("Erreur commande : " + e.getMessage());
        }
    }
}
