package MVC.view.GUI;

import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.TableColumn;

public class LigneCommandeTableColumnModel extends DefaultTableColumnModel {
    public LigneCommandeTableColumnModel() {

        super();

        int[] taillesColonnes = {50, 20, 50, 50};
        String[] nomsColonnes = {"Produit", "Prix", "Quantité", "Prix"};

        for (int i = 0; i < taillesColonnes.length; i++) {
            TableColumn colonne = new TableColumn(i, taillesColonnes[i]);
            colonne.setHeaderValue(nomsColonnes[i]);
            addColumn(colonne);
        }
    }
}
