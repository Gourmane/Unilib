package unilib.gestion;

import java.util.List;
import java.util.Objects;
import unilib.Archivage;
import unilib.model.*;

/** Responsable : Hayoub. Règles métier et opérations sur les collections. */
public class GestionAdherents {
    private final Archivage archivage;

    public GestionAdherents(Archivage archivage) {
        this.archivage = Objects.requireNonNull(archivage);
    }

    public void ajouterAdherent(Adherent a) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : ajouterAdherent");
    }

    public void modifierAdherent(int id, Adherent a) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : modifierAdherent");
    }

    public void supprimerAdherent(int id) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : supprimerAdherent");
    }

    public Adherent rechercherAdherent(int id) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : rechercherAdherent");
    }

    public List<Adherent> rechercherParNom(String nom) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : rechercherParNom");
    }

    public List<Adherent> listerAdherents() {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : listerAdherents");
    }

    public List<Adherent> filtrerAdherents(String type) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : filtrerAdherents");
    }
}
