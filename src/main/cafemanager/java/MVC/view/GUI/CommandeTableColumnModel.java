package MVC.view.GUI;

import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.TableColumn;
public class CommandeTableColumnModel  extends DefaultTableColumnModel{
    public CommandeTableColumnModel(){
        super();
        int[] taillesColonnes={10, 150, 100, 100, 80};
        String[] nomColonnes={"N°", "Employé", "Table", "Date", "Statut", "Total"};

        for(int i=0; i<taillesColonnes.length; i++){
            TableColumn c=new TableColumn(i, taillesColonnes[i]);
            c.setHeaderValue(nomColonnes[i]);
            addColumn(c);
        }
    }
}
