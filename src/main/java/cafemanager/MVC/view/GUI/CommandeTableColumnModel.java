package MVC.view.GUI;

import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.TableColumn;

public class CommandeTableColumnModel extends DefaultTableColumnModel {
    public CommandeTableColumnModel() {
        super();

        int[] taillesColonnes = {50, 50, 50, 50};
        String[] nomsColonnes = {"Numéro de commande", "Employé", "Date de commande", "Total"};

        for (int i = 0; i < taillesColonnes.length; i++) {
            TableColumn colonne = new TableColumn(i, taillesColonnes[i]);
            colonne.setHeaderValue(nomsColonnes[i]);
            addColumn(colonne);
        }
    }
}
