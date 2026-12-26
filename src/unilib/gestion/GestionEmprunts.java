package unilib.gestion;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import unilib.Archivage;
import unilib.model.*;

/** Responsable : Mostafa. Règles métier et opérations sur les collections. */
public class GestionEmprunts {
    private final Archivage archivage;

    public GestionEmprunts(Archivage archivage) {
        this.archivage = Objects.requireNonNull(archivage);
    }

    public void enregistrerEmprunt(int idAdherent, String isbn) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : enregistrerEmprunt");
    }

    public void enregistrerRetour(int id) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : enregistrerRetour");
    }

    public void prolongerEmprunt(int id, LocalDate date) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : prolongerEmprunt");
    }

    public Emprunt rechercherEmprunt(int id) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : rechercherEmprunt");
    }

    public boolean existeEmpruntEnCours(Livre livre) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : existeEmpruntEnCours");
    }

    public boolean existeEmpruntEnCours(Adherent a) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : existeEmpruntEnCours");
    }

    public List<Emprunt> listerEmpruntsEnCours() {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : listerEmpruntsEnCours");
    }

    public List<Emprunt> listerEmpruntsEnRetard() {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : listerEmpruntsEnRetard");
    }

    public List<Emprunt> filtrerEmprunts(String statut) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : filtrerEmprunts");
    }

    public List<Emprunt> historique() {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : historique");
    }

    public List<Emprunt> historiqueAdherent(int id) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : historiqueAdherent");
    }

    public List<Emprunt> historiqueLivre(String isbn) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : historiqueLivre");
    }

    public BigDecimal calculerAmende(int id, BigDecimal tarif) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : calculerAmende");
    }

    public Map<String, Long> statistiques() {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : statistiques");
    }
}
