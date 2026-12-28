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
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/** Module : Hayoub. Les règles globales sont dans les classes de gestion. */
public abstract class Adherent extends Personne {
    private int id;
    private LocalDate dateInscription;
    DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    String saisie;
    private boolean actif = true;
    boolean t = false;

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
     super.saisir(scanner);
     
        while(t != true){
            System.out.print("Entrez une date (jj/mm/aaaa): ");
             saisie = scanner.nextLine();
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
        super.afficher();
        System.out.println(" et inscript le "+ dateInscription);
    }

    @Override
    public void modifier(Scanner sc) {
        super.modifier(sc);
        System.out.print("La date d'inscription actuel est : " + dateInscription  + ". Saisir la nouvelle date : ");
        while(t != true){
            System.out.print("Entrez une date (jj/mm/aaaa): ");
             saisie = sc.nextLine();
            try{
               LocalDate nouvelleDate = LocalDate.parse(saisie, format);
               System.out.println("Date enregistrée : " + dateInscription);        
        t = true;
            } catch (DateTimeParseException e) {
                System.out.println("Format invalide. Veuillez réessayer (ex: 25/12/2026).");
            }
        
    }
        
    }
}
 
