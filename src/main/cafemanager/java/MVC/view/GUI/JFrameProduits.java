package MVC.view.GUI;

import MVC.controller.Controller;
import MVC.controller.ControllerActions;
import MVC.model.entity.Produit;
import MVC.view.ViewProduits;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class JFrameProduits extends JFrame implements ViewProduits {
    private JPanel mainPanel;
    private JTable table;
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JMenuItem menuItemAddProduit;
    private JMenuItem menuItemDeleteProduit;
    private JMenuItem menuItemUpdateProduit;

    public JFrameProduits(){
        super("Gestion des produits");
        setContentPane(mainPanel);
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar=new JMenuBar();
        JMenu menu=new JMenu("Produits");
        menuItemAddProduit=new JMenuItem(ControllerActions.ADD);
        menu.add(menuItemAddProduit);

        menuItemUpdateProduit=new JMenuItem(ControllerActions.UPDATE);
        menu.add(menuItemUpdateProduit);

        menuItemDeleteProduit=new JMenuItem(ControllerActions.DELETE);
        menu.add(menuItemDeleteProduit);

        menu.addSeparator();

        JMenuItem menuItemQuit=new JMenuItem("Quitter");
        menuItemQuit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        menu.add(menuItemQuit);

        menuBar.add(menu);
        setJMenuBar(menuBar);

        addButton.setText(ControllerActions.ADD);
        deleteButton.setText(ControllerActions.DELETE);
        updateButton.setText(ControllerActions.UPDATE);

        table.setModel(new ProduitTableModel(new ArrayList<>()));
        table.setColumnModel(new ProduitTableColumnModel());
    }

    @Override
    public Produit promptForNewProduit(){
        JDialogProduit dialog=new JDialogProduit(this, null);
        dialog.setVisible(true);
        Produit produit=dialog.getProduit();
        dialog.dispose();
        return produit;
    }

    @Override
    public Produit promptForUpdateProduit(Produit p){
        JDialogProduit dialog=new JDialogProduit(this, p);
        dialog.setVisible(true);
        Produit produit=dialog.getProduit();
        dialog.dispose();
        return produit;
    }

    @Override
    public Integer promptForProduitId(){
        int index=table.getSelectedRow();
        if(index==-1) return null;
        return ((ProduitTableModel) (table.getModel())).getProduitAt(index).getCodeProduit();
    }

    @Override
    public void showMessage(String message){
        JOptionPane.showMessageDialog(this, message, "Pour votre information...", JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public void showErrorMessage(String message){
        JOptionPane.showMessageDialog(this, message, "Pour votre information...", JOptionPane.ERROR_MESSAGE);
    }

    @Override
    public void displayProduits(ArrayList<Produit> produits){
        table.setModel(new ProduitTableModel(produits));
        table.setColumnModel(new ProduitTableColumnModel());
    }

    @Override
    public void run(){
        setVisible(true);
    }

    @Override
    public void setController(Controller c){
        addButton.addActionListener(c);
        deleteButton.addActionListener(c);
        updateButton.addActionListener(c);
        menuItemAddProduit.addActionListener(c);
        menuItemDeleteProduit.addActionListener(c);
        menuItemUpdateProduit.addActionListener(c);
    }

    public static void main(String[] args){
        JFrameProduits fenetre= new JFrameProduits();
        Produit a=fenetre.promptForNewProduit();
        System.out.println("produit = " + a);
        fenetre.showMessage("Nouveau produit effectué !");
        Produit b=fenetre.promptForUpdateProduit(a);
        System.out.println("produit = " + b);
    }
}
