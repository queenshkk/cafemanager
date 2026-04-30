package MVC.model.entity;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PatisserieTest {
    @Test
    void constructeurParDefaut() {
        Patisserie p = new Patisserie();

        assertEquals(LocalDate.now(), p.getDateFabrication());
        assertEquals("", p.getAllergenes());
    }

    @Test
    void constructeurInitialisation() throws ProduitException {
        LocalDate date = LocalDate.of(2024, 1, 10);

        Patisserie p = new Patisserie("Croissant", 1.5f, "croissant.png", date, "gluten");

        assertEquals("Croissant", p.getIntitule());
        assertEquals(1.5f, p.getPrix());
        assertEquals("croissant.png", p.getImage());
        assertEquals(date, p.getDateFabrication());
        assertEquals("gluten", p.getAllergenes());
    }

    @Test
    void setters() {
        Patisserie p = new Patisserie();
        LocalDate date = LocalDate.of(2024, 2, 5);

        p.setDateFabrication(date);
        p.setAllergenes("lait");

        assertEquals(date, p.getDateFabrication());
        assertEquals("lait", p.getAllergenes());
    }

    @Test
    void testToString() throws ProduitException {
        LocalDate date = LocalDate.of(2026, 1, 10);

        Patisserie p = new Patisserie("Pain au chocolat", 3.0f, "pain-chocolat.png", date, "oeufs");

        String resultat = p.toString();

        assertTrue(resultat.contains("Pain au chocolat"));
        assertTrue(resultat.contains("3.0"));
        assertTrue(resultat.contains("pain-chocolat.png"));
        assertTrue(resultat.contains("2026-01-10"));
        assertTrue(resultat.contains("oeufs"));
    }

    @Test
    void testEquals() throws ProduitException {
        LocalDate date = LocalDate.of(2024, 1, 10);

        Patisserie p1 = new Patisserie("Croissant", 1.5f, "croissant.png", date, "gluten");
        Patisserie p2 = new Patisserie("Croissant", 1.5f, "croissant.png", date, "gluten");
        Patisserie p3 = new Patisserie("Croissant", 1.5f, "croissant.png", date, "lait");

        assertEquals(p1, p2);
        assertNotEquals(p1, p3);
    }
}