package MVC.view.GUI;

import MVC.model.entity.LigneCommande;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;

public class LigneCommandeTableModel extends AbstractTableModel {
    private ArrayList<LigneCommande> lignes;

    public LigneCommandeTableModel(ArrayList<LigneCommande> data){
        lignes=data;
    }

    @Override
    public Class getColumnClass(int c){
        if(c==0) return String.class;
        if(c==1) return Float.class;
        if(c==2) return Integer.class;
        if(c==3) return Float.class;

        return null;
    }

    @Override
    public int getRowCount(){
        return lignes.size();
    }

    @Override
    public int getColumnCount(){
        return 4;
    }

    @Override
    public Object getValueAt(int l, int c){
        LigneCommande ligne = lignes.get(l);

        if (c == 0) return ligne.getProduit().getIntitule();
        if (c == 1) return ligne.getProduit().getPrix();
        if (c == 2) return ligne.getQuantite();
        if (c == 3) return ligne.getMontantTotal();

        return null;
    }

    @Override
    public void setValueAt(Object value, int l, int c){
    }

    @Override
    public boolean isCellEditable(int row, int column){
        return false;
    }

    public LigneCommande getLigneAt(int index){
        return lignes.get(index);
    }
}
