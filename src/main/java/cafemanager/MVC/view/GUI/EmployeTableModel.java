package MVC.view.GUI;

import MVC.model.entity.Employe;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;

public class EmployeTableModel extends AbstractTableModel {
    private ArrayList<Employe> employes;

    public EmployeTableModel(ArrayList<Employe> data) {
        employes = data;
    }

    @Override
    public Class getColumnClass(int c) {
        if (c == 0) return Integer.class;
        if (c == 1) return String.class;
        if (c == 2) return String.class;
        if (c == 3) return String.class;

        return Object.class;
    }

    @Override
    public int getRowCount() {
        return employes.size();
    }

    @Override
    public int getColumnCount() {
        return 4;
    }

    @Override
    public Object getValueAt(int l, int c) {
        Employe employe = employes.get(l);

        if (c == 0) return employe.getId();
        if (c == 1) return employe.getNom();
        if (c == 2) return employe.getPrenom();
        if (c == 3) return employe.getPoste();

        return null;
    }

    @Override
    public void setValueAt(Object value, int l, int c) {
    }

    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }

    public Employe getEmployeAt(int index) {
        return employes.get(index);
    }
}
