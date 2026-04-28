package MVC.model.entity;

public class Client extends Personne{
    private String telephone;

    public Client(){
        super();
        telephone="";

    }

    public Client(int id, String nom, String prenom, String telephone){
        super(id, nom, prenom);
        this.telephone=telephone;
    }

    public String getTelephone(){
        return telephone;
    }

    public void setTelephone(String telephone){
        this.telephone=telephone;
    }

    @Override
    public String toString(){
        return "Client{" +
                "id = " + getId() +
                ", nom = " + getNom() +
                ", prenom = " + getPrenom() +
                ", telephone = " + telephone +
                "}";
    }

    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(o==null || getClass() != o.getClass()) return false;

        return super.equals(o);
    }

    @Override
    public Client clone(){
        Client copy=new Client();

        copy.setId(this.getId());
        copy.setNom(this.getNom());
        copy.setPrenom(this.getPrenom());

        copy.telephone=this.telephone;

        return copy;
    }
}
