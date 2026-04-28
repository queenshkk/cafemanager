package MVC.model.entity;

public class TableCafe {
    private int numTable;
    private int nbPlaces;
    private boolean occupe;

    public TableCafe(){
        numTable=-1;
        nbPlaces=0;
        occupe=false;
    }

    public TableCafe(int numTable, int nbPlaces, boolean occupe) throws TableException{
        if(numTable<=0){
            throw new TableException("Numéro de table invalide !");
        }

        if(nbPlaces<=0){
            throw new TableException("Nombre de places invalide !");
        }

        this.numTable=numTable;
        this.nbPlaces=nbPlaces;
        this.occupe=occupe;
    }

    public int getNumTable(){
        return numTable;
    }

    public void setNumTable(int numTable) throws  TableException{
        if(numTable<=0){
            throw new TableException("Numéro de table invalide !");
        }

        this.numTable=numTable;
    }

    public int getNbPlaces(){
        return nbPlaces;
    }

    public void setNbPlaces(int nbPlaces) throws TableException{
        if(nbPlaces<=0){
            throw new TableException("Nombre de places invalide !");
        }

        this.nbPlaces=nbPlaces;
    }

    public boolean isOccupe(){
        return occupe;
    }

    public void setOccupe(boolean occupe){
        this.occupe=occupe;
    }

    public void occuper(){
        occupe=true;
    }

    public void liberer(){
        occupe=false;
    }

    @Override
    public String toString(){
        return "Table " + numTable + " (" + nbPlaces + " places)";
    }

    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(o==null || getClass() != o.getClass()) return false;

        TableCafe t=(TableCafe) o;
        if(this.numTable==-1 || t.numTable==-1) return false;

        return numTable==t.numTable;
    }

    @Override
    public TableCafe clone() {
        TableCafe copy = new TableCafe();

        copy.numTable=this.numTable;
        copy.nbPlaces=this.nbPlaces;
        copy.occupe=this.occupe;

        return copy;
    }
}