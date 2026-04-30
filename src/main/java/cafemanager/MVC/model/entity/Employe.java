package MVC.model.entity;

import java.io.Serializable;

public class Employe extends Personne{
    private int id;
    private String poste;

    public Employe(){
        super();
        id=-1;
        poste="";
    }

    public Employe(String nom, String prenom, int id, String poste){
        super(nom, prenom);
        this.id=id;
        this.poste=poste;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id=id;
    }

    public String getPoste(){
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    @Override
    public String toString(){
        return "Employe" +
                "nom = " +getNom() +
                ", prenom = " + getPrenom() +
                ", id = " + getId() +
                ", poste = " + getPoste() +
                "}";
    }

    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(o==null || getClass() != o.getClass()) return false;
        if(!super.equals(o)) return false;

        Employe e=(Employe) o;

        return id==e.id;
    }

    @Override
    public Employe clone() {
        Employe copy = new Employe();

        copy.setNom(this.getNom());
        copy.setPrenom(this.getPrenom());
        copy.setId(this.getId());
        copy.setPoste(this.getPoste());

        return copy;
    }
}
