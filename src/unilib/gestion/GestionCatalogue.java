package unilib.gestion;

import java.util.*;
import unilib.Archivage;
import unilib.model.*;

public class GestionCatalogue {
    // Scanner sc = new Scanner (System.in);
    private final Archivage archivage;

    public GestionCatalogue(Archivage archivage) {
        this.archivage = Objects.requireNonNull(archivage, "L'archivage ne peut pas être null");
    }

    public void ajouterLivre(Scanner sc) {
        // On crée un livre et on utilise sa méthode saisir()
        Livre livre = new Livre();
        livre.saisir(sc);

        // On vérifie qu'il n'existe pas déjà
        if (rechercherLivre(livre.getIsbn()) != null) {
            System.out.println("Ce livre existe déjà dans le catalogue !");
            return;
        }

        // On le sauvegarde via Archivage
        archivage.ajouter(livre);
        System.out.println("Livre ajouté avec succès !");
    }

    public void modifierLivre() {
        Livre.modifier();

    }

    public void supprimerLivre(Scanner sc, String isbn) {
        System.out.println("Entrez l'ISBN du livre à supprimer :");
        String aSupprimer = sc.nextLine().trim();
        boolean trouveSuppr = false;

        for (int i = 0; i < livre.size(); i++) {
            if (livre.get(i).getCode() == codeSuppr) {
                livre.remove(i);
                System.out.println("Produit supprimé !");
                trouveSuppr = true;
                break;
            }
        }
        if (!trouveSuppr) {
            System.out.println("Aucun produit trouvé avec le code " + aSupprimer + ".");
        }
    }

    }

    public Livre rechercherLivre(String isbn) {

    }

    public List<Livre> listerLivres() {

    }

    public List<Livre> listerLivresDisponibles() {

    }

    public List<Livre> filtrerLivres(String critere) {

    }

    public void ajouterDomaine(Domaine d) {

    }

    public void modifierDomaine(String code, Domaine d) {

    }

    public void supprimerDomaine(String code) {

    }

    public Domaine rechercherDomaine(String code) {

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
