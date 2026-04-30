package MVC.model.dao;

import MVC.model.entity.Boisson;
import MVC.model.entity.Patisserie;
import MVC.model.entity.Produit;
import MVC.model.entity.ProduitException;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class ReaderProduits {
    public static void main(String[] args) {
        try {
            System.out.print("Nom du fichier a afficher : ");
            BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
            String nomFichier = in.readLine();
            System.out.println("Nom du fichier demande : " + nomFichier);

            FileReader fr = new FileReader(nomFichier);
            BufferedReader br = new BufferedReader(fr);

            String s;
            while ((s= br.readLine()) != null) {
                System.out.println(s);
            }

            br.close();
            fr.close();

        } catch (FileNotFoundException e) {
            System.out.println("Erreur FNF Flux : " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Erreur IO Flux : " + e.getMessage());
        }
    }

}

