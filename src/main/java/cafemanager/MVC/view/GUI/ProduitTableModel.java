package MVC.view.GUI;

import MVC.model.entity.Boisson;
import MVC.model.entity.Patisserie;
import MVC.model.entity.Produit;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;

public class ProduitTableModel extends AbstractTableModel {
    private ArrayList<Produit> produits;

    public ProduitTableModel(ArrayList<Produit> data){
        produits=data;
    }

    @Override
    public Class getColumnClass(int c){
        if(c==0) return Integer.class;
        if(c==1) return String.class;
        if(c==2) return Float.class;
        if(c==3) return String.class;

        return null;
    }

    @Override
    public int getRowCount(){
        return produits.size();
    }

    @Override
    public int getColumnCount(){
        return 5;
    }

    @Override
    public Object getValueAt(int l, int c){
        Produit produit = produits.get(l);

        if (c==0) return produit.getCodeProduit();
        if (c==1) return produit.getIntitule();
        if (c==2) return produit.getPrix();
        if (c==3) {
            if (produit instanceof Boisson) return "Boisson";
            if (produit instanceof Patisserie) return "Patisserie";
            return "Produit";
        }

        return null;
    }

    @Override
    public void setValueAt(Object value, int l, int c){
    }

    @Override
    public boolean isCellEditable(int row, int column){
        return false;
    }

    public Produit getProduitAt(int index){
        return produits.get(index);
    }

}
