package unilib.model;

import java.util.Scanner;

/** Module : Nahoua. Les règles globales sont dans les classes de gestion. */
public class Caracteristique {
    private String code;
    private String libelle;
    private String description;

    public Caracteristique() {
    }

    public Caracteristique(String code, String libelle, String description) {
        this.code = code;
        this.libelle = libelle;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    // Identifiant : ne pas le modifier une fois l’objet enregistré.
    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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
