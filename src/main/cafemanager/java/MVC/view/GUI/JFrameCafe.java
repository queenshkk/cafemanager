package MVC.view.GUI;

import MVC.model.entity.Produit;
import MVC.view.ViewCommandes;
import MVC.view.ViewProduits;

import javax.swing.*;
import java.util.ArrayList;

public class JFrameCafe extends JFrame implements ViewProduits, ViewCommandes {

    private JTable produitTable;
    private JButton addProduitButton;
    private JButton updateProduitButton;
    private JButton deleteProduitButton;
    private JButton addCommandeButton;
    private JButton updateCommandeButton;
    private JButton deleteCommandeButton;
    private JPanel mainPanel;
    private JPanel panelProduit;

    private JMenuItem menuItemAddProduit;
    private JMenuItem menuItemUpdateProduit;
    private JMenuItem menuItemDeleteProduit;

    private JMenuItem menuItemAddCommande;
    private JMenuItem menuItemUpdateCommande;
    private JMenuItem menuItemDeleteCommande;

    private ArrayList<Produit> produits;

    public JFrameCafe() {
        setTitle("CafeManager - Gestion du café");
        setSize(1000, 600);
        setDefaultCloseOperation(JDialog.EXIT_ON_CLOSE);

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Carte du café", createProduitsPanel());
        tabbedPane.addTab("Commandes", createCommandesPanel());

        setJMenuBar(createMenuBar());
        setContentPane(tabbedPane);
    }


}
