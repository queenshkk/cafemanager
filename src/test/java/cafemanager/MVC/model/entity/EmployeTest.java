package MVC.model.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeTest {
    @Test
    void constructeurParDeFaut() {
        Employe e = new Employe();

        assertEquals(-1, e.getId());
        assertEquals("", e.getPoste());
    }

    @Test
    void constructeurInitialisation() {
        Employe e = new Employe("Nguyen", "Quynh", 1, "Manager");

        assertEquals("Nguyen", e.getNom());
        assertEquals("Quynh", e.getPrenom());
        assertEquals(1, e.getId());
        assertEquals("Manager", e.getPoste());
    }

    @Test
    void setters() {
        Employe e = new Employe();

        e.setId(2);
        e.setPoste("Vendeur");

        assertEquals(2, e.getId());
        assertEquals("Vendeur", e.getPoste());
    }
    @Test
    void testToString() {
        Employe e = new Employe("Nguyen", "Quynh", 1, "Manager");

        String resultat = e.toString();

        assertTrue(resultat.contains("Nguyen"));
        assertTrue(resultat.contains("Quynh"));
        assertTrue(resultat.contains("1"));
        assertTrue(resultat.contains("Manager"));
    }

    @Test
    void testEquals() {
        Employe e1 = new Employe("Nguyen", "Quynh", 1, "Manager");
        Employe e2 = new Employe("Nguyen", "Quynh", 1, "Vendeur");
        Employe e3 = new Employe("Nguyen", "Quynh", 2, "Manager");

        assertEquals(e1, e2);
        assertNotEquals(e1, e3);
    }
}