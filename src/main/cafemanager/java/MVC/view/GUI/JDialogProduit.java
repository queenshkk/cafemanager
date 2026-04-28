package MVC.view.GUI;

import MVC.model.entity.Produit;
import MVC.model.entity.ProduitException;

import javax.swing.*;
import java.awt.event.*;

public class JDialogProduit extends JDialog {
    private JPanel mainPanel;
    private JButton validerButton;
    private JButton annulerButton;
    private JTextField idTextField;
    private JTextField intituleTextField;
    private JTextField prixTextField;
    private JTextField imageTextField;
    private JSpinner quantiteSpinner;
    private JLabel idLabel;
    private JLabel intituleLabel;
    private JLabel prixLabel;
    private JLabel quantiteLabel;
    private JLabel imageLabel;
    private JButton imageButton;
    private JPanel produitPanel1;
    private JPanel produitPanel2;
    private Produit produit;

    public JDialogProduit(JFrameProduits parent, Produit p) {
        super(parent, "Nouvel article...", true);
        setSize(400, 220);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setContentPane(mainPanel);
        setModal(true);
        idTextField.setEditable(false);
        quantiteSpinner.setModel(new SpinnerNumberModel(5, 0, null, 1));

        produit=new Produit();
        if(p!=null){
            setTitle("Modifier produit...");
            validerButton.setText("Modifier");
            idTextField.setText(String.valueOf(p.getCodeProduit()));
            intituleTextField.setText(p.getIntitule());
            prixTextField.setText(String.valueOf(p.getPrix()));
            quantiteSpinner.getModel().setValue(p.getQuantite());
            imageTextField.setText(p.getImage());

            produit.setCodeProduit(p.getCodeProduit());
        }

        validerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try{
                    produit.setIntitule(intituleTextField.getText());
                    produit.setPrix(Float.parseFloat(prixTextField.getText()));
                    produit.setQuantite((Integer) quantiteSpinner.getValue());
                    produit.setImage(imageTextField.getText());

                    setVisible(false);
                }catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(getParent(), "Mauvais format de prix !", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
                catch(ProduitException ex){
                    JOptionPane.showMessageDialog(getParent(), ex.getMessage(), "Erreur !", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        annulerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                produit=null;
                setVisible(false);
            }
        });

        imageButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();

                fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                        "Images", "jpg", "jpeg", "png", "gif"
                ));

                int result = fileChooser.showOpenDialog(JDialogProduit.this);

                if(result == JFileChooser.APPROVE_OPTION) {
                    String chemin = fileChooser.getSelectedFile().getAbsolutePath();
                    imageTextField.setText(chemin);
                }
            }
        });
    }

    public static void main(String[] args) {
        try {
            JDialogProduit dialog = new JDialogProduit(null, new Produit("Espresso", 2.5f, 1, "espresso.jpg"));
            dialog.setVisible(true);
        }catch(ProduitException e){
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    public Produit getProduit(){
        return produit;
    }
}
