package MVC.model.entity;

public class Produit implements  Cloneable {
    private int codeProduit;
    private String intitule;
    private float prix;
    private int quantite;
    private String image;

    public Produit(){
        codeProduit=-1;
        intitule="";
        prix=0.0f;
        quantite=0;
        image="";
    }

    public Produit(String intitule, float prix, int quantite, String image) throws ProduitException{
        if(intitule.length() < 3){
            throw new ProduitException("Intitulé du produit invalide !");

        }

        if(prix < 0.0){
            throw new ProduitException("Prix du produit invalide !");
        }

        if(quantite < 0){
            throw new ProduitException("Quantité du produit invalide !");
        }

        this.codeProduit=-1;
        this.intitule=intitule;
        this.prix=prix;
        this.quantite=quantite;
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
        if(intitule.length() < 3){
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

    public int getQuantite(){
        return quantite;
    }

    public void setQuantite(int quantite) throws ProduitException{
        if(quantite < 0){
            throw new ProduitException("Quantité du produit invalide !");
        }

        this.quantite=quantite;
    }

    public String getImage(){
        return image;
    }

    public void setImage(String image){
        this.image=image;
    }

    @Override
    public String toString(){
        return intitule + " - " + prix + "€";
    }

    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(o==null || getClass() != o.getClass()) return false;

        Produit p=(Produit) o;

        if(this.codeProduit==-1 || p.codeProduit==-1) return false;

        return codeProduit==p.codeProduit;
    }

    @Override
    public Produit clone(){
        Produit copy=new Produit();

        copy.codeProduit=this.codeProduit;
        copy.intitule=this.intitule;
        copy.prix=this.prix;
        copy.quantite=this.quantite;
        copy.image=this.image;

        return copy;
    }
}
