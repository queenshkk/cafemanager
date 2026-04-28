package MVC.model.entity;

import java.time.LocalDate;
import java.util.ArrayList;

public class Commande {
    private int numCommande;
    private Employe employe;
    private TableCafe table;
    private LocalDate dateCommande;
    private ArrayList<LigneCommande> lignes;
    private String statut;

    public Commande(){
        numCommande=-1;
        employe=null;
        table=null;
        dateCommande=LocalDate.now();
        lignes=new ArrayList<>();
        statut="en attente";
    }

    public Commande(int numCommande, Employe employe, TableCafe table, LocalDate dateCommande, ArrayList<LigneCommande> lignes, String statut) throws CommandeException{
        if(employe==null) {
            throw new CommandeException("Employé invalide !");
        }
        if(table==null) {
            throw new CommandeException("Table invalide !");
        }
        if(dateCommande==null) {
            throw new CommandeException("Date invalide !");
        }
        if(lignes==null) {
            throw new CommandeException("Lignes de commande invalides !");
        }
        if(statut.length() < 3) {
            throw new CommandeException("Statut invalide !");
        }

        this.numCommande=numCommande;
        this.employe=employe;
        this.table=table;
        this.dateCommande=dateCommande;
        this.lignes=new ArrayList<>(lignes);
        this.statut=statut;
    }

    public int getNumCommande(){
        return numCommande;
    }

    public void setNumCommande(int numCommande){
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

    public TableCafe getTable(){
        return table;
    }

    public void setTable(TableCafe table) throws  CommandeException{
        if(table==null) {
            throw new CommandeException("Table invalide !");
        }

        this.table=table;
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

    public void setLignes(ArrayList<LigneCommande> lignes) throws CommandeException{
        if(lignes==null) {
            throw new CommandeException("Lignes de commande invalides !");
        }

        this.lignes=lignes;
    }

    public String getStatut(){
        return statut;
    }

    public void setStatut(String statut) throws CommandeException{
        if(statut.length() < 3) {
            throw new CommandeException("Statut invalide !");
        }
        this.statut=statut;
    }

    public void ajouterLigne(LigneCommande ligne) throws CommandeException{
        lignes.add(ligne);
    }

    public boolean supprimerLigne(int codeProduit){
        for(int i=0; i<lignes.size(); i++){
            Produit p=lignes.get(i).getProduit();

            if(p.getCodeProduit()==codeProduit){
                lignes.remove(i);
                return true;
            }
        }

        return false;
    }

    public float calculerTotal() {
        float total=0;

        for(LigneCommande ligne:lignes) {
            total += ligne.getMontantTotal();
        }

        return total;
    }

    @Override
    public String toString(){
        return "Commande{" +
                "numCommande = " + numCommande +
                ", employe = " + employe +
                ", table = " + table +
                ", date commande = " + dateCommande +
                ", lignes = " + lignes +
                ", statut = " + statut +
                ", total = " + calculerTotal() +
                "}";
    }

    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(o==null || getClass() != o.getClass()) return false;

        Commande c=(Commande) o;

        if(this.numCommande==-1 || c.numCommande==-1) return false;

        return numCommande==c.numCommande;
    }

    @Override
    public Commande clone(){
        Commande copy=new Commande();

        copy.numCommande=this.numCommande;
        copy.employe=this.employe;
        copy.table=this.table;
        copy.dateCommande=this.dateCommande;
        copy.lignes = new ArrayList<>(this.lignes);
        copy.statut=this.statut;

        return copy;
    }
}
