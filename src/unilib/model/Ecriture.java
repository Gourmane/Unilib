package unilib.model;

/** Module : Nahoua. Les règles globales sont dans les classes de gestion. */
public class Ecriture {
    private final Livre livre;
    private final Auteur auteur;

    public Ecriture(Livre livre, Auteur auteur) {
        this.livre = livre;
        this.auteur = auteur;
    }

    public Livre getLivre() {
        return livre;
    }

    public Auteur getAuteur() {
        return auteur;
    }
}
