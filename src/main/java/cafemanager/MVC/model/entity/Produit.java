package MVC.model.entity;

import java.io.Serializable;

public abstract class Produit implements  Cloneable, Serializable {
    private int codeProduit;
    private String intitule;
    private float prix;
    private String image;

    public Produit(){
        codeProduit=-1;
        intitule="";
        prix=0.0f;
        image="";
    }

    public Produit(String intitule, float prix, String image) throws ProduitException{
        if(intitule == null || intitule.length() < 3){
            throw new ProduitException("Intitulé du produit invalide !");
        }

        if(prix < 0.0){
            throw new ProduitException("Prix du produit invalide !");
        }

        this.codeProduit=-1;
        this.intitule=intitule;
        this.prix=prix;
        this.image=image;
    }

    public int getCodeProduit(){
        return codeProduit;
    }

    public void setCodeProduit(int codeProduit){
        this.codeProduit=codeProduit;
    }

    public String getIntitule(){
        return intitule;
    }

    public void setIntitule(String intitule) throws ProduitException{
        if(intitule == null || intitule.length() < 3){
            throw new ProduitException("Intitulé du produit invalide !");
        }

        this.intitule=intitule;
    }

    public float getPrix(){
        return prix;
    }

    public void setPrix(float prix) throws ProduitException{
        if(prix < 0.0){
            throw new ProduitException("Prix du produit invalide !");
        }

        this.prix=prix;
    }

    public String getImage(){
        return image;
    }

    public void setImage(String image){
        this.image=image;
    }

    @Override
    public String toString(){
        return "Produit{" +
                "code produit = " + codeProduit +
                "intitule= " + intitule +
                ", prix = " + prix +
                ", image = " + image +
                "}";
    }

    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(o==null || getClass() != o.getClass()) return false;

        Produit p=(Produit) o;

        return codeProduit==p.codeProduit;
    }

    @Override
    public abstract Produit clone();
}
