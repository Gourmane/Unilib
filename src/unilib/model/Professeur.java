package unilib.model;

import java.time.LocalDate;
import java.util.Scanner;

/** Module : Hayoub. Les règles globales sont dans les classes de gestion. */
public class Professeur extends Adherent {
    private String matricule;
    private String matiere;

    public Professeur() {
    }

    public Professeur(String nom, String prenom, String email, int id, LocalDate dateInscription, boolean actif, String matricule, String matiere) {
        super(nom, prenom, email, id, dateInscription, actif);
        this.matricule = matricule;
        this.matiere = matiere;
    }

    public String getMatricule() {
        return matricule;
    }

    // Identifiant : ne pas le modifier une fois l’objet enregistré.
    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getMatiere() {
        return matiere;
    }

    public void setMatiere(String matiere) {
        this.matiere = matiere;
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
