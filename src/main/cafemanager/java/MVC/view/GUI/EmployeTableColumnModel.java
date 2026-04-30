package MVC.view.GUI;

import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.TableColumn;

public class EmployeTableModelColumn extends DefaultTableColumnModel {
    public EmployeTableColumnModel() {
        super();

        int[] taillesColonnes = {50, 150, 150, 150};
        String[] nomsColonnes = {"Id", "Nom", "Prénom", "Poste"};

        for (int i = 0; i < taillesColonnes.length; i++) {
            TableColumn colonne = new TableColumn(i, taillesColonnes[i]);
            colonne.setHeaderValue(nomsColonnes[i]);
            addColumn(colonne);
        }
    }
}
