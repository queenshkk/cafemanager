package MVC.view.GUI;
import MVC.model.entity.Commande;
import MVC.model.entity.Produit;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
public class CommandeTableModel extends AbstractTableModel{
    private ArrayList<Commande> commandes;

    public CommandeTableModel(ArrayList<Commande> data){
        commandes=data;
    }

    @Override
    public Class getColumnClass(int c){
        if(c==0) return Integer.class;
        if(c==1) return String.class;
        if(c==2) return String.class;
        if(c==3) return String.class;
        if(c==4) return String.class;
        if(c==5) return Float.class;

        return null;
    }

    @Override
    public int getRowCount(){
        return commandes.size();
    }

    @Override
    public int getColumnCount(){
        return 6;
    }

    @Override
    public String getColumnName(int c) {
        if(c == 0) return "N°";
        if(c == 1) return "Employé";
        if(c == 2) return "Table";
        if(c == 3) return "Date";
        if(c == 4) return "Statut";
        if(c == 5) return "Total";

        return "";
    }

    @Override
    public Object getValueAt(int l, int c){
        Commande commande = commandes.get(l);
        if (c==0) return commande.getNumCommande();
        if (c==1) return commande.getEmploye();
        if (c==2) return commande.getTable();
        if (c==3) return commande.getDateCommande();
        if (c==4) return commande.getStatut();
        if (c==5) return commande.calculerTotal();

        return null;
    }

    @Override
    public void setValueAt(Object value, int l, int c){
    }

    @Override
    public boolean isCellEditable(int row, int column){
        return false;
    }

    public Commande getCommandeAt(int index){
        return commandes.get(index);
    }

}
