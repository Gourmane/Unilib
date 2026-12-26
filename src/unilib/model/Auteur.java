package unilib.model;

import java.util.Scanner;

/** Module : Nahoua. Les règles globales sont dans les classes de gestion. */
public class Auteur extends Personne {
    private String code;

    public Auteur() {
    }

    public Auteur(String nom, String prenom, String email, String code) {
        super(nom, prenom, email);
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    // Identifiant : ne pas le modifier une fois l’objet enregistré.
    public void setCode(String code) {
        this.code = code;
    }

    @Override
    public void saisir(Scanner scanner) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : saisir");
    }

    @Override
    public void afficher() {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : afficher");
    }

    @Override
    public void modifier(Scanner scanner) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : modifier");
    }
}
