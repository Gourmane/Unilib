package unilib.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Module : Mostafa. Les règles globales sont dans les classes de gestion. */
public class Emprunt {
    private int id;
    private Adherent adherent;
    private Livre livre;
    private LocalDate dateEmprunt;
    private LocalDate dateLimiteRetour;
    private LocalDate dateRetour;

    public Emprunt() {
    }

    public Emprunt(int id, Adherent adherent, Livre livre, LocalDate dateEmprunt, LocalDate dateLimiteRetour) {
        this.id = id;
        this.adherent = adherent;
        this.livre = livre;
        this.dateEmprunt = dateEmprunt;
        this.dateLimiteRetour = dateLimiteRetour;
    }

    public int getId() {
        return id;
    }

    // Identifiant : ne pas le modifier une fois l’objet enregistré.
    public void setId(int id) {
        this.id = id;
    }

    public Adherent getAdherent() {
        return adherent;
    }

    public void setAdherent(Adherent adherent) {
        this.adherent = adherent;
    }

    public Livre getLivre() {
        return livre;
    }

    public void setLivre(Livre livre) {
        this.livre = livre;
    }

    public LocalDate getDateEmprunt() {
        return dateEmprunt;
    }

    public void setDateEmprunt(LocalDate dateEmprunt) {
        this.dateEmprunt = dateEmprunt;
    }

    public LocalDate getDateLimiteRetour() {
        return dateLimiteRetour;
    }

    public void setDateLimiteRetour(LocalDate dateLimiteRetour) {
        this.dateLimiteRetour = dateLimiteRetour;
    }

    public LocalDate getDateRetour() {
        return dateRetour;
    }

    public void setDateRetour(LocalDate dateRetour) {
        this.dateRetour = dateRetour;
    }

    public void retourner(LocalDate date) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : retourner");
    }

    public void prolonger(LocalDate date) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : prolonger");
    }

    public boolean estRendu() {
        return dateRetour != null;
    }

    public boolean estEnRetard() {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : estEnRetard");
    }

    public long nombreJoursRetard() {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : nombreJoursRetard");
    }

    public String getStatut() {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : getStatut");
    }

    public void afficher() {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : afficher");
    }

    public BigDecimal calculerAmende(BigDecimal tarif) {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : calculerAmende");
    }
}
