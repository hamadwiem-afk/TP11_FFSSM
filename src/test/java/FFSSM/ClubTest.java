package FFSSM;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ClubTest {

    private Club club;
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
        club = new Club(moniteur, "Club Subaquatique");
        site = new Site("Corail", "Beau site de plongée");
        date = LocalDate.of(2024, 5, 20);
    }

    @Test
    public void testOrganisePlongee() {
        Plongee plong = new Plongee(site, moniteur, date, 20, 30);
        club.organisePlongee(plong);

        assertEquals(0, club.plongeesNonConformes().size(),
                "Aucune plongée n’est encore non conforme sans participants");
    }

    @Test
    public void testPlongeeNonConformeSansLicence() {
        Plongee plong = new Plongee(site, moniteur, date, 30, 50);
        plong.ajouteParticipant(p1); // pas de licence
        club.organisePlongee(plong);

        assertTrue(club.plongeesNonConformes().contains(plong),
                "Une plongée avec participant sans licence doit être non conforme");
    }

    @Test
    public void testPlongeeNonConformeLicenceExpiree() {
        p1.ajouteLicence("001", LocalDate.of(2020, 1, 1), club); // expirée
        Plongee plong = new Plongee(site, moniteur, date, 10, 20);
        plong.ajouteParticipant(p1);
        club.organisePlongee(plong);

        assertTrue(club.plongeesNonConformes().contains(plong),
                "Licence expirée → plongée non conforme");
    }

    @Test
    public void testPlongeeConforme() {
        p1.ajouteLicence("001", LocalDate.of(2024, 1, 1), club);
        p2.ajouteLicence("002", LocalDate.of(2024, 1, 1), club);

        Plongee plong = new Plongee(site, moniteur, date, 10, 20);
        plong.ajouteParticipant(p1);
        plong.ajouteParticipant(p2);

        club.organisePlongee(plong);

        assertFalse(club.plongeesNonConformes().contains(plong),
                "Toutes les licences sont valides → plongée conforme");
    }

}
