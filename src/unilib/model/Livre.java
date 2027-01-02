package unilib.model;

import java.util.Scanner;

/** Module : Nahoua. Les règles globales sont dans les classes de gestion. */
public class Livre {
    private String isbn;
    private String titre;
    private Editeur editeur;
    private Domaine domaine;
    private Caracteristique caracteristique;
    private boolean disponible = true;
    private boolean actif = true;
    private boolean dejaEmprunte = false;

    public Livre() {
    }

    public Livre(String isbn, String titre, Editeur editeur, Domaine domaine, Caracteristique caracteristique, boolean disponible, boolean actif) {
        this.isbn = isbn;
        this.titre = titre;
        this.editeur = editeur;
        this.domaine = domaine;
        this.caracteristique = caracteristique;
        this.disponible = disponible;
        this.actif = actif;
    }

    public String getIsbn() {
        return isbn;
    }

    // Identifiant : ne pas le modifier une fois l’objet enregistré.
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public Editeur getEditeur() {
        return editeur;
    }

    public void setEditeur(Editeur editeur) {
        this.editeur = editeur;
    }

    public Domaine getDomaine() {
        return domaine;
    }

    public void setDomaine(Domaine domaine) {
        this.domaine = domaine;
    }

    public Caracteristique getCaracteristique() {
        return caracteristique;
    }

    public void setCaracteristique(Caracteristique caracteristique) {
        this.caracteristique = caracteristique;
    }

    public boolean estDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public boolean estActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }

      public boolean estDejaEmprunte() {
        return dejaEmprunte;
    }

    //  méthode qui sera appelée quand quelqu'un emprunte le livre
    public void marquerCommeEmprunte() {
        dejaEmprunte = true;
        disponible = false;
    }

    // Quand on le rend, il redevient disponible, mais dejaEmprunte reste true à jamais
    public void marquerCommeRendu() {
        disponible = true;
    }
    // Méthode de lecture des booléens
    private Boolean lireBoolean(Scanner sc, String message){
        while (true) {
            System.out.println(message + " (o/n) : ");
            String reponse = sc.nextLine().trim().toLowerCase();
            if(reponse.equals("o") || reponse.equals("oui")){
                return true;
            } else if(reponse.equals("n") || reponse.equals("non")){
                return false;

            }
            System.out.println("Réponse invalide. Veuillez saisir 'o' ou 'n'.");  
        }   

    }


    public void saisir(Scanner sc) {
        System.out.println("--- Saisie du Livre ---");
        
        System.out.println("Saisir l'ISBN du livre :");
        isbn = sc.nextLine();    
         
        System.out.println("Saisir le titre du livre :");
        titre = sc.nextLine();
                
        editeur = new Editeur();
        System.out.println("\n--- Informations Editeur ---");
        editeur.saisir(sc);

        System.out.println("\n--- Informations Domaine ---");
        domaine = new Domaine();
        domaine.saisir(sc);

        System.out.println("\n--- Informations Caractéristique ---");
        caracteristique = new Caracteristique();
        caracteristique.saisir(sc);

        // Saisie de la disponibilité et de l'état
        disponible = lireBoolean(sc, "Le livre est-il disponible ?");
        actif = lireBoolean(sc, "Le livre est-il acif ?");
        
    }

    public void afficher() {
        System.out.println("\nDétails du livre ");
        System.out.println("L ISBN de ce livre est : " + isbn);
        System.out.println("Le titre de ce livre est : " + titre);

        if(editeur != null){
            System.out.println("L'editeur ce livre est : " + editeur.getNom());
        }
        if (domaine != null) {
            System.out.println("Le domaine de ce livre est : " + domaine.getLibelle());
        }
        if(caracteristique != null){
            System.out.println("La  caractéristique de ce livre est : " + caracteristique.getLibelle());
        }
        
        //Affichage des etats du livre
        System.out.println("Disponibilité : " + (disponible  ? "Livre disponible" : "Livre nom disponible"));
        System.out.println("État : " + (actif  ? "Livre actif " : "Livre non  actif "));
        System.out.println("-----------------------------------------------\n");
        
    }

    public void modifier(Scanner sc) {
        System.out.println("--- Modification du Livre ---");
        System.out.println("(Laissez le champ vide pour conserver la valeur actuelle)");

        System.out.print("Le titre actuel : " + titre + ". Saisir le nouveau titre : ");
        String nouveauTitre = sc.nextLine().trim();
        if(!nouveauTitre.isEmpty()){
            titre = nouveauTitre;
        }

        System.out.println("Disponibilité : " + (disponible  ? "Livre disponible" : "Livre nom disponible"));
        System.out.println("État : " + (actif  ? "Livre actif " : "Livre non  actif "));

        System.out.println("--- Modifications enrégistrées avec succès ---");
        
    }
}
