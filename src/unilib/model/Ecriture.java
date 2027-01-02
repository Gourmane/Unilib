package unilib.model;

import java.util.Objects;

public class Ecriture {
    private final Livre livre;
    private final Auteur auteur;

    public Ecriture(Livre livre, Auteur auteur) {
        if (livre == null || auteur == null) {
            throw new IllegalArgumentException("Le livre et l'auteur ne peuvent pas être null");
        }
        this.livre = livre;
        this.auteur = auteur;
    }

    public Livre getLivre() { return livre; }
    public Auteur getAuteur() { return auteur; }

    @Override
    public String toString() {
        return auteur.getNom() + " " + auteur.getPrenom() + " a écrit '" + livre.getTitre() + "'";
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Ecriture)) return false;
        Ecriture autre = (Ecriture) obj;
        return livre.getIsbn().equals(autre.livre.getIsbn()) &&
               auteur.getCode().equals(autre.auteur.getCode());
    }

    @Override
    public int hashCode() {
        return Objects.hash(livre.getIsbn(), auteur.getCode());
    }
}