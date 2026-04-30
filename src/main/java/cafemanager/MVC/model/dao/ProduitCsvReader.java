package MVC.model.dao;

import MVC.model.entity.Boisson;
import MVC.model.entity.Patisserie;
import MVC.model.entity.Produit;
import MVC.model.entity.ProduitException;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class ProduitCsvReader {
    private String nomFichier;

    public ProduitCsvReader(String nomFichier) {
        this.nomFichier = nomFichier;
    }

    public ArrayList<Produit> read() {
        ArrayList<Produit> produits = new ArrayList<>();

        try {
            FileReader fr = new FileReader(nomFichier);
            BufferedReader br = new BufferedReader(fr);

            String ligne;

            br.readLine(); // ignore l'en-tête

            while ((ligne = br.readLine()) != null) {
                String[] champs = ligne.split(";");

                String type = champs[0];
                String intitule = champs[1];
                float prix = Float.parseFloat(champs[2]);
                String image = champs[3];

                if (type.equals("Boisson")) {
                    String taille = champs[4];
                    boolean chaud = Boolean.parseBoolean(champs[5]);

                    produits.add(new Boisson(intitule, prix, image, taille, chaud));
                }

                if (type.equals("Patisserie")) {
                    LocalDate dateFabrication = LocalDate.parse(champs[6]);
                    String allergenes = champs[7];

                    produits.add(new Patisserie(intitule, prix, image, dateFabrication, allergenes));
                }
            }

            br.close();
            fr.close();

        } catch (FileNotFoundException e) {
            System.out.println("Exception FNF flux : " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Exception IO flux : " + e.getMessage());
        } catch (ProduitException e) {
            System.out.println("Erreur produit : " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Erreur format numérique dans le CSV.");
        }

        return produits;
    }

    public static void main(String[] args) {
        ProduitCsvReader reader = new ProduitCsvReader("produits.csv");
        ArrayList<Produit> produits = reader.read();

        for (Produit p : produits) {
            System.out.println(p);
        }
    }
}
