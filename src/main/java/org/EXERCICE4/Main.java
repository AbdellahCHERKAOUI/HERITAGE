package org.EXERCICE4;


import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {


        // Création d'une liste polymorphe de figures
        ArrayList<Figure> figures = new ArrayList<>();

        try {
            // 1. Création des objets Cercle
            System.out.println(">>> Création des cercles...");
            Cercle cercle1 = new Cercle("Cercle Unité", 1.0);
            Cercle cercle2 = new Cercle("Grand Cercle", 5.0);

            figures.add(cercle1);
            figures.add(cercle2);

            // 2. Création des objets Rectangle
            System.out.println(">>> Création des rectangles...");
            Rectangle rectangle1 = new Rectangle("Rectangle Standard", 4.0, 3.0);
            Rectangle rectangle2 = new Rectangle("Carré Parfait", 5.0, 5.0);
            Rectangle rectangle3 = new Rectangle("Rectangle Allongé", 10.0, 2.0);

            figures.add(rectangle1);
            figures.add(rectangle2);
            figures.add(rectangle3);

            // 3. Création des objets Triangle (bonus)
            System.out.println(">>> Création des triangles...");
            Triangle triangle1 = new Triangle("Triangle Équilatéral", 3.0, 3.0, 3.0);
            Triangle triangle2 = new Triangle("Triangle Rectangle", 3.0, 4.0, 5.0);
            Triangle triangle3 = new Triangle("Triangle Scalène", 4.0, 5.0, 6.0);

            figures.add(triangle1);
            figures.add(triangle2);
            figures.add(triangle3);

            System.out.println("\n✅ Toutes les figures ont été créées avec succès !\n");

            // Affichage des détails de chaque figure (polymorphisme)
            System.out.println("═══════════════════════════════════════════════════════");
            System.out.println("           AFFICHAGE DES DÉTAILS DES FIGURES           ");
            System.out.println("═══════════════════════════════════════════════════════\n");

            for (Figure figure : figures) {
                figure.afficherDetails();
            }

            // Démonstration du polymorphisme avec calculs
            System.out.println("═══════════════════════════════════════════════════════");
            System.out.println("              CALCULS POLYMORPHIQUES                   ");
            System.out.println("═══════════════════════════════════════════════════════\n");

            calculerTotalAires(figures);
            calculerTotalPerimetres(figures);

            // Test de modification
            System.out.println("═══════════════════════════════════════════════════════");
            System.out.println("           TEST DE MODIFICATION D'UNE FIGURE           ");
            System.out.println("═══════════════════════════════════════════════════════\n");

            System.out.println("Avant modification du cercle 1:");
            cercle1.afficherDetails();

            cercle1.setRayon(2.0);
            System.out.println("Après modification (rayon = 2.0):");
            cercle1.afficherDetails();

        } catch (IllegalArgumentException e) {
            System.err.println("Erreur lors de la création d'une figure: " + e.getMessage());
        }

        // Test de gestion d'erreur
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("           TEST DE GESTION DES ERREURS                 ");
        System.out.println("═══════════════════════════════════════════════════════\n");

        testErreurs();
    }

    /**
     * Calcule la somme des aires de toutes les figures
     * Démonstration du polymorphisme : on appelle calculerAire() sans savoir
     * quel type de figure c'est
     */
    public static void calculerTotalAires(ArrayList<Figure> figures) {
        double totalAire = 0;
        System.out.println("Calcul des aires individuelles:");

        for (Figure figure : figures) {
            double aire = figure.calculerAire();
            totalAire += aire;
            System.out.printf("  %-20s: %10.2f unités²%n", figure.getNom(), aire);
        }

        System.out.printf("%nAire totale de toutes les figures: %.2f unités²%n%n", totalAire);
    }

    /**
     * Calcule la somme des périmètres de toutes les figures
     */
    public static void calculerTotalPerimetres(ArrayList<Figure> figures) {
        double totalPerimetre = 0;
        System.out.println("Calcul des périmètres individuels:");

        for (Figure figure : figures) {
            double perimetre = figure.calculerPerimetre();
            totalPerimetre += perimetre;
            System.out.printf("  %-20s: %10.2f unités%n", figure.getNom(), perimetre);
        }

        System.out.printf("%nPérimètre total de toutes les figures: %.2f unités%n%n", totalPerimetre);
    }

    /**
     * Teste la gestion des erreurs avec des valeurs invalides
     */
    public static void testErreurs() {
        try {
            System.out.println("Tentative de création d'un cercle avec rayon négatif...");
            Cercle cercleInvalide = new Cercle("Invalide", -5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Erreur capturée: " + e.getMessage());
        }

        try {
            System.out.println("\nTentative de création d'un triangle invalide...");
            Triangle triangleInvalide = new Triangle("Invalide", 1.0, 2.0, 10.0);
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Erreur capturée: " + e.getMessage());
        }
    }
}
