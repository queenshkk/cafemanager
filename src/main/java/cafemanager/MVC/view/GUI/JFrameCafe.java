package MVC.view.GUI;

import MVC.controller.Controller;
import MVC.controller.ControllerActions;
import MVC.model.entity.*;
import MVC.view.ViewCafe;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class JFrameCafe extends JFrame implements ViewCafe {
    private JPanel mainPanel;
    private JPanel commandeCourantePanel;
    private JPanel produitPanel;
    private JComboBox produitComboBox;
    private JLabel produitLabel;
    private JLabel quantiteLabel;
    private JSpinner quantiteSpinner;
    private JTable commandeCouranteTable;
    private JLabel totalLabel;
    private JTextField totalCommandeTextField;
    private JTable produitTable;
    private JButton addProduitButton;
    private JButton updateProduitButton;
    private JButton deleteProduitButton;
    private JButton ajouterProduitButton;
    private JTable employeTable;
    private JButton newCommandeButton;
    private JButton validerCommandeButton;
    private JButton supprimerLigneButton;
    private JPanel employePanel;
    private JTabbedPane TabbedPane;
    private JLabel listeProduitLabel;
    private JScrollPane produitScrollPane;
    private JLabel newCommandeLabel;
    private JLabel ligneCommandeLabel;
    private JTable commandeTable2;
    private JLabel commandeEnregistreeLabel;
    private JLabel imageLabel;

    private JMenuItem menuItemAddProduit;
    private JMenuItem menuItemUpdateProduit;
    private JMenuItem menuItemDeleteProduit;
    private JMenuItem menuItemAddCommande;
    private JMenuItem menuItemDeleteCommande;

    private Controller controller;
    private ArrayList<LigneCommande> lignesCommandeCourante = new ArrayList<>();

    private DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private ArrayList<Commande> commandesAffichees = new ArrayList<>();
    private JMenuItem menuItemFormatDateISO;
    private JMenuItem menuItemFormatDateFR;

    public JFrameCafe(){
        super("Gestion de café");
        setContentPane(mainPanel);
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JMenuBar menuBar = new JMenuBar();

        JMenu menuProduits = new JMenu("Produits");
        menuItemAddProduit = new JMenuItem(ControllerActions.ADD_PRODUIT);
        menuItemUpdateProduit = new JMenuItem(ControllerActions.UPDATE_PRODUIT);
        menuItemDeleteProduit = new JMenuItem(ControllerActions.DELETE_PRODUIT);

        menuProduits.add(menuItemAddProduit);
        menuProduits.add(menuItemUpdateProduit);
        menuProduits.add(menuItemDeleteProduit);

        JMenu menuCommandes = new JMenu("Commandes");
        menuItemAddCommande = new JMenuItem(ControllerActions.ADD_COMMANDE);
        menuItemDeleteCommande = new JMenuItem(ControllerActions.DELETE_COMMANDE);

        menuCommandes.add(menuItemAddCommande);
        menuCommandes.add(menuItemDeleteCommande);

        JMenu menuApplication = new JMenu("Application");
        JMenuItem menuItemQuit = new JMenuItem("Quitter");

        menuItemQuit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        menuApplication.add(menuItemQuit);

        JMenu menuParametres = new JMenu("Paramètres");

        menuItemFormatDateISO = new JMenuItem("Date : yyyy-MM-dd");
        menuItemFormatDateFR = new JMenuItem("Date : dd/MM/yyyy");

        menuParametres.add(menuItemFormatDateISO);
        menuParametres.add(menuItemFormatDateFR);

        menuBar.add(menuProduits);
        menuBar.add(menuCommandes);
        menuBar.add(menuApplication);
        menuBar.add(menuParametres);

        setJMenuBar(menuBar);

        addProduitButton.setText(ControllerActions.ADD_PRODUIT);
        updateProduitButton.setText(ControllerActions.UPDATE_PRODUIT);
        deleteProduitButton.setText(ControllerActions.DELETE_PRODUIT);

        //newCommandeButton.setText(ControllerActions.ADD_COMMANDE);
        //supprimerCommandeButton.setText(ControllerActions.DELETE_COMMANDE);


        produitTable.setModel(new ProduitTableModel(new ArrayList<>()));
        produitTable.setColumnModel(new ProduitTableColumnModel());
        commandeCouranteTable.setModel(new LigneCommandeTableModel(new ArrayList<>()));
        commandeCouranteTable.setColumnModel(new LigneCommandeTableColumnModel());
        commandeTable2.setModel(new CommandeTableModel(new ArrayList<>()));
        commandeTable2.setColumnModel(new CommandeTableColumnModel());

        ArrayList<Employe> employes = new ArrayList<>();
        employes.add(new Employe("Nguyen", "Quynh", 1, "Manager"));
        employes.add(new Employe("Bekada", "Mohammed", 2, "Serveur"));
        employes.add(new Employe("Pirellie", "Bazlen", 3, "Serveuse"));

        employeTable.setModel(new EmployeTableModel(employes));
        employeTable.setColumnModel(new EmployeTableColumnModel());
        quantiteSpinner.setModel(new SpinnerNumberModel(1, 1, 100, 1));

        totalCommandeTextField.setEditable(false);

        ImageIcon icon = new ImageIcon("images/cafe.jpg");
        Image image = icon.getImage();
        Image imageRedimensionnee = image.getScaledInstance(150, 120, Image.SCALE_SMOOTH);

        imageLabel.setIcon(new ImageIcon(imageRedimensionnee));
        imageLabel.setText("");

        ajouterProduitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ajouterLigneCommande();
            }
        });

        newCommandeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                nouvelleCommande();
            }
        });

        supprimerLigneButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                supprimerLigneCommande();
            }
        });

        validerCommandeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showMessage("Validation de commande pas encore terminée.");
            }
        });

        menuItemFormatDateISO.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                displayCommandes(commandesAffichees);
                showMessage("Format de date changé : yyyy-MM-dd");
            }
        });

        menuItemFormatDateFR.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                displayCommandes(commandesAffichees);
                showMessage("Format de date changé : dd/MM/yyyy");
            }
        });
    }

    @Override
    public Produit promptForNewProduit() {
        JDialogProduit dialog = new JDialogProduit(this,null);
        dialog.setVisible(true);
        Produit produit = dialog.getProduit();
        dialog.dispose();
        return produit;
    }

    @Override
    public Produit promptForUpdateProduit(Produit p) {
        JDialogProduit dialog = new JDialogProduit(this,p);
        dialog.setVisible(true);
        Produit produit = dialog.getProduit();
        dialog.dispose();
        return produit;
    }

    @Override
    public Integer promptForProduitId() {
        int index = produitTable.getSelectedRow();
        if (index == -1) return null;
        return ((ProduitTableModel)(produitTable.getModel())).getProduitAt(index).getCodeProduit();
    }

    @Override
    public Commande promptForNewCommande() {
        showMessage("JDialogCommande pas encore créé.");
        return null;
    }

    @Override
    public Integer promptForCommandeId() {
        return null;
    }

    @Override
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Pour votre information...", JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Pour votre information...", JOptionPane.ERROR_MESSAGE);
    }

    @Override
    public void displayProduits(ArrayList<Produit> produits) {
        produitTable.setModel(new ProduitTableModel(produits));
        produitTable.setColumnModel(new ProduitTableColumnModel());

        produitComboBox.removeAllItems();

        for (Produit p : produits) {
            produitComboBox.addItem(p);
        }
    }

    @Override
    public void displayCommandes(ArrayList<Commande> commandes) {
        commandesAffichees= commandes;

        commandeTable2.setModel(new CommandeTableModel(commandes, dateFormatter));
        commandeTable2.setColumnModel(new CommandeTableColumnModel());
    }

    @Override
    public void run() {
        setVisible(true);
    }
    @Override
    public void setController(Controller controller) {
        addProduitButton.addActionListener(controller);
        updateProduitButton.addActionListener(controller);
        deleteProduitButton.addActionListener(controller);


        menuItemAddProduit.addActionListener(controller);
        menuItemUpdateProduit.addActionListener(controller);
        menuItemDeleteProduit.addActionListener(controller);

    }
    private void ajouterLigneCommande() {
        Produit produit = (Produit) produitComboBox.getSelectedItem();

        if (produit == null) {
            showErrorMessage("Vous devez sélectionner un produit.");
            return;
        }

        int quantite = (Integer) quantiteSpinner.getValue();

        try {
            LigneCommande ligne = new LigneCommande(produit, quantite);
            lignesCommandeCourante.add(ligne);
            rafraichirCommandeCourante();
        } catch (CommandeException e) {
            showErrorMessage(e.getMessage());
        }
    }

    private void supprimerLigneCommande() {
        int index = commandeCouranteTable.getSelectedRow();

        if (index == -1) {
            showErrorMessage("Vous devez sélectionner une ligne.");
            return;
        }

        lignesCommandeCourante.remove(index);
        rafraichirCommandeCourante();
    }

    private void nouvelleCommande() {
        lignesCommandeCourante.clear();
        rafraichirCommandeCourante();
    }

    private void rafraichirCommandeCourante() {
        commandeCouranteTable.setModel(new LigneCommandeTableModel(lignesCommandeCourante));
        commandeCouranteTable.setColumnModel(new LigneCommandeTableColumnModel());

        float total = 0.0f;

        for (LigneCommande ligne : lignesCommandeCourante) {
            total += ligne.getMontantTotal();
        }

        totalCommandeTextField.setText(String.valueOf(total));
    }
    public static void main(String[] args) {
        JFrameCafe fenetre=new JFrameCafe();
        fenetre.setVisible(true);
    }
}
