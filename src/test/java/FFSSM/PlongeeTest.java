package FFSSM;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlongeeTest {

    private Plongeur p1, p2;
    private DiplomeDeMoniteur moniteur;
    private Site site;
    private LocalDate date;

    @BeforeEach
    public void setUp() {
        p1 = new Plongeur("Dupont", "Jean", "Paris",
                LocalDate.of(1990, 5, 10), GroupeSanguin.APLUS, 2);
        p2 = new Plongeur("Martin", "Paul", "Lyon",
                LocalDate.of(1988, 4, 2), GroupeSanguin.BPLUS, 3);

        moniteur = new DiplomeDeMoniteur(p1, 1234);
        site = new Site("Corail", "Beau site de plongée");
        date = LocalDate.of(2024, 5, 20);
    }

    @Test
    public void testAjouteParticipant() {
        Plongee plong = new Plongee(site, moniteur, date, 20, 30);
        plong.ajouteParticipant(p1);
        plong.ajouteParticipant(p2);

        assertEquals(2, plong.getParticipants().size(),
                "Deux participants ajoutés doivent apparaître dans la liste");
    }

    @Test
    public void testAjouteParticipantNonNullUnique() {
        Plongee plong = new Plongee(site, moniteur, date, 10, 15);
        plong.ajouteParticipant(p1);
        plong.ajouteParticipant(p1); // tentative ajout doublon

        assertEquals(1, plong.getParticipants().size(),
                "Un participant ne doit pas être ajouté deux fois");
    }

    @Test
    public void testEstConformeToutesLicencesValides() {
        Club club = new Club(moniteur, "Club Test");
        p1.ajouteLicence("001", date.minusMonths(1), club);
        p2.ajouteLicence("002", date.minusMonths(1), club);

        Plongee plong = new Plongee(site, moniteur, date, 15, 25);
        plong.ajouteParticipant(p1);
        plong.ajouteParticipant(p2);

        assertTrue(plong.estConforme(),
                "Toutes les licences valides → plongée conforme");
    }

    @Test
    public void testEstConformeLicenceExpiree() {
        Club club = new Club(moniteur, "Club Test");
        p1.ajouteLicence("001", date.minusYears(2), club); // expirée
        p2.ajouteLicence("002", date.minusMonths(1), club);

        Plongee plong = new Plongee(site, moniteur, date, 15, 25);
        plong.ajouteParticipant(p1);
        plong.ajouteParticipant(p2);

        assertFalse(plong.estConforme(),
                "Une licence expirée → plongée non conforme");
    }

    @Test
    public void testEstConformeSansLicence() {
        Plongee plong = new Plongee(site, moniteur, date, 10, 20);
        plong.ajouteParticipant(p1); // pas de licence
        plong.ajouteParticipant(p2); // pas de licence

        assertFalse(plong.estConforme(),
                "Aucun participant n’ayant de licence → plongée non conforme");
    }
}
