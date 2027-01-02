package unilib;


import java.util.ArrayList;
import unilib.model.*;

/** Responsable : Hayoub. Stockage partagé et persistance uniquement. */
public class Archivage {
    private final ArrayList<Adherent> adherents = new ArrayList<>();
    private final ArrayList<Livre> livres = new ArrayList<>();
    private final ArrayList<Emprunt> emprunts = new ArrayList<>();
    private final ArrayList<Domaine> domaines = new ArrayList<>();
    private final ArrayList<Caracteristique> caracteristiques = new ArrayList<>();
    private final ArrayList<Auteur> auteurs = new ArrayList<>();
    private final ArrayList<Editeur> editeurs = new ArrayList<>();
    private final ArrayList<Ecriture> ecritures = new ArrayList<>();

    public ArrayList<Adherent> getAdherents() {
        return adherents;
    }

    public ArrayList<Livre> getLivres() {
        return livres;
    }

    public ArrayList<Emprunt> getEmprunts() {
        return emprunts;
    }

    public ArrayList<Domaine> getDomaines() {
        return domaines;
    }

    public ArrayList<Caracteristique> getCaracteristiques() {
        return caracteristiques;
    }

    public ArrayList<Auteur> getAuteurs() {
        return auteurs;
    }

    public ArrayList<Editeur> getEditeurs() {
        return editeurs;
    }

    public ArrayList<Ecriture> getEcritures() {
        return ecritures;
    }

    public void sauvegarder() {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : sauvegarder");
    }

    public void charger() {
        // TODO : implémenter cette méthode et la tester.
        throw new UnsupportedOperationException("À implémenter : charger");
    }
}
