package MVC.view.GUI;

import MVC.model.entity.Boisson;
import MVC.model.entity.Patisserie;
import MVC.model.entity.Produit;
import MVC.model.entity.ProduitException;

import javax.swing.*;
import java.awt.event.*;
import java.time.LocalDate;

public class JDialogProduit extends JDialog {
    private JPanel mainPanel;
    private JLabel codeProduitLabel;
    private JLabel intituleLabel;
    private JLabel prixLabel;
    private JLabel imageLabel;
    private JLabel typeLabel;
    private JLabel dateFabricationLabel;
    private JLabel tailleLabel;
    private JLabel chaudLabel;
    private JLabel allergenesLabel;
    private JButton validerButton;
    private JButton annulerButton;
    private JTextField codeProduitTextField;
    private JTextField intituleTextField;
    private JTextField prixTextField;
    private JComboBox typeComboBox;
    private JTextField imageTextField;
    private JTextField tailleTextField;
    private JTextField dateFabricationTextField;
    private JTextField allergenesTextField;
    private JButton choisirButton;
    private JRadioButton froidRadioButton;
    private JRadioButton chaudRadioButton;


    private Produit produit;

    public JDialogProduit(JFrameCafe parent, Produit p) {
        super(parent, "Nouveau produit...", true);
        setSize(400, 400);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setContentPane(mainPanel);

        ButtonGroup temperatureGroup = new ButtonGroup();
        temperatureGroup.add(chaudRadioButton);
        temperatureGroup.add(froidRadioButton);

        typeComboBox.addItem("Boisson");
        typeComboBox.addItem("Patisserie");

        codeProduitTextField.setEditable(false);

        if (p == null) {
            codeProduitTextField.setText("-1");
            dateFabricationTextField.setText(LocalDate.now().toString());
            chaudRadioButton.setSelected(true);
        } else {
            setTitle("Modifier produit...");
            validerButton.setText("Modifier");

            codeProduitTextField.setText(String.valueOf(p.getCodeProduit()));
            intituleTextField.setText(p.getIntitule());
            prixTextField.setText(String.valueOf(p.getPrix()));
            imageTextField.setText(p.getImage());

            if (p instanceof Boisson) {
                Boisson b = (Boisson) p;

                typeComboBox.setSelectedItem("Boisson");
                tailleTextField.setText(b.getTaille());
                if (b.isChaud()) {
                    chaudRadioButton.setSelected(true);
                } else {
                    froidRadioButton.setSelected(true);
                }
                dateFabricationTextField.setText(LocalDate.now().toString());
                allergenesTextField.setText("");
            }

            if (p instanceof Patisserie) {
                Patisserie patisserie = (Patisserie) p;

                typeComboBox.setSelectedItem("Patisserie");
                dateFabricationTextField.setText(patisserie.getDateFabrication().toString());
                allergenesTextField.setText(patisserie.getAllergenes());

                tailleTextField.setText("");
                froidRadioButton.setSelected(true);
            }
        }

        validerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String intitule = intituleTextField.getText();
                    float prix = Float.parseFloat(prixTextField.getText());
                    String image = imageTextField.getText();
                    String type = (String) typeComboBox.getSelectedItem();

                    int code = Integer.parseInt(codeProduitTextField.getText());

                    if (type.equals("Boisson")) {
                        String taille = tailleTextField.getText();
                        boolean chaud = chaudRadioButton.isSelected();

                        Boisson b = new Boisson(intitule, prix, image, taille, chaud);
                        b.setCodeProduit(code);

                        produit = b;
                    }

                    if (type.equals("Patisserie")) {
                        LocalDate dateFabrication = LocalDate.parse(dateFabricationTextField.getText());
                        String allergenes = allergenesTextField.getText();

                        Patisserie patisserie = new Patisserie(intitule, prix, image, dateFabrication, allergenes);
                        patisserie.setCodeProduit(code);

                        produit = patisserie;
                    }

                    setVisible(false);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(getParent(), "Mauvais format de prix !", "Erreur !", JOptionPane.ERROR_MESSAGE);
                } catch (ProduitException ex) {
                    JOptionPane.showMessageDialog(getParent(), ex.getMessage(), "Erreur !", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(getParent(), "Date invalide ! Format attendu : yyyy-MM-dd", "Erreur !", JOptionPane.ERROR_MESSAGE);
                }
            }

        });

        annulerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                produit = null;
                setVisible(false);
            }
        });

        choisirButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser chooser = new JFileChooser();

                int resultat = chooser.showOpenDialog(JDialogProduit.this);

                if (resultat == JFileChooser.APPROVE_OPTION) {
                    String chemin = chooser.getSelectedFile().getPath();
                    imageTextField.setText(chemin);
                }
            }
        });
    }

    public Produit getProduit() {
        return produit;
    }

    public static void main(String[] args) throws ProduitException {
        JDialogProduit dialog = new JDialogProduit(null, new Boisson("Cappuccino", 3.50f, "images/cappuccino.png", "moyen", true));
        dialog.setVisible(true);

        System.out.println("Produit = " + dialog.getProduit());
    }


}
