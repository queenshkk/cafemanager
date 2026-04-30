package MVC.model.dao;

import MVC.model.entity.Boisson;
import MVC.model.entity.Patisserie;
import MVC.model.entity.Produit;
import MVC.model.entity.ProduitException;

import java.io.*;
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
            System.out.print("Nom du fichier a afficher : ");
            BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
            String nomFichier = in.readLine();
            System.out.println("Nom du fichier demande : " + nomFichier);

            FileReader fr = new FileReader(nomFichier);
            BufferedReader br = new BufferedReader(fr);

            String s;
            while ((s= br.readLine()) != null) {
                String[] champs = s.split(";");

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
            System.out.println("Erreur FNF Flux : " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Erreur IO Flux : " + e.getMessage());
        } catch (ProduitException e) {
            System.out.println("Erreur produit : " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Erreur format numérique dans le CSV.");
        }

        return produits;
    }

    public static void main(String[] args) {
        ArrayList<Produit> produits = ProduitCsvReader.importer("produits.csv");

        for (Produit p : produits) {
            System.out.println(p);
        }
    }
}

