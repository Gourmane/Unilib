/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package unilib.model;

/**
 *
 * @author Ouatt
 */

import java.time.LocalDate;
import java.util.Scanner;


/** Module : Hayoub. Les règles globales sont dans les classes de gestion. */
public class Etudiant extends Adherent {
    private String cne;
    private String filiere;

    public Etudiant() {
    }

    public Etudiant(String nom, String prenom, String email, int id, LocalDate dateInscription, boolean actif, String cne, String filiere) {
        super(nom, prenom, email, id, dateInscription, actif);
        this.cne = cne;
        this.filiere = filiere;
    }

    public String getCne() {
        return cne;
    }

    // Identifiant : ne pas le modifier une fois l’objet enregistré.
    public void setCne(String cne) {
        this.cne = cne;
    }

    public String getFiliere() {
        return filiere;
    }

    public void setFiliere(String filiere) {
        this.filiere = filiere;
    }

    @Override
    public void saisir(Scanner scanner) {
        super.saisir(scanner);
 
        System.out.println("Saisir le cne: ");
        cne = scanner.nextLine().trim();
        while(cne.isEmpty()){
            System.out.println("Vous avez oublie de saisir une valeur");
            cne = scanner.nextLine().trim();
        }
        
        System.out.println("Saisir la filiere: ");
        filiere = scanner.nextLine();
       while(filiere.isEmpty()){
            System.out.println("Vous avez oublie de saisir une valeur");
            filiere = scanner.nextLine().trim();
        }
        
    }

    @Override
    public void afficher() {
        super.afficher();
       System.out.println(" .Etudiant en "+ filiere +" possedant "+ cne);
    }

    @Override
    public void modifier(Scanner sc) {
         super.modifier(sc);
         System.out.print("La filiere actuel est : " + filiere  + ". Saisir la nouvelle filiere : ");
        String nouvelleFiliere = sc.nextLine().trim();
        if (!nouvelleFiliere.isEmpty()) {
            filiere = nouvelleFiliere;
        }
        System.out.print("Le cne actuel est : " + cne  + ". Saisir le nouveau cne  : ");
        String nouveauCne = sc.nextLine().trim();
        if (!nouveauCne.isEmpty()) {
            cne = nouveauCne;
        }
         
    }
   
}
