package MVC.model.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LigneCommandeTest {
    @Test
    void constructeurParDefaut() {
        LigneCommande l = new LigneCommande();

        assertNull(l.getProduit());
        assertEquals(0, l.getQuantite());
    }

    @Test
    void constructeurInitialisation() throws ProduitException, CommandeException {
        Produit p = new Boisson("Café", 2.5f, "cafe.png", "M", true);

        LigneCommande l = new LigneCommande(p, 3);

        assertEquals(p, l.getProduit());
        assertEquals(3, l.getQuantite());
    }

    @Test
    void setters() throws ProduitException, CommandeException {
        LigneCommande l = new LigneCommande();
        Produit p = new Boisson("Thé", 3.0f, "the.png", "S", true);

        l.setProduit(p);
        l.setQuantite(2);

        assertEquals(p, l.getProduit());
        assertEquals(2, l.getQuantite());
    }

    @Test
    void testToString() throws ProduitException, CommandeException {
        Produit p = new Boisson("Café", 2.5f, "cafe.png", "M", true);
        LigneCommande l = new LigneCommande(p, 2);

        String resultat = l.toString();

        assertTrue(resultat.contains("Café"));
        assertTrue(resultat.contains("2"));
        assertTrue(resultat.contains("5.0"));
    }

    @Test
    void testEquals() throws ProduitException, CommandeException {
        Produit p1 = new Boisson("Café", 2.5f, "cafe.png", "M", true);
        Produit p2 = new Boisson("Café", 2.5f, "cafe.png", "M", true);
        Produit p3 = new Boisson("Thé", 3.0f, "the.png", "S", true);

        LigneCommande l1 = new LigneCommande(p1, 2);
        LigneCommande l2 = new LigneCommande(p2, 5);
        LigneCommande l3 = new LigneCommande(p3, 2);

        assertEquals(l1, l2);
        assertNotEquals(l1, l3);
    }
}