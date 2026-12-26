package unilib;

import java.util.Scanner;
import unilib.gestion.GestionAdherents;
import unilib.gestion.GestionCatalogue;
import unilib.gestion.GestionEmprunts;

/** Responsable : Mostafa. Navigation et intégration des menus console. */
public class Main {
    // Une seule instance de chaque objet pour toute l'application.
    private static final Scanner scanner = new Scanner(System.in);
    private static final Archivage archivage = new Archivage();
    private static final GestionAdherents gestionAdherents = new GestionAdherents(archivage);
    private static final GestionCatalogue gestionCatalogue = new GestionCatalogue(archivage);
    private static final GestionEmprunts gestionEmprunts = new GestionEmprunts(archivage);

    public static void main(String[] args) {
        System.out.println("Bienvenue dans UniLib (squelette du projet)");
        menuPrincipal();
        scanner.close();
    }

    private static void menuPrincipal() {
        while (true) {
            System.out.println("\n--- Menu principal ---");
            System.out.println("1. Adhérents");
            System.out.println("2. Catalogue");
            System.out.println("3. Emprunts");
            System.out.println("4. Statistiques");
            System.out.println("5. Sauvegarder");
            System.out.println("6. Charger");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            if (!scanner.hasNextLine()) {
                return;
            }
            String choix = scanner.nextLine().trim();
            try {
                switch (choix) {
                    case "1": menuAdherents(); break;
                    case "2": menuCatalogue(); break;
                    case "3": menuEmprunts(); break;
                    case "4": afficherStatistiques(); break;
                    case "5": archivage.sauvegarder(); break;
                    case "6": archivage.charger(); break;
                    case "0": return;
                    default: System.out.println("Choix invalide.");
                }
            } catch (UnsupportedOperationException e) {
                // Affiche les TODO pendant le développement, sans prétendre réussir.
                System.out.println(e.getMessage());
            }
        }
    }

    private static void menuAdherents() {
        // TODO : intégrer les fonctionnalités de Hayoub.
        System.out.println("Module adhérents : à implémenter.");
    }

    private static void menuCatalogue() {
        // TODO : intégrer les sous-menus et fonctionnalités de Nahoua.
        System.out.println("Module catalogue : à implémenter.");
    }

    private static void menuLivres() {
        // TODO : appeler GestionCatalogue.
        System.out.println("Menu livres : à implémenter.");
    }

    private static void menuDomaines() {
        System.out.println("Menu domaines : à implémenter.");
    }

    private static void menuCaracteristiques() {
        System.out.println("Menu caractéristiques : à implémenter.");
    }

    private static void menuAuteurs() {
        System.out.println("Menu auteurs : à implémenter.");
    }

    private static void menuEditeurs() {
        System.out.println("Menu éditeurs : à implémenter.");
    }

    private static void menuEmprunts() {
        // TODO : développer le menu des emprunts et retours.
        System.out.println("Module emprunts : à implémenter.");
    }

    private static void afficherStatistiques() {
        // TODO : afficher les résultats de gestionEmprunts.statistiques().
        System.out.println("Statistiques : à implémenter.");
    }
}
