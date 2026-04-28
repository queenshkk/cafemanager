package MVC.view.GUI;

import MVC.model.entity.*;

import javax.swing.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class JDialogCommande extends JDialog {
    private JPanel mainPanel;
    private JButton addButton;
    private JButton annulerButton;
    private JComboBox<Employe> employeComboBox;
    private JComboBox<TableCafe> tableComboBox;
    private JComboBox<String> statutComboBox;
    private JComboBox<Produit> produitComboBox;
    private JLabel quantiteDemandeLabel;
    private JSpinner quantiteDemandeSpinner;
    private JPanel commandePanel1;
    private JPanel commandePanel2;

    private JLabel employeLabel;
    private JLabel tableLabel;
    private JLabel statutLabel;
    private JLabel produitLabel;

    private Commande commande;

    public JDialogCommande(JFrameCommandes parent, Commande c, ArrayList<Produit> produits) {
        super(parent, "Nouvelle commande...", true);
        setSize(650, 300);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setContentPane(mainPanel);
        setModal(true);

        statutComboBox.addItem("en attente");
        statutComboBox.addItem("servie");
        statutComboBox.addItem("payée");
        statutComboBox.addItem("annulée");

        if(produits!=null){
            for (Produit p : produits) {
                produitComboBox.addItem(p);
            }
        }


        employeComboBox.addItem(new Employe(1, "Dupont", "Jean", "Serveur"));
        employeComboBox.addItem(new Employe(2, "Martin", "Paul", "Caissier"));

        try{
            tableComboBox.addItem(new TableCafe(1, 2, false));
            tableComboBox.addItem(new TableCafe(2, 4, false));
            tableComboBox.addItem(new TableCafe(3, 6, false));
        }catch(TableException ex){
            JOptionPane.showMessageDialog(getParent(), ex.getMessage(), "Erreur table", JOptionPane.ERROR_MESSAGE);
        }

        if(c!=null){
            setTitle("Modifier commande...");
            addButton.setText("Modifier");

            for (int i = 0; i < employeComboBox.getItemCount(); i++) {
                Employe e = employeComboBox.getItemAt(i);

                if (e.equals(c.getEmploye())) {
                    employeComboBox.setSelectedIndex(i);
                    break;
                }
            }

            for (int i = 0; i < tableComboBox.getItemCount(); i++) {
                TableCafe t = tableComboBox.getItemAt(i);

                if (t.equals(c.getTable())) {
                    tableComboBox.setSelectedIndex(i);
                    break;
                }
            }

            statutComboBox.setSelectedItem(c.getStatut());
            ArrayList<LigneCommande> lignes = c.getLignes();

            if (!lignes.isEmpty()) {
                LigneCommande ligne = lignes.get(0);

                if (ligne.getProduit() != null) {
                    for (int i = 0; i < produitComboBox.getItemCount(); i++) {
                        Produit p = produitComboBox.getItemAt(i);

                        if (p.equals(ligne.getProduit())) {
                            produitComboBox.setSelectedIndex(i);
                            break;
                        }
                    }
                }

                quantiteDemandeSpinner.setValue(ligne.getQuantite());
            }

        }

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed (ActionEvent e){
                try {
                    Employe employe = (Employe) employeComboBox.getSelectedItem();
                    TableCafe table = (TableCafe) tableComboBox.getSelectedItem();
                    String statut = (String) statutComboBox.getSelectedItem();
                    Produit produit = (Produit) produitComboBox.getSelectedItem();
                    int quantiteDemandee = (Integer) quantiteDemandeSpinner.getValue();

                    if (employe == null) {
                        throw new CommandeException("Employé invalide !");
                    }

                    if (table == null) {
                        throw new CommandeException("Table invalide !");
                    }

                    if (produit == null) {
                        throw new CommandeException("Produit invalide !");
                    }
                    LigneCommande ligne = new LigneCommande(produit, quantiteDemandee);

                    ArrayList<LigneCommande> lignes = new ArrayList<>();
                    lignes.add(ligne);

                    int numCommande = -1;
                    if(c != null) {
                        numCommande = c.getNumCommande();
                    }
                    commande = new Commande(numCommande, employe, table, LocalDate.now(), lignes, statut);

                    setVisible(false);
                } catch (CommandeException ex) {
                    JOptionPane.showMessageDialog(getParent(), ex.getMessage(), "Erreur !", JOptionPane.ERROR_MESSAGE);
                }

            }

        });

        annulerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                commande = null;
                setVisible(false);
            }

        });
    }

    public static void main(String[] args) {
        try{
            ArrayList<Produit> produits = new ArrayList<>();

            Produit p1 = new Produit("Espresso", 2.5f, 20, "espresso.jpg");
            p1.setCodeProduit(1);

            Produit p2 = new Produit("Latte", 3.5f, 15, "latte.jpg");
            p2.setCodeProduit(2);

            produits.add(p1);
            produits.add(p2);

            JDialogCommande dialog = new JDialogCommande(null, null, produits);
            dialog.setVisible(true);

            Commande commande = dialog.getCommande();
            System.out.println(commande);
        }catch(ProduitException e){
            System.out.println("Erreur : " + e.getMessage());
        }

    }

    public Commande getCommande(){
        return commande;
    }


}
