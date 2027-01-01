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
public class Professeur extends Adherent {
    private String matricule;
    private String matiere;
    

    public Professeur() {
    }

    public Professeur(String nom, String prenom, String email, int id, LocalDate dateInscription, boolean actif, String matricule, String matiere) {
        super(nom, prenom, email, id, dateInscription, actif);
        this.matricule = matricule;
        this.matiere = matiere;
    }

    public String getMatricule() {
        return matricule;
    }

    // Identifiant : ne pas le modifier une fois l’objet enregistré.
    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getMatiere() {
        return matiere;
    }

    public void setMatiere(String matiere) {
        this.matiere = matiere;
    }

    @Override
    public void saisir(Scanner scanner) {
        super.saisir(scanner);
        
        System.out.println("Saisir le matricule: ");
        matricule = scanner.nextLine().trim();
        while(matricule.isEmpty()){
            System.out.println("Vous avez oublie de saisir une valeur");
            matricule = scanner.nextLine().trim();
        }      
           
       
        System.out.println("Saisir la matiere: ");
        matiere = scanner.nextLine().trim();
        while(matiere.isEmpty()){
            System.out.println("Vous avez oublie de saisir une valeur");
            matiere = scanner.nextLine().trim();
        }
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println(" .Professeur en "+ matiere +" possedant "+ matricule);
    }

    @Override
    public void modifier(Scanner sc) {
        super.modifier(sc);
         System.out.print("La matiere actuel est : " + matiere  + ". Saisir la nouvelle matiere : ");
        String nouvelleMatiere = sc.nextLine().trim();
        if (!nouvelleMatiere.isEmpty()) {
            matiere = nouvelleMatiere;
        }
        System.out.print("Le matricule actuel est : " + matricule  + ". Saisir le nouveau matricule  : ");
        String nouveauMatricule = sc.nextLine().trim();
        if (!nouveauMatricule.isEmpty()) {
            matricule = nouveauMatricule;
        }
    }
  }

