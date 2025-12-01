package FFSSM;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlongeurTest {

    private Plongeur plongeur;
    private Club club;
    private LocalDate dateLicence;

    @BeforeEach
    public void setUp() {
        plongeur = new Plongeur("Durand", "Louis", "Nice",
                LocalDate.of(1985, 3, 15), GroupeSanguin.APLUS, 4);
        club = new Club(null, "Club Atlantide");
        dateLicence = LocalDate.of(2024, 1, 1);
    }

    @Test
    public void testAjouteLicence() {
        Licence l = plongeur.ajouteLicence("001", dateLicence, club);

        assertEquals(1, plongeur.getLicences().size(),
                "Une licence ajoutée doit être dans la liste");
        assertEquals(l, plongeur.getLicences().get(0),
                "La licence ajoutée doit correspondre à l’objet retourné");
    }

    @Test
    public void testDerniereLicenceRetourneCorrect() {
        Licence l1 = plongeur.ajouteLicence("001", dateLicence.minusYears(1), club);
        Licence l2 = plongeur.ajouteLicence("002", dateLicence, club);

        Licence derniere = plongeur.derniereLicence();

        assertEquals(l2, derniere,
                "La dernière licence (par date) doit être retournée");
    }

    @Test
    public void testDerniereLicenceRetourneNullSiAucune() {
        assertNull(plongeur.derniereLicence(),
                "Si aucune licence → doit retourner null");
    }

    @Test
    public void testNiveauGetterSetter() {
        plongeur.setNiveau(5);
        assertEquals(5, plongeur.getNiveau(),
                "Le niveau doit être mis à jour correctement");
    }

    @Test
    public void testGetLicencesRenvoieListeExacte() {
        plongeur.ajouteLicence("001", dateLicence, club);
        plongeur.ajouteLicence("002", dateLicence.plusMonths(1), club);

        List<Licence> licences = plongeur.getLicences();
        assertEquals(2, licences.size(), "Doit contenir toutes les licences ajoutées");
    }
}
