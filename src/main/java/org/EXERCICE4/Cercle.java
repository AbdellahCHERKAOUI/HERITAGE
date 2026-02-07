package org.EXERCICE4;


public class Cercle extends Figure {

    // Attribut spécifique
    private double rayon;

    // Constante PI
    private static final double PI = Math.PI;

    /**
     * Constructeur
     * @param nom Nom du cercle
     * @param rayon Rayon du cercle (doit être positif)
     */
    public Cercle(String nom, double rayon) {
        super(nom);
        if (rayon <= 0) {
            throw new IllegalArgumentException("Le rayon doit être positif");
        }
        this.rayon = rayon;
    }

    // Getters et Setters
    public double getRayon() {
        return rayon;
    }

    public void setRayon(double rayon) {
        if (rayon <= 0) {
            throw new IllegalArgumentException("Le rayon doit être positif");
        }
        this.rayon = rayon;
    }

    /**
     * Calcule l'aire du cercle : π × r²
     */
    @Override
    public double calculerAire() {
        return PI * rayon * rayon;
    }

    /**
     * Calcule le périmètre (circonférence) du cercle : 2 × π × r
     */
    @Override
    public double calculerPerimetre() {
        return 2 * PI * rayon;
    }

    /**
     * Calcule le diamètre du cercle
     */
    public double calculerDiametre() {
        return 2 * rayon;
    }

    @Override
    public void afficherDetails() {
        super.afficherDetails();
        System.out.printf("  → Rayon: %.2f unités%n", rayon);
        System.out.printf("  → Diamètre: %.2f unités%n", calculerDiametre());
        System.out.println();
    }
}
