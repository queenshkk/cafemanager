package MVC.model.entity;

public class LigneCommande implements Cloneable {
    private Produit produit;
    private int quantite;

    public LigneCommande() {
        produit=null;
        quantite=0;
    }

    public LigneCommande(Produit produit, int quantite) throws CommandeException {
        if(produit==null) {
            throw new CommandeException("Produit invalide !");
        }

        if(quantite<=0) {
            throw new CommandeException("Quantité invalide !");
        }

        this.produit=produit;
        this.quantite=quantite;
    }

    public Produit getProduit() {
        return produit;
    }

    public void setProduit(Produit produit) throws CommandeException{
        if(produit==null) {
            throw new CommandeException("Produit invalide !");
        }

        this.produit=produit;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) throws CommandeException {
        if (quantite<=0) {
            throw new CommandeException("Quantité invalide !");
        }

        this.quantite = quantite;
    }

    public float getMontantTotal(){
        return produit.getPrix()*quantite;
    }

    @Override
    public String toString() {
        return "LigneCommande{" +
                "produit = " + produit +
                ", quantite = " + quantite +
                ", montant total = " + getMontantTotal() +
                '}';
    }

    @Override
    public LigneCommande clone() {
        LigneCommande copy=new LigneCommande();

        copy.produit=this.produit;
        copy.quantite=this.quantite;

        return copy;
    }
}
