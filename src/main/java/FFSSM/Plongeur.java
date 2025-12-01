package FFSSM;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Plongeur extends Personne {

    private int niveau;

    private final List<Licence> licences = new ArrayList<>();

    public Plongeur(String nom, String prenom, String adresse, LocalDate naissance, GroupeSanguin groupe, int niveau) {
        super(nom);
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.naissance = naissance;
        this.niveau = niveau;
    }

    public int getNiveau() {
        return niveau;
    }

    public void setNiveau(int niveau) {
        this.niveau = niveau;
    }

    /**
     * Ajoute une licence et la retourne.
     */
    public Licence ajouteLicence(String numero, LocalDate delivrance, Club club) {
        Licence l = new Licence(this, numero, delivrance, club);
        licences.add(l);
        return l;
    }

    /**
     * Retourne la dernière licence (par date de délivrance) ou null si aucune.
     */
    public Licence derniereLicence() {
        return licences.stream()
                .max(Comparator.comparing(Licence::getDelivrance))
                .orElse(null);
    }

    public List<Licence> getLicences() {
        return licences;
    }

    @Override
    public String toString() {
        return "Plongeur{" + "nom=" + nom + ", prenom=" + prenom + '}';
    }
}
