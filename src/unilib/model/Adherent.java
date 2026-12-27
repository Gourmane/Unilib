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
import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/** Module : Hayoub. Les règles globales sont dans les classes de gestion. */
public abstract class Adherent extends Personne {
    private int id;
    private LocalDate dateInscription;
    private boolean actif = true;

    protected Adherent() {
    }

    protected Adherent(String nom, String prenom, String email, int id, LocalDate dateInscription, boolean actif) {
        super(nom, prenom, email);
        this.id = id;
        this.dateInscription = dateInscription;
        this.actif = actif;
    }

    public int getId() {
        return id;
    }

    // Identifiant : ne pas le modifier une fois l’objet enregistré.
    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDateInscription() {
        return dateInscription;
    }

    public void setDateInscription(LocalDate dateInscription) {
        this.dateInscription = dateInscription;
    }

    public boolean estActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }

    @Override
    public void saisir(Scanner scanner) {
        boolean t = false;
        while(t!=true){
            try{
        System.out.println("Saisir le nom: ");
        super.nom = scanner.nextLine();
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
        super.prenom = scanner.nextLine();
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
        super.email = scanner.nextLine();
        t = true;
            }
            catch(Exception E3){
                System.out.println("Error 404");
                scanner.nextLine();
                t = false;
            }
        
    }
        t = false;
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        while(t != true){
            System.out.print("Entrez une date (jj/mm/aaaa): ");
            String saisie = scanner.nextLine();
            try{
         dateInscription = LocalDate.parse(saisie, format);
         System.out.println("Date enregistrée : " + dateInscription);        
        t = true;
            } catch (DateTimeParseException e) {
                System.out.println("Format invalide. Veuillez réessayer (ex: 25/12/2026).");
            }
        
    }
   }

    @Override
    public void afficher() {
        System.out.println("M. "+super.nom+ super.prenom+" posedant pour email "+super.email+" et inscript le "+ dateInscription);
    }

    @Override
    public void modifier(Scanner scanner, List<Adherent> liste, int id, String nouveauNom) {
         for (Adherent u : liste) {
        if (u.getId() == id) {
            u.setNom(nouveauNom); 
           System.out.println("Reussi");
        }
    }
    System.out.println("Echoue");
       
    }
}
