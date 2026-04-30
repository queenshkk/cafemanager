package MVC.model.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoissonTest {
    @Test
    void constructeurParDefaut() {
        Boisson b = new Boisson();

        assertEquals("", b.getTaille());
        assertTrue(b.isChaud());
    }

    @Test
    void constructeurInitialisation() throws ProduitException {
        Boisson b = new Boisson("Café", 2.5f, "cafe.png", "M", true);

        assertEquals("Café", b.getIntitule());
        assertEquals(2.5f, b.getPrix());
        assertEquals("cafe.png", b.getImage());
        assertEquals("M", b.getTaille());
        assertTrue(b.isChaud());
    }

    @Test
    void setters() {
        Boisson b = new Boisson();

        b.setTaille("L");
        b.setChaud(false);

        assertEquals("L", b.getTaille());
        assertFalse(b.isChaud());
    }

    @Test
    void testToString() throws ProduitException {
        Boisson b = new Boisson("Thé", 3.0f, "the.png", "S", true);

        String resultat = b.toString();

        assertTrue(resultat.contains("Thé"));
        assertTrue(resultat.contains("3.0"));
        assertTrue(resultat.contains("the.png"));
        assertTrue(resultat.contains("S"));
        assertTrue(resultat.contains("true"));
    }

    @Test
    void testEquals() throws ProduitException {
        Boisson b1 = new Boisson("Café", 2.5f, "cafe.png", "M", true);
        Boisson b2 = new Boisson("Café", 2.5f, "cafe.png", "M", true);
        Boisson b3 = new Boisson("Café", 2.5f, "cafe.png", "L", true);

        assertEquals(b1, b2);
        assertNotEquals(b1, b3);
    }
}