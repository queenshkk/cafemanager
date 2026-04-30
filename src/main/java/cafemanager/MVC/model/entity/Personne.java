package MVC.model.entity;

import java.io.Serializable;

public abstract class Personne implements Serializable {
    private String nom;
    private String prenom;

    public Personne(){
        nom="";
        prenom="";
    }

    public Personne(String nom, String prenom){
        this.nom=nom;
        this.prenom=prenom;
    }

    public String getNom(){
        return nom;
    }

    public void setNom(String nom){
        this.nom=nom;
    }

    public String getPrenom(){
        return prenom;
    }

    public void setPrenom(String prenom){
        this.prenom=prenom;
    }

    @Override
    public String toString(){
        return "Personne{" +
                "nom = " + nom +
                ", prenom = " + prenom +
                "}";
    }

    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(o==null || getClass() != o.getClass()) return false;

        Personne p=(Personne) o;

        return nom.equals(p.nom) && prenom.equals(p.prenom);
    }
}
