package unilib.gestion;

import unilib.Archivage;
import unilib.model.*;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class GestionCatalogue {
    private final Archivage archivage;

    public GestionCatalogue(Archivage archivage) {
        this.archivage = Objects.requireNonNull(archivage, "L'archivage ne peut pas être null");
    }

    /**
     * Ajoute un livre et ses liens auteurs.
     * Respecte les règles : vérif ISBN, vérif auteurs existants, au moins 1 auteur.
     */
    public boolean ajouterLivre(Livre livre, List<Auteur> auteurs) {
        if (livre == null) {
            System.out.println("Erreur : Le livre ne peut pas être null.");
            return false;
        }

        if (livre.getIsbn() == null || livre.getIsbn().trim().isEmpty()) {
            System.out.println("Erreur : L'ISBN ne peut pas être vide.");
            return false;
        }

        if (livre.getTitre() == null || livre.getTitre().trim().isEmpty()) {
            System.out.println("Erreur : Le titre ne peut pas être vide.");
            return false;
        }
        livre.setIsbn(livre.getIsbn().trim());
        livre.setTitre(livre.getTitre().trim());

        // 1. Vérifier que l'ISBN n'existe pas déjà
        for (Livre l : archivage.getLivres()) {
            if (l.getIsbn() != null && l.getIsbn().equals(livre.getIsbn())) {
                System.out.println("Erreur : Un livre avec l'ISBN '" + livre.getIsbn() + "' existe déjà.");
                return false;
            }
        }

        // 2. Vérifier la présence d'au moins un auteur
        if (auteurs == null || auteurs.isEmpty()) {
            System.out.println("Erreur : Le livre doit avoir au moins un auteur.");
            return false;
        }

        // 3. Vérifier que les auteurs demandés sont enregistrés et différents
        for (Auteur auteurDemande : auteurs) {
            if (auteurDemande == null || auteurDemande.getCode() == null || auteurDemande.getCode().trim().isEmpty()) {
                System.out.println("Erreur : Un auteur est invalide.");
                return false;
            }

            boolean auteurExiste = false;
            for (Auteur aArchive : archivage.getAuteurs()) {
                if (aArchive.getCode() != null && aArchive.getCode().equals(auteurDemande.getCode())) {
                    auteurExiste = true;
                    break;
                }
            }
            if (!auteurExiste) {
                System.out.println("Erreur : L'auteur avec le code '" + auteurDemande.getCode() + "' n'est pas enregistré dans le catalogue.");
                return false;
            }

            int nombreOccurrences = 0;
            for (Auteur autre : auteurs) {
                if (autre != null && autre.getCode() != null && autre.getCode().equals(auteurDemande.getCode())) {
                    nombreOccurrences++;
                }
            }
            if (nombreOccurrences > 1) {
                System.out.println("Erreur : L'auteur '" + auteurDemande.getCode() + "' est renseigné plusieurs fois.");
                return false;
            }
        }

        // 4. Vérifier les référentiels obligatoires
        if (livre.getEditeur() == null || rechercherEditeur(livre.getEditeur().getCode()) == null) {
            System.out.println("Erreur : L'éditeur du livre n'est pas enregistré dans le catalogue.");
            return false;
        }
        if (livre.getDomaine() == null || rechercherDomaine(livre.getDomaine().getCode()) == null) {
            System.out.println("Erreur : Le domaine du livre n'est pas enregistré dans le catalogue.");
            return false;
        }
        if (livre.getCaracteristique() == null || rechercherCaracteristique(livre.getCaracteristique().getCode()) == null) {
            System.out.println("Erreur : La caractéristique du livre n'est pas enregistrée dans le catalogue.");
            return false;
        }

        // 5. Rattacher les objets existants du référentiel
        livre.setEditeur(rechercherEditeur(livre.getEditeur().getCode()));
        livre.setDomaine(rechercherDomaine(livre.getDomaine().getCode()));
        livre.setCaracteristique(rechercherCaracteristique(livre.getCaracteristique().getCode()));

        // 6. Ajouter le livre dans getLivres()
        archivage.getLivres().add(livre);

        // 7. Ajouter un lien (Ecriture) par auteur dans getEcritures()
        for (Auteur auteur : auteurs) {
            // On retrouve l'objet Auteur complet depuis l'archivage pour être propre
            Auteur auteurComplet = rechercherAuteur(auteur.getCode());
            archivage.getEcritures().add(new Ecriture(livre, auteurComplet));
        }

        System.out.println(
                " Livre '" + livre.getTitre() + "' ajouté avec succès avec " + auteurs.size() + " auteur(s).");
        return true;
    }

    /**
     * Modification  d'un livre.
     * Le livre enregistré est modifié directement pour conserver ses références.
     */
    public void modifierLivre(Scanner sc, String isbn) {
        Livre livre = rechercherLivre(isbn);
        if (livre == null) {
            System.out.println(" Livre introuvable avec l'ISBN : " + isbn);
            return;
        }

        System.out.println("Modification du livre : " + livre.getTitre());
        livre.modifier(sc);
    }

    /**
     * Suppression d'un livre.
     * Règle : refuse si le livre a déjà été emprunté, même s'il a été rendu.
     */
    public boolean supprimerLivre(String isbn) {
        Livre livre = rechercherLivre(isbn);
        if (livre == null) {
            System.out.println(" Livre introuvable avec l'ISBN : " + isbn);
            return false;
        }

        // VÉRIFICATION DE LA RÈGLE MÉTIER : a-t-il déjà été emprunté ?
        boolean referenceDansHistorique = livre.estDejaEmprunte();
        if (!referenceDansHistorique) {
            for (Emprunt emprunt : archivage.getEmprunts()) {
                if (emprunt.getLivre() != null
                        && isbn.equals(emprunt.getLivre().getIsbn())) {
                    referenceDansHistorique = true;
                    break;
                }
            }
        }

        if (referenceDansHistorique) {
            System.out.println(" Suppression refusée : Le livre '" + livre.getTitre()
                    + "' a déjà été emprunté dans le passé. Il ne peut pas être supprimé du catalogue (règle d'archivage).");
            return false;
        }

        // 1. Supprimer tous les liens d'écriture associés à ce livre
        archivage.getEcritures().removeIf(ecriture -> ecriture.getLivre().getIsbn().equals(isbn));

        // 2. Supprimer le livre de la liste
        archivage.getLivres().removeIf(l -> l.getIsbn().equals(isbn));

        System.out.println("Livre supprimé avec succès.");
        return true;
    }

    // ==========================================
    // MÉTHODES UTILITAIRES DE RECHERCHE
    // ==========================================

    public Livre rechercherLivre(String isbn) {
        if (isbn == null) {
            return null;
        }
        for (Livre l : archivage.getLivres()) {
            if (l.getIsbn() != null && l.getIsbn().equals(isbn)) {
                return l;
            }
        }
        return null;
    }

    public Auteur rechercherAuteur(String code) {
        if (code == null) {
            return null;
        }
        for (Auteur a : archivage.getAuteurs()) {
            if (a.getCode() != null && a.getCode().equals(code)) {
                return a;
            }
        }
        return null;
    }

    public Editeur rechercherEditeur(String code) {
        if (code == null) {
            return null;
        }
        for (Editeur editeur : archivage.getEditeurs()) {
            if (editeur.getCode() != null && editeur.getCode().equals(code)) {
                return editeur;
            }
        }
        return null;
    }

    public Domaine rechercherDomaine(String code) {
        if (code == null) {
            return null;
        }
        for (Domaine domaine : archivage.getDomaines()) {
            if (domaine.getCode() != null && domaine.getCode().equals(code)) {
                return domaine;
            }
        }
        return null;
    }

    public Caracteristique rechercherCaracteristique(String code) {
        if (code == null) {
            return null;
        }
        for (Caracteristique caracteristique : archivage.getCaracteristiques()) {
            if (caracteristique.getCode() != null
                    && caracteristique.getCode().equals(code)) {
                return caracteristique;
            }
        }
        return null;
    }

    public List<Livre> listerLivres() {
        return archivage.getLivres();
    }

    
}
