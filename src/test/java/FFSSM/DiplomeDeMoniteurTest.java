package FFSSM;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DiplomeDeMoniteurTest {

    private Plongeur plongeur;
    private DiplomeDeMoniteur moniteur;
    private Club club1, club2;
    private LocalDate d1, d2;

    @BeforeEach
    public void setUp() {
        plongeur = new Plongeur("Durand", "Louis", "Nice",
                LocalDate.of(1985, 3, 15), GroupeSanguin.APLUS, 4);

        moniteur = new DiplomeDeMoniteur(plongeur, 9876);

        club1 = new Club(moniteur, "Club Atlantide");
        club2 = new Club(moniteur, "Club Poseidon");

        d1 = LocalDate.of(2024, 1, 1);
        d2 = LocalDate.of(2024, 6, 1);
    }

    @Test
    public void testSansEmbaucheEmployeurActuelNull() {
        assertNull(moniteur.employeurActuel(),
                "Un moniteur sans embauche ne doit pas avoir d’employeur");
    }

    @Test
    public void testNouvelleEmbauche() {
        moniteur.nouvelleEmbauche(club1, d1);

        assertEquals(1, moniteur.emplois().size(),
                "Une embauche doit être ajoutée à la liste");

        assertEquals(club1, moniteur.employeurActuel(),
                "Le moniteur doit avoir club1 comme employeur");
    }

    @Test
    public void testEmbaucheTermineeDonneEmployeurNull() {
        moniteur.nouvelleEmbauche(club1, d1);

        Embauche e = moniteur.emplois().get(0);
        e.terminer(LocalDate.of(2024, 3, 1));

        assertNull(moniteur.employeurActuel(),
                "Un moniteur dont la dernière embauche est finie n’a plus d’employeur");
    }

    @Test
    public void testEnchainementEmbauches() {
        moniteur.nouvelleEmbauche(club1, d1);
        moniteur.emplois().get(0).terminer(LocalDate.of(2024, 4, 1));

        moniteur.nouvelleEmbauche(club2, d2);

        assertEquals(club2, moniteur.employeurActuel(),
                "Le nouvel employeur doit être le club2 après fin de la première embauche");
    }

    @Test
    public void testListeEmploisImmuable() {
        moniteur.nouvelleEmbauche(club1, d1);

        assertThrows(UnsupportedOperationException.class, () -> {
            moniteur.emplois().clear();
        }, "La liste des emplois doit être non modifiable");
    }
}
