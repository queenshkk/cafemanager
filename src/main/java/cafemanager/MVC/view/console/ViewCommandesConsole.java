/*package MVC.view.console;

import MVC.controller.*;
import MVC.model.entity.*;
import MVC.view.ViewCommandes;

import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.util.*;

public class ViewCommandesConsole implements ViewCommandes{
    private Controller controller;
    private Scanner scanner;
    private ArrayList<Produit> produits;

    public ViewCommandesConsole(){
        scanner=new Scanner(System.in);
    }

    @Override
    public Commande promptForNewCommande(){
        try{
            System.out.println("---- Nouvelle Commande -----");
            System.out.print("Id employé = ");
            int idEmploye = promptConsoleForInt();

            System.out.print("Nom employé = ");
            String nom = promptConsoleForString();

            System.out.print("Prénom employé = ");
            String prenom = promptConsoleForString();

            System.out.print("Poste employé = ");
            String poste = promptConsoleForString();

            Employe employe=new Employe(idEmploye, nom, prenom, poste);

            System.out.print("Numéro table = ");
            int numTable = promptConsoleForInt();

            System.out.print("Nombre de places table = ");
            int nbPlaces = promptConsoleForInt();

            TableCafe table=new TableCafe(numTable, nbPlaces, true);

            return new Commande(-1, employe, table, LocalDate.now(), new ArrayList<>(), "en attente");
        }catch(CommandeException | TableException e){
            System.out.println("Erreur : " + e.getMessage());
        }
        catch(NumberFormatException e){
            System.out.println("Erreur : Saisie incorrecte !!!");
        }

        return null;
    }

    @Override
    public Commande promptForUpdateCommande(Commande c){
        try{
            System.out.println("----- Modification d'une commande -----");
            System.out.println("Commande à modifier = " + c);
            System.out.println("1) Employé");
            System.out.println("2) Table");
            System.out.println("3) Statut");
            System.out.println("4) Ajouter une ligne");
            System.out.println("5) Supprimer une ligne");

            System.out.println("Que voulez-vous modifier ?");

            int choix=promptConsoleForInt();
            Commande commande=c.clone();

            switch(choix){
                case 1:
                    System.out.println("Ancien employé = " + c.getEmploye());
                    System.out.print("Nouvel employé = ");

                    System.out.print("Id employé = ");
                    int idEmploye=promptConsoleForInt();

                    System.out.print("Nom employé = ");
                    String nom=promptConsoleForString();

                    System.out.print("Prénom employé = ");
                    String prenom=promptConsoleForString();

                    System.out.print("Poste employé = ");
                    String poste=promptConsoleForString();

                    Employe employe=new Employe(idEmploye, nom, prenom, poste);

                    commande.setEmploye(employe);
                    break;
                case 2:
                    System.out.println("Ancienne table = " + c.getTable());
                    System.out.print("Nouvelle table = ");
                    System.out.print("Numéro table = ");
                    int numTable = promptConsoleForInt();

                    System.out.print("Nombre de places = ");
                    int nbPlaces = promptConsoleForInt();

                    TableCafe table = new TableCafe(numTable, nbPlaces, true);
                    commande.setTable(table);
                    break;
                case 3:
                    System.out.println("Ancien statut = " + c.getStatut());
                    System.out.print("Nouveau statut = ");
                    String statut = promptConsoleForString();

                    commande.setStatut(statut);
                    break;
                case 4:
                    System.out.println("Ancienne ligne = " + c.getLignes());
                    System.out.print("Nouvelle lignes = ");
                    System.out.print("Code produit = ");
                    int codeProduit=promptConsoleForInt();

                    System.out.print("Intitulé = ");
                    String intitule=promptConsoleForString();

                    System.out.print("Prix = ");
                    float prix=promptConsoleForFloat();

                    System.out.print("Quantité = ");
                    int quantite=promptConsoleForInt();

                    System.out.print("Image = ");
                    String image=promptConsoleForString();

                    Produit produit=new Produit(intitule, prix, quantite, image);
                    produit.setCodeProduit(codeProduit);

                    System.out.print("Quantité commandée = ");
                    int quantiteCommande=promptConsoleForInt();

                    LigneCommande ligne=new LigneCommande(produit, quantiteCommande);
                    commande.ajouterLigne(ligne);
                    break;
                case 5:
                    System.out.print("Code du produit à supprimer = ");
                    int codeProduitSupp=promptConsoleForInt();

                    commande.supprimerLigne(codeProduitSupp);
                    break;
            }
            return commande;
        }
        catch(ProduitException | CommandeException | TableException e){
            System.out.println("Erreur : " + e.getMessage());
        }
        catch(NumberFormatException e){
            System.out.println("Erreur : Saisie incorrecte !!!");
        }

        return null;
    }

    @Override
    public Integer promptForCommandeId(){
        try{
            System.out.println("----- Sélection d'une commande -----");
            System.out.print("Numéro de commande = ");
            int numCommande= promptConsoleForInt();

            return numCommande;
        }
        catch(NumberFormatException e){
            System.out.println("Erreur : Saisie incorrecte !!!");
        }

        return null;
    }

    @Override
    public void showMessage(String message){
        System.out.println(message);
    }

    @Override
    public void showErrorMessage(String message){
        System.out.println("Erreur : " + message);
    }

    @Override
    public void displayCommandes(ArrayList<Commande> commandes){
        System.out.println("----- Liste des commandes -----");

        for (Commande c:commandes){
            System.out.println(c);
        }
    }

    @Override
    public void run(){
        while (true){
            promptForAction();
        }
    }

    @Override
    public void setController(Controller c){
        controller = c;
    }

    public void promptForAction(){
        try{
            System.out.println("----- MENU COMMANDE -----");
            System.out.println(" 1. Ajouter une commande");
            System.out.println(" 2. Modifier une commande");
            System.out.println(" 3. Supprimer une commande");
            System.out.println(" 4. Quitter");
            System.out.print("Que voulez-vous faire ? ");

            int choix=promptConsoleForInt();

            switch (choix){
                case 1:
                    controller.actionPerformed(new ActionEvent(this, 0, ControllerActions.ADD_COMMANDE));
                    break;
                case 2:
                    controller.actionPerformed(new ActionEvent(this, 0, ControllerActions.UPDATE_COMMANDE));
                    break;
                case 3:
                    controller.actionPerformed(new ActionEvent(this, 0, ControllerActions.DELETE_COMMANDE));
                    break;
                default:
                    System.exit(0);
                    break;
            }
        }
        catch (NumberFormatException e){
            System.out.println("Erreur : Saisie incorrecte !!!");
        }

    }

    private String promptConsoleForString(){
        return scanner.nextLine();
    }

    private float promptConsoleForFloat(){
        String txt = scanner.nextLine();
        float nb = Float.parseFloat(txt);

        return nb;
    }

    private int promptConsoleForInt(){
        String txt = scanner.nextLine();
        int nb = Integer.parseInt(txt);

        return nb;
    }

    @Override
    public void setProduits(ArrayList<Produit> produits) {
        this.produits = produits;
    }
}
*/