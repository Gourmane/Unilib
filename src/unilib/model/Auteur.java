package unilib.model;

import java.util.Scanner;

public class Auteur extends Personne {
    private String code;

    public Auteur() {
    }

    public Auteur(String nom, String prenom, String email, String code) {
        super(nom, prenom, email);
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    // Identifiant : ne pas le modifier une fois l’objet enregistré.
    public void setCode(String code) {
        this.code = code; 
    }

    @Override
    public void saisir(Scanner sc) {
        super.saisir(sc);
        System.out.println("Saisir le code :");
        code = sc.nextLine().trim();
        while (code.isEmpty()) {
            System.out.print("Le code ne peut pas être vide. Veuillez le ressaisir : ");
            code = sc.nextLine().trim();
        }
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Le code de cet auteur est " + code);
    }

    @Override
    public void modifier(Scanner sc) {
        super.modifier(sc);
    }
}