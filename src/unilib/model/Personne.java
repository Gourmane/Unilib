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

import java.util.Scanner;

/** Module : Équipe (contrat commun). Les règles globales sont dans les classes de gestion. */
public abstract class Personne {
    protected String nom;
    protected String prenom;
    protected String email;

    protected Personne() {
    }

    protected Personne(String nom, String prenom, String email) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void saisir(Scanner scanner) {
        boolean t = false;
        while(t!=true){
            try{
                System.out.println("Saisir le nom: ");
                nom = scanner.nextLine();
                t = true;        
                }
                catch(Exception E2){
                    System.out.println("Error 404");
                    scanner.nextLine();
                    t = false;
                }
            }
        t = false;
        while(t != true){
            try{
                System.out.println("Saisir le prenom: ");
                prenom = scanner.nextLine();
                t = true;
                }
                catch(Exception E3){
                    System.out.println("Error 404");
                    scanner.nextLine();
                    t = false;
                }
        
    }
        t = false;
        while(t != true){
            try{
            System.out.println("Saisir l'email: ");
            email = scanner.nextLine();
            t = true;
                }
                catch(Exception E3){
                    System.out.println("Error 404");
                    scanner.nextLine();
                    t = false;
                }
        
    }
    }

    public void afficher() {
        System.out.println("M. " + nom +prenom+" posedant pour email "+email);
    }

    public void modifier(Scanner sc) {
        System.out.println("--- Modification des informations personnelles ---");
        System.out.println("(Laissez le champ vide pour conserver la valeur actuelle)");
        
        System.out.print("Le nom actuel : " + nom + ". Saisir le nouveau nom:  ");
        String nouveauNom = sc.nextLine().trim();
        if (!nouveauNom.isEmpty()) {
            nom = nouveauNom; // On n'écrase que si ce n'est pas vide
        }

        System.out.print("Le prénom actuel est : " + prenom + ". Saisir le nouveau prénom : ");
        String nouveauPrenom = sc.nextLine().trim();
        if (!nouveauPrenom.isEmpty()) {
            prenom = nouveauPrenom;
        }

        System.out.print("L'email actuel est : " + email + ". Saisir le nouveau email : ");
        String nouveauEmail = sc.nextLine().trim();
        if (!nouveauEmail.isEmpty()) {
            email = nouveauEmail;
        }
        System.out.println("--- Modifications enregistrées avec succès. ---");
    }
    
}
