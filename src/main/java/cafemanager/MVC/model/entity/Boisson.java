package MVC.model.entity;

import java.io.Serializable;

public class Boisson extends Produit {
    private String taille;
    private boolean chaud;

    public Boisson(){
        super();
        taille="";
        chaud=true;
    }

    public Boisson(String intitule, float prix, String image, String taille, boolean chaud) throws ProduitException{
        super(intitule, prix, image);
        this.taille=taille;
        this.chaud=chaud;
    }

    public String getTaille(){
        return taille;
    }

    public void setTaille(String taille){
        this.taille=taille;
    }

    public boolean isChaud(){
        return chaud;
    }

    public void setChaud(boolean chaud){
        this.chaud=chaud;
    }

    @Override
    public String toString(){
        return getIntitule() + " - " + getPrix() + "€";
    }

    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(o==null || getClass()!=o.getClass()) return false;

        if(!super.equals(o)) return false;

        Boisson b=(Boisson) o;

        return chaud==b.chaud && taille.equals(b.taille);
    }

    @Override
    public Boisson clone() {
        Boisson copy = new Boisson();

        copy.setCodeProduit(this.getCodeProduit());

        try {
            copy.setIntitule(this.getIntitule());
            copy.setPrix(this.getPrix());
        } catch (ProduitException e) {
            copy = new Boisson();
        }

        copy.setImage(this.getImage());
        copy.taille=this.taille;
        copy.chaud=this.chaud;

        return copy;
    }
}
