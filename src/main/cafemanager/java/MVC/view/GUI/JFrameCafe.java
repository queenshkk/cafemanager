package MVC.view.GUI;

import MVC.controller.Controller;
import MVC.controller.ControllerActions;
import MVC.model.entity.Commande;
import MVC.model.entity.Produit;
import MVC.view.ViewCommandes;
import MVC.view.ViewProduits;

import javax.swing.*;
import java.util.ArrayList;

public class JFrameCafe extends JFrame implements ViewProduits, ViewCommandes {
    private JPanel mainPanel;
    private JLabel carteCafeLabel;
    private JLabel commandeLabel;
    private JTable produitTable;
    private JTable commandeTable;

    private JButton addProduitButton;
    private JButton updateButton;
    private JButton deleteButton;

    private JButton addCommandeButton;
    private JButton updateCommandeButton;
    private JButton deleteCommandeButton;

    private JMenuItem menuItemAddProduit;
    private JMenuItem menuItemUpdateProduit;
    private JMenuItem menuItemDeleteProduit;

    private JMenuItem menuItemAddCommande;
    private JMenuItem menuItemUpdateCommande;
    private JMenuItem menuItemDeleteCommande;


    private ArrayList<Produit> produits;

    public JFrameCafe() {
        produits = new ArrayList<>();

        setTitle("CafeManager - Gestion du café");
        setSize(1000, 600);
        setContentPane(mainPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        produitTable.setModel(new ProduitTableModel(new ArrayList<>()));
        produitTable.setColumnModel(new ProduitTableColumnModel());

        commandeTable.setModel(new CommandeTableModel(new ArrayList<>()));
        commandeTable.setColumnModel(new CommandeTableColumnModel());

        addProduitButton.setActionCommand(ControllerActions.ADD);
        updateButton.setActionCommand(ControllerActions.UPDATE);
        deleteButton.setActionCommand(ControllerActions.DELETE);

        addCommandeButton.setActionCommand(ControllerActions.ADD_COMMANDE);
        updateCommandeButton.setActionCommand(ControllerActions.UPDATE_COMMANDE);
        deleteCommandeButton.setActionCommand(ControllerActions.DELETE_COMMANDE);

        JMenuBar menuBar = new JMenuBar();

        JMenu menuCarte = new JMenu("Carte");
        menuItemAddProduit = new JMenuItem("Ajouter produit");
        menuItemUpdateProduit = new JMenuItem("Modifier produit");
        menuItemDeleteProduit = new JMenuItem("Supprimer produit");

        menuItemAddProduit.setActionCommand(ControllerActions.ADD);
        menuItemUpdateProduit.setActionCommand(ControllerActions.UPDATE);
        menuItemDeleteProduit.setActionCommand(ControllerActions.DELETE);

        menuCarte.add(menuItemAddProduit);
        menuCarte.add(menuItemUpdateProduit);
        menuCarte.add(menuItemDeleteProduit);

        JMenu menuCommandes = new JMenu("Commandes");
        menuItemAddCommande = new JMenuItem("Nouvelle commande");
        menuItemUpdateCommande = new JMenuItem("Modifier commande");
        menuItemDeleteCommande = new JMenuItem("Supprimer commande");

        menuItemAddCommande.setActionCommand(ControllerActions.ADD_COMMANDE);
        menuItemUpdateCommande.setActionCommand(ControllerActions.UPDATE_COMMANDE);
        menuItemDeleteCommande.setActionCommand(ControllerActions.DELETE_COMMANDE);

        menuCommandes.add(menuItemAddCommande);
        menuCommandes.add(menuItemUpdateCommande);
        menuCommandes.add(menuItemDeleteCommande);

        JMenu menuApplication = new JMenu("Application");
        JMenuItem menuItemQuitter = new JMenuItem("Quitter");

        menuItemQuitter.addActionListener(e -> System.exit(0));

        menuApplication.add(menuItemQuitter);

        menuBar.add(menuCarte);
        menuBar.add(menuCommandes);
        menuBar.add(menuApplication);

        setJMenuBar(menuBar);
    }

    @Override
    public void setController(Controller c) {
        addProduitButton.addActionListener(c);
        updateButton.addActionListener(c);
        deleteButton.addActionListener(c);

        addCommandeButton.addActionListener(c);
        updateCommandeButton.addActionListener(c);
        deleteCommandeButton.addActionListener(c);

        menuItemAddProduit.addActionListener(c);
        menuItemUpdateProduit.addActionListener(c);
        menuItemDeleteProduit.addActionListener(c);

        menuItemAddCommande.addActionListener(c);
        menuItemUpdateCommande.addActionListener(c);
        menuItemDeleteCommande.addActionListener(c);

    }

    @Override
    public void run() {
        setVisible(true);
    }

    @Override
    public void displayProduits(ArrayList<Produit> produits) {
        produitTable.setModel(new ProduitTableModel(produits));
        produitTable.setColumnModel(new ProduitTableColumnModel());
    }

    @Override
    public Produit promptForNewProduit() {
        JDialogProduit dialog = new JDialogProduit(this, null);
        dialog.setVisible(true);

        Produit produit = dialog.getProduit();
        dialog.dispose();

        return produit;
    }

    @Override
    public Produit promptForUpdateProduit(Produit p) {
        JDialogProduit dialog = new JDialogProduit(this, p);
        dialog.setVisible(true);

        Produit produit = dialog.getProduit();
        dialog.dispose();

        return produit;
    }

    @Override
    public Integer promptForProduitId() {
        int index = produitTable.getSelectedRow();

        if(index == -1) {
            return null;
        }

        return ((ProduitTableModel) produitTable.getModel()).getProduitAt(index).getCodeProduit();
    }

    @Override
    public void displayCommandes(ArrayList<Commande> commandes) {
        commandeTable.setModel(new CommandeTableModel(commandes));
        commandeTable.setColumnModel(new CommandeTableColumnModel());
    }

    @Override
    public Commande promptForNewCommande() {
        JDialogCommande dialog = new JDialogCommande(this, null, produits);
        dialog.setVisible(true);

        Commande commande = dialog.getCommande();
        dialog.dispose();

        return commande;
    }

    @Override
    public Commande promptForUpdateCommande(Commande c) {
        JDialogCommande dialog = new JDialogCommande(this, c, produits);
        dialog.setVisible(true);

        Commande commande = dialog.getCommande();
        dialog.dispose();

        return commande;
    }

    @Override
    public Integer promptForCommandeId() {
        int index = commandeTable.getSelectedRow();

        if(index == -1) {
            return null;
        }

        return ((CommandeTableModel) commandeTable.getModel()).getCommandeAt(index).getNumCommande();
    }

    @Override
    public void setProduits(ArrayList<Produit> produits) {
        this.produits = produits;
    }

    @Override
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    @Override
    public void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

}
