package MVC.model.entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

public class Commande implements Serializable {
    private int numCommande;
    private Employe employe;
    private LocalDate dateCommande;
    private ArrayList<LigneCommande> lignes;

    public Commande(){
        numCommande=-1;
        employe=null;
        dateCommande=LocalDate.now();
        lignes=new ArrayList<>();
    }

    public Commande(int numCommande, Employe employe, LocalDate dateCommande) throws CommandeException{
        if(numCommande <0){
            throw new CommandeException("Numéro de commande invalide !");
        }
        if(employe==null) {
            throw new CommandeException("Employé invalide !");
        }
        if(dateCommande==null) {
            throw new CommandeException("Date invalide !");
        }

        this.numCommande=numCommande;
        this.employe=employe;
        this.dateCommande=dateCommande;
        this.lignes=new ArrayList<>();
    }

    public int getNumCommande(){
        return numCommande;
    }

    public void setNumCommande(int numCommande) throws CommandeException{
        if(numCommande <0){
            throw new CommandeException("Numéro de commande invalide !");
        }

        this.numCommande=numCommande;
    }

    public Employe getEmploye(){
        return employe;
    }

    public void setEmploye(Employe employe) throws CommandeException{
        if(employe==null) {
            throw new CommandeException("Employé invalide !");
        }

        this.employe=employe;
    }

    public LocalDate getDateCommande(){
        return dateCommande;
    }

    public void setDateCommande(LocalDate dateCommande) throws CommandeException{
        if(dateCommande==null) {
            throw new CommandeException("Date invalide !");
        }

        this.dateCommande=dateCommande;
    }

    public ArrayList<LigneCommande> getLignes(){
        return new ArrayList<>(lignes);
    }

    public void ajouterLigne(LigneCommande ligne) throws CommandeException{
        if(ligne==null) {
            throw new CommandeException("Ligne de commande invalide !");
        }

        lignes.add(ligne);
    }

    public void supprimerLigne(LigneCommande ligne) throws CommandeException{
        if(ligne==null) {
            throw new CommandeException("Ligne de commande invalide !");
        }

        lignes.remove(ligne);
    }

    public float getMontantTotal() {
        float total=0.0f;

        for(LigneCommande ligne:lignes) {
            total += ligne.getMontantTotal();
        }

        return total;
    }

    @Override
    public String toString(){
        return "Commande{" +
                "numéro de commande = " + numCommande +
                ", employe = " + employe +
                ", date commande = " + dateCommande +
                ", lignes = " + lignes +
                ", total = " + getMontantTotal() +
                "}";
    }

    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(o==null || getClass() != o.getClass()) return false;

        Commande c=(Commande) o;

        return numCommande==c.numCommande;
    }

    public Commande clone() {
        Commande copy = new Commande();

        try {
            copy.setNumCommande(this.numCommande);
            copy.setEmploye(this.employe.clone());
            copy.setDateCommande(this.dateCommande);

            for (LigneCommande ligne : lignes) {
                copy.ajouterLigne(ligne.clone());
            }
        } catch (CommandeException e) {
            return new Commande();
        }

        return copy;
    }
}
