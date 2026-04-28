package MVC.view.GUI;

import MVC.controller.Controller;
import MVC.controller.ControllerActions;
import MVC.model.entity.Produit;
import MVC.view.ViewCommandes;
import MVC.model.entity.Commande;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class JFrameCommandes extends JFrame implements ViewCommandes {
    private Controller controller;
    private JPanel mainPanel;
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JTable table;
    private JMenuItem menuItemAddCommande;
    private JMenuItem menuItemDeleteCommande;
    private JMenuItem menuItemUpdateCommande;
    private ArrayList<Produit> produits=new ArrayList<>();

    public JFrameCommandes() {
        setTitle("Gestion des commandes");
        setContentPane(mainPanel);
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Commandes");
        menuItemAddCommande = new JMenuItem(ControllerActions.ADD_COMMANDE);
        menu.add(menuItemAddCommande);

        menuItemUpdateCommande = new JMenuItem(ControllerActions.UPDATE_COMMANDE);
        menu.add(menuItemUpdateCommande);

        menuItemDeleteCommande = new JMenuItem(ControllerActions.DELETE_COMMANDE);
        menu.add(menuItemDeleteCommande);

        menu.addSeparator();

        JMenuItem menuItemQuit = new JMenuItem("Quitter");
        menuItemQuit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        menu.add(menuItemQuit);

        menuBar.add(menu);
        setJMenuBar(menuBar);

        addButton.setText(ControllerActions.ADD_COMMANDE);
        deleteButton.setText(ControllerActions.DELETE_COMMANDE);
        updateButton.setText(ControllerActions.UPDATE_COMMANDE);

        table.setModel(new CommandeTableModel(new ArrayList<>()));
        table.setColumnModel(new CommandeTableColumnModel());
    }

    @Override
    public void displayCommandes(ArrayList<Commande> commandes) {
        table.setModel(new CommandeTableModel(commandes));
        table.setColumnModel(new CommandeTableColumnModel());
    }

    @Override
    public Commande promptForNewCommande() {
        JDialogCommande dialog=new JDialogCommande(this, null, produits);
        dialog.setVisible(true);
        Commande commande=dialog.getCommande();
        dialog.dispose();
        return commande;
    }

    @Override
    public Commande promptForUpdateCommande(Commande c) {
        JDialogCommande dialog=new JDialogCommande(this, c, produits);
        dialog.setVisible(true);
        Commande commande=dialog.getCommande();
        dialog.dispose();
        return commande;
    }

    @Override
    public Integer promptForCommandeId() {
        int index=table.getSelectedRow();
        if(index==-1) return null;
        return ((CommandeTableModel) (table.getModel())).getCommandeAt(index).getNumCommande();
    }

    @Override
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    @Override
    public void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur", JOptionPane.ERROR_MESSAGE);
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
        menuItemAddCommande.addActionListener(c);
        menuItemDeleteCommande.addActionListener(c);
        menuItemUpdateCommande.addActionListener(c);
    }

    public static void main(String[] args){
        JFrameCommandes fenetre= new JFrameCommandes();
        Commande a=fenetre.promptForNewCommande();
        System.out.println("commande = " + a);
        fenetre.showMessage("Nouvelle commande effectuée !");
        Commande b=fenetre.promptForUpdateCommande(a);
        System.out.println("commande = " + b);
    }

    @Override
    public void setProduits(ArrayList<Produit> produits) {
        this.produits = produits;
    }
}