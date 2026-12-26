package unilib.model;

import java.time.LocalDate;
import java.util.Scanner;

/** Module : Hayoub. Les règles globales sont dans les classes de gestion. */
public class Etudiant extends Adherent {
    private String cne;
    private String filiere;

    public Etudiant() {
    }

    public Etudiant(String nom, String prenom, String email, int id, LocalDate dateInscription, boolean actif, String cne, String filiere) {
        super(nom, prenom, email, id, dateInscription, actif);
        this.cne = cne;
        this.filiere = filiere;
    }

    public String getCne() {
        return cne;
    }

    // Identifiant : ne pas le modifier une fois l’objet enregistré.
    public void setCne(String cne) {
        this.cne = cne;
    }

    public String getFiliere() {
        return filiere;
    }

    public void setFiliere(String filiere) {
        this.filiere = filiere;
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
