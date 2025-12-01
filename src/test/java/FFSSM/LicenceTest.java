package FFSSM;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LicenceTest {

    private Plongeur plongeur;
    private Club club;
    private Licence licence;
    private LocalDate delivrance;

    @BeforeEach
    public void setUp() {
        plongeur = new Plongeur("Bernard", "Luc", "Nice",
                LocalDate.of(1990, 2, 20), GroupeSanguin.BPLUS, 2);

        club = new Club(null, "Club Marine");

        delivrance = LocalDate.of(2024, 1, 1);
        licence = new Licence(plongeur, "12345", delivrance, club);
    }

    @Test
    public void testLicenceValideLeJourDeDelivrance() {
        assertTrue(licence.estValide(delivrance),
                "Une licence doit être valide le jour même de sa délivrance");
    }

    @Test
    public void testLicenceValideUnJourAvantExpiration() {
        LocalDate presqueExpire = delivrance.plusYears(1).minusDays(1);

        assertTrue(licence.estValide(presqueExpire),
                "Une licence doit être valide jusqu’à la veille de son anniversaire");
    }

    @Test
    public void testLicenceValideExactementUnAnApres() {
        LocalDate jourExpiration = delivrance.plusYears(1);

        assertTrue(licence.estValide(jourExpiration),
                "La licence doit être valide exactement 1 an jour pour jour");
    }

    @Test
    public void testLicenceExpireApresUnAn() {
        LocalDate apresExpiration = delivrance.plusYears(1).plusDays(1);

        assertFalse(licence.estValide(apresExpiration),
                "Une licence doit être invalide après 1 an + 1 jour");
    }

    @Test
    public void testLicenceInvalideAvantDelivrance() {
        LocalDate avant = delivrance.minusDays(1);

        assertFalse(licence.estValide(avant),
                "Une licence ne peut pas être valide avant sa date de délivrance");
    }

    @Test
    public void testLicenceInvalideSiDateNull() {
        assertFalse(licence.estValide(null),
                "Une date null doit rendre la licence invalide");
    }

    @Test
    public void testLicenceInvalideSiDelivranceNull() {
        Licence l2 = new Licence(plongeur, "999", null, club);

        assertFalse(l2.estValide(LocalDate.of(2024, 5, 1)),
                "Une licence sans date de délivrance est invalide");
    }
}
