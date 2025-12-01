/**
 * @(#) Club.java
 */
package FFSSM;

import java.util.HashSet;
import java.util.Set;

import lombok.Getter;
import lombok.Setter;

public class Club {

    @Getter
    @Setter
    private DiplomeDeMoniteur president;

    @Getter
    @Setter
    private String nom;

    @Getter
    @Setter
    private String adresse;

    @Getter
    @Setter
    private String telephone;

    private Set<Plongee> activites = new HashSet<>();

    public Club(DiplomeDeMoniteur president, String nom) {
        this.president = president;
        this.nom = nom;
    }

    /**
     * Enregistre une nouvelle plongée organisée par ce club.
     */
    public void organisePlongee(Plongee p) {
        activites.add(p);
    }

    /**
     * Retourne l'ensemble des plongées non conformes.
     */
    public Set<Plongee> plongeesNonConformes() {
        Set<Plongee> res = new HashSet<>();
        for (Plongee p : activites) {
            if (!p.estConforme()) {
                res.add(p);
            }
        }
        return res;
    }

    @Override
    public String toString() {
        return "Club{" + "président=" + president + ", nom=" + nom +
                ", adresse=" + adresse + ", telephone=" + telephone + '}';
    }
}
