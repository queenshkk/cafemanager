package MVC.view.GUI;

import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.TableColumn;

public class ProduitTableColumnModel extends DefaultTableColumnModel {
    public ProduitTableColumnModel(){
        super();
        int[] taillesColonnes={10, 100, 50, 50, 50};
        String[] nomColonnes={"Id", "Intitulé", "Prix", "Quantité", "Image"};

        for(int i=0; i<taillesColonnes.length; i++){
            TableColumn c=new TableColumn(i, taillesColonnes[i]);
            c.setHeaderValue(nomColonnes[i]);
            addColumn(c);
        }
    }
}
