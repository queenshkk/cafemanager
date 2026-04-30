package cafemanager.MVC.dao;
import cafemanager.MVC.model.dao.DAOCafe;
import cafemanager.MVC.model.entity.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
public class DaoCafeTest {
    @Test
    void addProduit() throws ProduitException {
        DAOCafe dao = new DAOCafe();

        Produit cafe = new Boisson("Cafe", 2.50f, "cafe.png", "S", true);
        int code = dao.addProduit(cafe);

        assertTrue(code > 0);
        assertEquals(1, dao.getProduits().size());
    }

    @Test
    void updateProduit() throws ProduitException {
        DAOCafe dao = new DAOCafe();

        Produit cafe = new Boisson("Cafe", 2.50f, "cafe.png", "S", true);
        int code = dao.addProduit(cafe);

        Produit p = dao.getProduitByCode(code);
        p.setPrix(3.00f);

        assertTrue(dao.updateProduit(p));
        assertEquals(3.00f, dao.getProduitByCode(code).getPrix());
    }

    @Test
    void deleteProduit() throws ProduitException {
        DAOCafe dao = new DAOCafe();

        Produit cafe = new Boisson("Cafe", 2.50f, "cafe.png", "S", true);
        int code = dao.addProduit(cafe);

        assertTrue(dao.deleteProduit(code));
        assertEquals(0, dao.getProduits().size());
    }

    @Test
    void addCommande() throws ProduitException, CommandeException {
        DAOCafe dao = new DAOCafe();

        Produit cafe = new Boisson("Cafe", 2.50f, "cafe.png", "S", true);
        int code = dao.addProduit(cafe);

        Employe employe = new Employe("Dupont", "Jean", 1, "Serveur");

        Commande commande = new Commande(1, employe, LocalDate.now());
        commande.ajouterLigne(new LigneCommande(dao.getProduitByCode(code), 2));

        int numero = dao.addCommande(commande);

        assertTrue(numero > 0);
        assertEquals(1, dao.getCommandes().size());
        assertEquals(5.00f, dao.getCommandeByNum(numero).getMontantTotal());
    }
}
