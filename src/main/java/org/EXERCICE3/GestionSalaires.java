package org.EXERCICE3;

public class GestionSalaires {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║    SYSTÈME DE GESTION DES SALAIRES - ENTREPRISE IT     ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();

        // Création d'un ingénieur
        Ingenieur ingenieur = new Ingenieur(
                "Dubois",
                "Sophie",
                "sophie.dubois@entreprise.com",
                "06 12 34 56 78",
                45000.00,
                "Développement Java"
        );

        // Création d'un manager
        Manager manager = new Manager(
                "Leroy",
                "Marc",
                "marc.leroy@entreprise.com",
                "06 98 76 54 32",
                65000.00,
                "Département Développement"
        );

        // Affichage des informations de l'ingénieur
        System.out.println("📋 INFORMATIONS DE L'INGÉNIEUR");
        System.out.println("────────────────────────────────────────────────────────");
        ingenieur.afficherInformations();

        // Calcul détaillé pour l'ingénieur
        System.out.println("Détail calcul: " + ingenieur.getSalaire() + " € × 1.15 = "
                + ingenieur.calculerSalaire() + " €");
        System.out.println();

        // Affichage des informations du manager
        System.out.println("📋 INFORMATIONS DU MANAGER");
        System.out.println("────────────────────────────────────────────────────────");
        manager.afficherInformations();

        // Calcul détaillé pour le manager
        System.out.println("Détail calcul: " + manager.getSalaire() + " € × 1.20 = "
                + manager.calculerSalaire() + " €");
        System.out.println();


    }
}