package MVC.model.entity;

public class Employe extends Personne {
    private String poste;

    public Employe(){
        super();
        poste="";
    }

    public Employe(int id, String nom, String prenom, String poste){
        super(id, nom, prenom);
        this.poste=poste;
    }

    public String getPoste(){
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    @Override
    public String toString(){
        return getNom() + " " + getPrenom() + " - " + getPoste();
    }

    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(o==null || getClass() != o.getClass()) return false;

        return super.equals(o);
    }

    @Override
    public Employe clone(){
        Employe copy=new Employe();

        copy.setId(this.getId());
        copy.setNom(this.getNom());
        copy.setPrenom(this.getPrenom());

        copy.poste=this.poste;

        return copy;
    }
}
