package unilib.gestion;

import java.util.List;
import java.util.Objects;
import unilib.Archivage;
import unilib.model.*;

/** Responsable : Nahoua. Règles métier et opérations sur les collections. */
public class GestionCatalogue {
    private final Archivage archivage;

    public GestionCatalogue(Archivage archivage) {
        this.archivage = Objects.requireNonNull(archivage);
    }

    public void ajouterLivre(Livre livre, List<Auteur> auteurs) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : ajouterLivre");
    }

    public void modifierLivre(String isbn, Livre livre) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : modifierLivre");
    }

    public void supprimerLivre(String isbn) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : supprimerLivre");
    }

    public Livre rechercherLivre(String isbn) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : rechercherLivre");
    }

    public List<Livre> listerLivres() {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : listerLivres");
    }

    public List<Livre> listerLivresDisponibles() {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : listerLivresDisponibles");
    }

    public List<Livre> filtrerLivres(String critere) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : filtrerLivres");
    }

    public void ajouterDomaine(Domaine d) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : ajouterDomaine");
    }

    public void modifierDomaine(String code, Domaine d) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : modifierDomaine");
    }

    public void supprimerDomaine(String code) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : supprimerDomaine");
    }

    public Domaine rechercherDomaine(String code) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : rechercherDomaine");
    }

    public List<Domaine> listerDomaines() {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : listerDomaines");
    }

    public void ajouterCaracteristique(Caracteristique c) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : ajouterCaracteristique");
    }

    public void modifierCaracteristique(String code, Caracteristique c) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : modifierCaracteristique");
    }

    public void supprimerCaracteristique(String code) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : supprimerCaracteristique");
    }

    public Caracteristique rechercherCaracteristique(String code) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : rechercherCaracteristique");
    }

    public List<Caracteristique> listerCaracteristiques() {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : listerCaracteristiques");
    }

    public void ajouterAuteur(Auteur a) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : ajouterAuteur");
    }

    public void modifierAuteur(String code, Auteur a) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : modifierAuteur");
    }

    public void supprimerAuteur(String code) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : supprimerAuteur");
    }

    public Auteur rechercherAuteur(String code) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : rechercherAuteur");
    }

    public List<Auteur> listerAuteurs() {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : listerAuteurs");
    }

    public void ajouterEditeur(Editeur e) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : ajouterEditeur");
    }

    public void modifierEditeur(String code, Editeur e) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : modifierEditeur");
    }

    public void supprimerEditeur(String code) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : supprimerEditeur");
    }

    public Editeur rechercherEditeur(String code) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : rechercherEditeur");
    }

    public List<Editeur> listerEditeurs() {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : listerEditeurs");
    }

    public void ajouterEcriture(String isbn, String codeAuteur) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : ajouterEcriture");
    }

    public void supprimerEcriture(String isbn, String codeAuteur) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : supprimerEcriture");
    }

    public List<Ecriture> rechercherEcrituresLivre(String isbn) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : rechercherEcrituresLivre");
    }
}
