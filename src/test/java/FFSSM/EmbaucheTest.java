package FFSSM;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class EmbaucheTest {

    private Plongeur plongeur;
    private DiplomeDeMoniteur moniteur;
    private Club club;
    private Embauche embauche;
    private LocalDate debut, fin;

    @BeforeEach
    public void setUp() {
        plongeur = new Plongeur("Leroy", "Marc", "Marseille",
                LocalDate.of(1992, 8, 21), GroupeSanguin.OPLUS, 2);
        moniteur = new DiplomeDeMoniteur(plongeur, 5555);

        club = new Club(moniteur, "Club Neptune");

        debut = LocalDate.of(2024, 1, 1);
        fin = LocalDate.of(2024, 3, 1);

        embauche = new Embauche(debut, moniteur, club);
    }

    @Test
    public void testConstructeur() {
        assertEquals(debut, embauche.getDebut(),
                "La date de début doit être enregistrée");

        assertEquals(moniteur, embauche.getEmploye(),
                "Le moniteur doit être correctement enregistré");

        assertEquals(club, embauche.getEmployeur(),
                "Le club doit être correctement enregistré");

        assertNull(embauche.getFin(),
                "Une embauche neuve ne doit pas avoir de date de fin");
    }

    @Test
    public void testTerminer() {
        embauche.terminer(fin);

        assertTrue(embauche.estTerminee(),
                "Une embauche terminée doit renvoyer true");

        assertEquals(fin, embauche.getFin(),
                "La date de fin doit être enregistrée");
    }

    @Test
    public void testEstTermineeFalseSiNonTerminee() {
        assertFalse(embauche.estTerminee(),
                "Une embauche non terminée doit renvoyer false");
    }
}
