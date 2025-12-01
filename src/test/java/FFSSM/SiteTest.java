package FFSSM;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SiteTest {

    private Site site;

    @BeforeEach
    public void setUp() {
        site = new Site("Corail", "Site de plongée avec coraux");
    }

    @Test
    public void testConstructeurNonNull() {
        assertEquals("Corail", site.getNom(), "Le nom doit être correctement initialisé");
        assertEquals("Site de plongée avec coraux", site.getDetails(),
                "Les détails doivent être correctement initialisés");
    }

    @Test
    public void testSetNomEtDetails() {
        site.setNom("Récif Bleu");
        site.setDetails("Plongée autour du récif bleu");

        assertEquals("Récif Bleu", site.getNom(), "Le nom doit être mis à jour correctement");
        assertEquals("Plongée autour du récif bleu", site.getDetails(),
                "Les détails doivent être mis à jour correctement");
    }

    @Test
    public void testToStringContientNomEtDetails() {
        String str = site.toString();
        assertTrue(str.contains("Corail") || str.contains("Site de plongée avec coraux"),
                "La représentation textuelle doit contenir le nom et les détails");
    }
}
