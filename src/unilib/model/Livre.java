package unilib.model;

import java.util.Scanner;

/** Module : Nahoua. Les règles globales sont dans les classes de gestion. */
public class Livre {
    private String isbn;
    private String titre;
    private Editeur editeur;
    private Domaine domaine;
    private Caracteristique caracteristique;
    private boolean disponible = true;
    private boolean actif = true;

    public Livre() {
    }

    public Livre(String isbn, String titre, Editeur editeur, Domaine domaine, Caracteristique caracteristique, boolean disponible, boolean actif) {
        this.isbn = isbn;
        this.titre = titre;
        this.editeur = editeur;
        this.domaine = domaine;
        this.caracteristique = caracteristique;
        this.disponible = disponible;
        this.actif = actif;
    }

    public String getIsbn() {
        return isbn;
    }

    // Identifiant : ne pas le modifier une fois l’objet enregistré.
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public Editeur getEditeur() {
        return editeur;
    }

    public void setEditeur(Editeur editeur) {
        this.editeur = editeur;
    }

    public Domaine getDomaine() {
        return domaine;
    }

    public void setDomaine(Domaine domaine) {
        this.domaine = domaine;
    }

    public Caracteristique getCaracteristique() {
        return caracteristique;
    }

    public void setCaracteristique(Caracteristique caracteristique) {
        this.caracteristique = caracteristique;
    }

    public boolean estDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public boolean estActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }

    public void saisir(Scanner scanner) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : saisir");
    }

    public void afficher() {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : afficher");
    }

    public void modifier(Scanner scanner) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : modifier");
    }
}
