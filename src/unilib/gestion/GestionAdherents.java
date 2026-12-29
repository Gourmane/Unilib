/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package unilib.gestion;

/**
 *
 * @author Ouatt
 */

import java.util.*;
import java.util.List;
import java.util.Objects;
import UniLib.Archivage;
import java.util.Scanner;
import unilib.model.*;

/** Responsable : Hayoub. Règles métier et opérations sur les collections. */
public class GestionAdherents {
    private final Archivage archivage;

    public GestionAdherents(Archivage archivage) {
        this.archivage = Objects.requireNonNull(archivage);
    }

    public void ajouterAdherent(Adherent a) {
       if(a!=null){
           this.archivage.getAdherents().add(a);
       }
           
    }

    public void modifierAdherent(int id, Scanner sc) {
        for(Adherent a: archivage.getAdherents()){
            if(a.getId() == id){
                a.modifier(sc);
                System.out.println("Reussir");
            }
        }
        System.out.println("Echouer");
    }

    public void supprimerAdherent(int id) {
        boolean Supprime = archivage.getAdherents().removeIf(a -> a.getId() == id);
    
    if (Supprime) {
        System.out.println("Adhérent supprimé avec succès.");
    } else {
        System.out.println("Échec : aucun adhérent trouvé avec l'ID " + id);
      }
    }

    public Adherent rechercherAdherent(int id) {
        for (Adherent a : archivage.getAdherents()) {
        if (a.getId() == id) {
            return a; 
        }
       }
      return null;
    }
    
    public List<Adherent> rechercherParNom(String nom) {
         List<Adherent> resultats = new ArrayList<>();
    if (nom == null || nom.trim().isEmpty()) {
        return resultats;
    }

    String recherche = nom.trim().toLowerCase();
    for (Adherent a : archivage.getAdherents()) {
        if (a.getNom() != null && a.getNom().toLowerCase().contains(recherche)) {
            resultats.add(a);
        }
      }
      return resultats;
    }

    public List<Adherent> listerAdherents() {
        return Collections.unmodifiableList(archivage.getAdherents());
    }

    public List<Adherent> filtrerAdherents(String type) {
        List<Adherent> resultats = new ArrayList<>();
    if (type == null || type.trim().isEmpty()) {
        return resultats;
    }

    String typeRecherche = type.trim();
    for (Adherent a : archivage.getAdherents()) {
        if (a.getClass().getSimpleName().equalsIgnoreCase(typeRecherche)) {
            resultats.add(a);
        }
     }
      return resultats;
    }
}
