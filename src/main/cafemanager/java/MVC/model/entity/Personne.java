package MVC.model.entity;

public abstract class Personne implements Cloneable{
    private int id;
    private String nom;
    private String prenom;

    public Personne(){
        id=-1;
        nom="";
        prenom="";
    }

    public Personne(int id, String nom, String prenom){
        this.id=id;
        this.nom=nom;
        this.prenom=prenom;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id=id;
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
                "id = " + id +
                ", nom = " + nom +
                ", prenom = " + prenom +
                "}";
    }

    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(o==null || getClass() != o.getClass()) return false;

        Personne p=(Personne) o;

        if(this.id==-1 || p.id==-1) return false;

        return id==p.getId();
    }

    @Override
    public abstract Personne clone();
}
