package unilib.model;

import java.util.Scanner;

public class Editeur {
    private String code;
    private String nom;
    private String adresse;

    public Editeur() {
    }

    public Editeur(String code, String nom, String adresse) {
        this.code = code;
        this.nom = nom;
        this.adresse = adresse;
    }

    public String getCode() {
        return code;
    }

    // Identifiant : ne pas le modifier une fois l’objet enregistré.
    public void setCode(String code) {
        this.code = code;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void saisir(Scanner sc) {
    
        System.out.println("Saisir le code :");
        code = sc.nextLine().trim();
        while (code.isEmpty()) {
            System.out.print("Le code ne peut pas être vide. Veuillez le ressaisir : ");
            code = sc.nextLine().trim();
        }

        System.out.println("Saisir le nom :");
        nom = sc.nextLine().trim();
        System.out.println("Saisir l'adresse :");
        adresse = sc.nextLine().trim();
          
    }

    public void afficher() {
        System.out.println("Le code  de cet editeur est :" + code);
        System.out.println("Le nom  de cet editeur est :" + nom);
        System.out.println("L'adresse  de cet editeur est :" + adresse);
    }

    public void modifier(Scanner sc) {
        System.out.println("--- Modification de l'Editeur ---");
        System.out.println("(Laissez le champ vide pour conserver la valeur actuelle)");

        System.out.println("Le nom actuel est " + nom + ". Saissir le nouveau nom :");
        String nouveauNom = sc.nextLine().trim();
        if(!nouveauNom.isEmpty()){
            nom = nouveauNom; 
        }

        System.out.println("L'adresse actuelle est " + adresse + ". Saissir la nouvelle adresse :");
        String nouvelAdresse = sc.nextLine().trim();
        if(!nouvelAdresse.isEmpty()){
            adresse = nouvelAdresse; 
        }
        System.out.println("--- Modifications enrégistrées avec succès ---");

    }
}
