package unilib.model;

import java.util.Scanner;

/** Module : Nahoua. Les règles globales sont dans les classes de gestion. */
public class Caracteristique {
    private String code;
    private String libelle;
    private String description;

    public Caracteristique() {
    }

    public Caracteristique(String code, String libelle, String description) {
        this.code = code;
        this.libelle = libelle;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    // Identifiant : ne pas le modifier une fois l’objet enregistré.
    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void saisir(Scanner sc) {
        System.out.println("Saisir le code :");
        code = sc.nextLine().trim();
        while (code.isEmpty()) {
            System.out.print("Le code ne peut pas être vide. Veuillez le ressaisir : ");
            code = sc.nextLine().trim();
        }

        System.out.println("Saisir le libelle de la caractéristique :");
        libelle = sc.nextLine().trim();
        System.out.println("Saisir la description de la caractéristique :");
        description = sc.nextLine().trim();
       
    }

    public void afficher() {
        System.out.print("\nDétails de la caractéristique");
        System.out.print("Le code de la caractéristique est :" + code);
        System.out.print("Le libelle de la caractéristique est :" + libelle);
        System.out.print("La description de la caractéristique est :" + description);
        
    }

    public void modifier(Scanner sc) {
        System.out.println("--- Modification de la Caractéristique ---");
        System.out.println("(Laissez le champ vide pour conserver la valeur actuelle)");

        System.out.print("Le libelle actuel est " + libelle + ". Saisir le nouveau libelle : ");
        String nouveauLibelle = sc.nextLine().trim();
        if(!nouveauLibelle.isEmpty()){
            libelle = nouveauLibelle;
        }
        
        System.out.print("La description actuelle est " + description + ". Saisir la nouvelle description : ");
        String nouvelleDescription = sc.nextLine().trim();
        if(!nouvelleDescription.isEmpty()){
            description = nouvelleDescription;
        }
        System.out.println("--- Modifications enrégistrées avec succès ---");
    }
}
