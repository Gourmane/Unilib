package unilib.model;

import java.util.Scanner;

/** Module : Nahoua. Les règles globales sont dans les classes de gestion. */
public class Editeur {
    private String code;
    private String nom;
    private String adresse;

    public Editeur() {
    }

    public Editeur(String code, String nom, String adresse) {
        this.code = code;
        this.nom = nom;
        this.adresse = adresse;
    }

    public String getCode() {
        return code;
    }

    // Identifiant : ne pas le modifier une fois l’objet enregistré.
    public void setCode(String code) {
        this.code = code;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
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
