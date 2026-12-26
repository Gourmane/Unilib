package unilib.model;

import java.time.LocalDate;
import java.util.Scanner;

/** Module : Hayoub. Les règles globales sont dans les classes de gestion. */
public abstract class Adherent extends Personne {
    private int id;
    private LocalDate dateInscription;
    private boolean actif = true;

    protected Adherent() {
    }

    protected Adherent(String nom, String prenom, String email, int id, LocalDate dateInscription, boolean actif) {
        super(nom, prenom, email);
        this.id = id;
        this.dateInscription = dateInscription;
        this.actif = actif;
    }

    public int getId() {
        return id;
    }

    // Identifiant : ne pas le modifier une fois l’objet enregistré.
    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDateInscription() {
        return dateInscription;
    }

    public void setDateInscription(LocalDate dateInscription) {
        this.dateInscription = dateInscription;
    }

    public boolean estActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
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
