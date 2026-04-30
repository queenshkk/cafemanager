package MVC.view.GUI;

import MVC.model.entity.Commande;

import javax.swing.table.AbstractTableModel;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class CommandeTableModel extends AbstractTableModel {
    private ArrayList<Commande> commandes;
    private DateTimeFormatter formatter;

    public CommandeTableModel(ArrayList<Commande> data) {
        commandes = data;
        formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    }

    public CommandeTableModel(ArrayList<Commande> data, DateTimeFormatter formatter) {
        commandes = data;
        this.formatter = formatter;
    }

    @Override
    public Class getColumnClass(int c) {
        if (c == 0) return Integer.class;
        if (c == 1) return String.class;
        if (c == 2) return String.class;
        if (c == 3) return Float.class;

        return null;
    }

    @Override
    public int getRowCount() {
        return commandes.size();
    }

    @Override
    public int getColumnCount() {
        return 4;
    }

    @Override
    public Object getValueAt(int l, int c) {
        Commande commande = commandes.get(l);

        if (c == 0) return commande.getNumCommande();
        if (c == 1) return commande.getEmploye().getNom();
        if (c == 2) return commande.getDateCommande().format(formatter);
        if (c == 3) return commande.getMontantTotal();

        return null;
    }

    @Override
    public void setValueAt(Object value, int l, int c) {
    }

    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }

    public Commande getCommandeAt(int index) {
        return commandes.get(index);
    }
}
