package org.EXERCICE5;


import java.util.ArrayList;

/**
 * Application principale de gestion de bibliothèque
 * Démonstration de l'utilisation des interfaces et du polymorphisme
 */
public class GestionBibliothequeApp {

    // Liste de tous les médias de la bibliothèque
    private static ArrayList<Empruntable> catalogue = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════╗");
        System.out.println("║      SYSTÈME DE GESTION DE BIBLIOTHÈQUE              ║");
        System.out.println("║         (Démonstration des Interfaces)               ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝\n");

        // Initialisation du catalogue
        initialiserCatalogue();

        // Affichage du catalogue
        afficherCatalogue();

        // Création des utilisateurs
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("           CRÉATION DES UTILISATEURS                   ");
        System.out.println("═══════════════════════════════════════════════════════\n");

        Utilisateur alice = new Utilisateur("Alice Martin", "USR001");
        Utilisateur bob = new Utilisateur("Bob Dupont", "USR002");

        System.out.println("✅ Utilisateurs créés: " + alice.getNom() + " et " + bob.getNom());

        // Scénario 1: Alice emprunte des livres
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         SCÉNARIO 1: ALICE EMPRUNTE DES LIVRES        ");
        System.out.println("═══════════════════════════════════════════════════════");

        Livre livre1 = (Livre) catalogue.get(0); // Le Petit Prince
        Livre livre2 = (Livre) catalogue.get(1); // 1984

        alice.emprunterObjet(livre1);
        alice.emprunterObjet(livre2);
        alice.afficherEmprunts();

        // Scénario 2: Bob emprunte un DVD
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         SCÉNARIO 2: BOB EMPRUNTE UN DVD              ");
        System.out.println("═══════════════════════════════════════════════════════");

        DVD dvd1 = (DVD) catalogue.get(4); // Inception

        bob.emprunterObjet(dvd1);
        bob.afficherEmprunts();

        // Scénario 3: Tentative d'emprunt d'un objet déjà emprunté
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("    SCÉNARIO 3: TENTATIVE D'EMPRIUNT DÉJÀ EMPRUNTÉ    ");
        System.out.println("═══════════════════════════════════════════════════════");

        bob.emprunterObjet(livre1); // Déjà emprunté par Alice

        // Scénario 4: Alice retourne un livre et emprunte un DVD
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("   SCÉNARIO 4: ALICE RETOURNE ET EMPRUNTE À NOUVEAU   ");
        System.out.println("═══════════════════════════════════════════════════════");

        alice.retournerObjet(livre1);

        DVD dvd2 = (DVD) catalogue.get(5); // The Dark Knight
        alice.emprunterObjet(dvd2);
        alice.afficherEmprunts();

        // Scénario 5: Utilisation du polymorphisme avec un tableau mixte
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("      SCÉNARIO 5: DÉMONSTRATION DU POLYMORPHISME      ");
        System.out.println("═══════════════════════════════════════════════════════");

        demonstrationPolymorphisme();

        // Scénario 6: Retour de tous les emprunts
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("         SCÉNARIO 6: RETOUR DE TOUS LES EMPRUNTS      ");
        System.out.println("═══════════════════════════════════════════════════════");

        alice.retournerTous();
        bob.retournerTous();

        // État final
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("                    ÉTAT FINAL                        ");
        System.out.println("═══════════════════════════════════════════════════════\n");

        afficherCatalogue();

        System.out.println("\n✅ Programme terminé avec succès !");
    }

    /**
     * Initialise le catalogue avec des livres et des DVD
     */
    private static void initialiserCatalogue() {
        System.out.println(">>> Initialisation du catalogue...");

        // Ajout de livres
        catalogue.add(new Livre("Le Petit Prince", "Antoine de Saint-Exupéry",
                "978-2-07-061275-8", 96));
        catalogue.add(new Livre("1984", "George Orwell",
                "978-0-452-28423-4", 328));
        catalogue.add(new Livre("L'Étranger", "Albert Camus",
                "978-2-07-036002-4", 185));
        catalogue.add(new Livre("Harry Potter à l'école des sorciers", "J.K. Rowling",
                "978-2-07-058462-8", 320));

        // Ajout de DVD
        catalogue.add(new DVD("Inception", "Christopher Nolan", 148, "Science-Fiction"));
        catalogue.add(new DVD("The Dark Knight", "Christopher Nolan", 152, "Action"));
        catalogue.add(new DVD("Pulp Fiction", "Quentin Tarantino", 154, "Crime"));
        catalogue.add(new DVD("Le Voyage de Chihiro", "Hayao Miyazaki", 125, "Animation"));

        System.out.println("✅ " + catalogue.size() + " médias ajoutés au catalogue.\n");
    }

    /**
     * Affiche tous les médias du catalogue avec leurs détails
     */
    private static void afficherCatalogue() {
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("              CATALOGUE DE LA BIBLIOTHÈQUE            ");
        System.out.println("═══════════════════════════════════════════════════════\n");

        System.out.println("📚 LIVRES:");
        System.out.println("───────────────────────────────────────────────────────");
        for (Empruntable media : catalogue) {
            if (media instanceof Livre) {
                ((Livre) media).afficherDetails();
            }
        }

        System.out.println("\n📀 DVD:");
        System.out.println("───────────────────────────────────────────────────────");
        for (Empruntable media : catalogue) {
            if (media instanceof DVD) {
                ((DVD) media).afficherDetails();
            }
        }
    }

    /**
     * Démonstration du polymorphisme avec l'interface Empruntable
     */
    private static void demonstrationPolymorphisme() {
        System.out.println("Création d'un tableau mixte de médias...");

        // Tableau polymorphe contenant différents types
        Empruntable[] mediasMixtes = new Empruntable[4];
        mediasMixtes[0] = new Livre("Clean Code", "Robert C. Martin", "978-0-13-235088-4", 464);
        mediasMixtes[1] = new DVD("Interstellar", "Christopher Nolan", 169, "Science-Fiction");
        mediasMixtes[2] = new Livre("Design Patterns", "Gang of Four", "978-0-201-63361-0", 395);
        mediasMixtes[3] = new DVD("Matrix", "Lana et Lilly Wachowski", 136, "Science-Fiction");

        System.out.println("\nParcours du tableau avec appel polymorphique:");
        System.out.println("───────────────────────────────────────────────────────");

        double dureeTotaleDVD = 0;
        int nombrePagesTotal = 0;

        for (Empruntable media : mediasMixtes) {
            // Appel polymorphique - le type réel détermine le comportement
            System.out.println("\nTraitement: " + media.getTitre());
            System.out.println("Type réel: " + media.getClass().getSimpleName());
            System.out.println("Est emprunté? " + (media.estEmprunte() ? "Oui" : "Non"));

            // Utilisation de instanceof pour accéder aux méthodes spécifiques
            if (media instanceof Livre) {
                Livre livre = (Livre) media;
                nombrePagesTotal += livre.getNombrePages();
                System.out.println("Spécifique: " + livre.getNombrePages() + " pages");
            } else if (media instanceof DVD) {
                DVD dvd = (DVD) media;
                dureeTotaleDVD += dvd.getDureeMinutes();
                System.out.println("Spécifique: " + dvd.getDureeFormatee());
            }

            // Emprunt via l'interface
            media.emprunter();
        }

        System.out.println("\n───────────────────────────────────────────────────────");
        System.out.println("Statistiques du tableau mixte:");
        System.out.println("  • Nombre total de pages (livres): " + nombrePagesTotal);
        System.out.println("  • Durée totale des DVD: " + (dureeTotaleDVD / 60) + "h" +
                ((int)dureeTotaleDVD % 60) + "min");
    }
}