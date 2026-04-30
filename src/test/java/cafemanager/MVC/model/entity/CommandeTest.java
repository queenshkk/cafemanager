package MVC.model.entity;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class CommandeTest {
    @Test
    void constructeurParDefaut() {
        Commande c = new Commande();

        assertEquals(-1, c.getNumCommande());
        assertNull(c.getEmploye());
        assertEquals(LocalDate.now(), c.getDateCommande());
        assertTrue(c.getLignes().isEmpty());
    }

    @Test
    void constructeurInitialisation() throws CommandeException {
        Employe e = new Employe("Nguyen", "Quynh", 1, "Manager");
        LocalDate date = LocalDate.of(2026, 1, 10);

        Commande c = new Commande(1, e, date);

        assertEquals(1, c.getNumCommande());
        assertEquals(e, c.getEmploye());
        assertEquals(date, c.getDateCommande());
        assertTrue(c.getLignes().isEmpty());
    }

    @Test
    void setters() throws CommandeException {
        Commande c = new Commande();
        Employe e = new Employe("Tran", "Linh", 2, "Vendeur");
        LocalDate date = LocalDate.of(2026, 2, 5);

        c.setNumCommande(2);
        c.setEmploye(e);
        c.setDateCommande(date);

        assertEquals(2, c.getNumCommande());
        assertEquals(e, c.getEmploye());
        assertEquals(date, c.getDateCommande());
    }

    @Test
    void testToString() throws CommandeException {
        Employe e = new Employe("Nguyen", "Quynh", 1, "Manager");
        LocalDate date = LocalDate.of(2026, 1, 10);
        Commande c = new Commande(1, e, date);

        String resultat = c.toString();

        assertTrue(resultat.contains("1"));
        assertTrue(resultat.contains("Nguyen"));
        assertTrue(resultat.contains("2026-01-10"));
        assertTrue(resultat.contains("0.0"));
    }

    @Test
    void testEquals() throws CommandeException {
        Employe e = new Employe("Nguyen", "Quynh", 1, "Manager");
        LocalDate date = LocalDate.of(2026, 1, 10);

        Commande c1 = new Commande(1, e, date);
        Commande c2 = new Commande(1, e, date);
        Commande c3 = new Commande(2, e, date);

        assertEquals(c1, c2);
        assertNotEquals(c1, c3);
    }
}