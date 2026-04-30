/*package MVC.view.console;

import MVC.controller.*;
import MVC.model.entity.*;
import MVC.view.ViewProduits;

import java.awt.event.ActionEvent;
import java.util.*;

public class ViewProduitsConsole implements ViewProduits {
    private Controller controller;
    private Scanner scanner;

    public ViewProduitsConsole(){
        scanner=new Scanner(System.in);
    }

    @Override
    public Produit promptForNewProduit(){
        try{
            System.out.println("---- Nouveau Produit -----");
            System.out.print("Intitulé = ");
            String intitule = promptConsoleForString();

            System.out.print("Prix = ");
            float prix = promptConsoleForFloat();

            System.out.print("Quantité = ");
            int quantite = promptConsoleForInt();

            System.out.print("Image = ");
            String image =promptConsoleForString();

            return new Produit(intitule, prix, quantite, image);
        }catch(ProduitException e){
            System.out.println("Erreur : " + e.getMessage());
        }
        catch(NumberFormatException e){
            System.out.println("Erreur : Saisie incorrecte !!!");
        }

        return null;
    }

    @Override
    public Produit promptForUpdateProduit(Produit p){
        try{
            System.out.println("----- Modification d'un produit -----");
            System.out.println("Produit à modifier = " + p);
            System.out.println("1) Intitulé");
            System.out.println("2) Prix");
            System.out.println("3) Quantité");
            System.out.println("4) Image");

            System.out.println("Que voulez-vous modifier ?");

            int choix=promptConsoleForInt();
            Produit produit=p.clone();

            switch(choix){
                case 1:
                    System.out.println("Ancien intitulé = " + p.getIntitule());
                    System.out.print("Nouvel intitulé = ");
                    String intitule = promptConsoleForString();
                    produit.setIntitule(intitule);
                    break;
                case 2:
                    System.out.println("Ancien prix = " + p.getPrix());
                    System.out.print("Nouveau prix = ");
                    float prix = promptConsoleForFloat();
                    produit.setPrix(prix);
                    break;
                case 3:
                    System.out.println("Ancienne quantité = " + p.getQuantite());
                    System.out.print("Nouvelle quantité = ");
                    int quantite = promptConsoleForInt();
                    produit.setQuantite(quantite);
                    break;
                case 4:
                    System.out.println("Ancienne image = " + p.getImage());
                    System.out.print("Nouvelle image = ");
                    String image = promptConsoleForString();
                    produit.setImage(image);
                    break;
            }
            return produit;
        }
        catch(ProduitException e){
            System.out.println("Erreur : " + e.getMessage());
        }
        catch(NumberFormatException e){
            System.out.println("Erreur : Saisie incorrecte !!!");
        }

        return null;
    }

    @Override
    public Integer promptForProduitId(){
        try{
            System.out.println("----- Sélection d'un produit -----");
            System.out.print("Code du produit = ");
            int codeProduit = promptConsoleForInt();

            return codeProduit;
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
    public void displayProduits(ArrayList<Produit> produits){
        System.out.println("----- Liste des produits -----");

        for (Produit p:produits){
            System.out.println(p);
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
            System.out.println("----- MENU -----");
            System.out.println(" 1. Ajouter un produit");
            System.out.println(" 2. Modifier un produit");
            System.out.println(" 3. Supprimer un produit");
            System.out.println(" 4. Quitter");
            System.out.print("Que voulez-vous faire ? ");

            int choix = promptConsoleForInt();

            switch (choix){
                case 1:
                    controller.actionPerformed(new ActionEvent(this, 0, ControllerActions.ADD));
                    break;
                case 2:
                    controller.actionPerformed(new ActionEvent(this, 0, ControllerActions.UPDATE));
                    break;
                case 3:
                    controller.actionPerformed(new ActionEvent(this, 0, ControllerActions.DELETE));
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
}
*/