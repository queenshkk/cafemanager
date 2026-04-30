package MVC.model.entity;

import java.io.Serializable;
import java.time.LocalDate;

public class Patisserie extends Produit{
    private LocalDate dateFabrication;
    private String allergenes;

    public Patisserie(){
        super();
        dateFabrication=LocalDate.now();
        allergenes="";
    }

    public Patisserie(String intitule, float prix, String image, LocalDate dateFabrication, String allergenes) throws ProduitException{
        super(intitule, prix, image);
        this.dateFabrication=dateFabrication;
        this.allergenes=allergenes;
    }

    public LocalDate getDateFabrication(){
        return dateFabrication;
    }

    public void setDateFabrication(LocalDate dateFabrication){
        this.dateFabrication=dateFabrication;
    }

    public String getAllergenes(){
        return allergenes;
    }

    public void setAllergenes(String allergenes){
        this.allergenes=allergenes;
    }

    @Override
    public String toString(){
        return super.toString() +
                "Patisserie{" +
                "date de fabrication = " + dateFabrication +
                ", allergenes = " + allergenes +
                "}";
    }

    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(o==null || getClass()!=o.getClass()) return false;
        if(!super.equals(o)) return false;

        Patisserie p=(Patisserie) o;

        return dateFabrication.equals(p.dateFabrication)
                && allergenes.equals(p.allergenes);
    }

    @Override
    public Patisserie clone() {
        Patisserie copy = new Patisserie();

        copy.setCodeProduit(this.getCodeProduit());

        try {
            copy.setIntitule(this.getIntitule());
            copy.setPrix(this.getPrix());
        } catch (ProduitException e) {
            return new Patisserie();
        }

        copy.setImage(this.getImage());
        copy.dateFabrication = this.dateFabrication;
        copy.allergenes = this.allergenes;

        return copy;
    }
}
