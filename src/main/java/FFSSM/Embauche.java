package FFSSM;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Embauche {

    private final LocalDate debut;

    private LocalDate fin;

    private final DiplomeDeMoniteur employe;

    private final Club employeur;

    public Embauche(LocalDate debut, DiplomeDeMoniteur employe, Club employeur) {
        this.debut = debut;
        this.employe = employe;
        this.employeur = employeur;
    }

    /**
     * Termine cette embauche à la date fournie.
     */
    public void terminer(LocalDate fin) {
        this.fin = fin;
    }

    /**
     * Est-ce que l'embauche est terminée ?
     */
    public boolean estTerminee() {
        return this.fin != null;
    }
}
