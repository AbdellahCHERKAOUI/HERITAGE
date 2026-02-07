package org.EXERCICE4;


public class Rectangle extends Figure {

    // Attributs spécifiques
    private double longueur;
    private double largeur;

    /**
     * Constructeur
     * @param nom Nom du rectangle
     * @param longueur Longueur (doit être positive)
     * @param largeur Largeur (doit être positive)
     */
    public Rectangle(String nom, double longueur, double largeur) {
        super(nom);
        if (longueur <= 0 || largeur <= 0) {
            throw new IllegalArgumentException("Les dimensions doivent être positives");
        }
        this.longueur = longueur;
        this.largeur = largeur;
    }

    // Getters et Setters
    public double getLongueur() {
        return longueur;
    }

    public void setLongueur(double longueur) {
        if (longueur <= 0) {
            throw new IllegalArgumentException("La longueur doit être positive");
        }
        this.longueur = longueur;
    }

    public double getLargeur() {
        return largeur;
    }

    public void setLargeur(double largeur) {
        if (largeur <= 0) {
            throw new IllegalArgumentException("La largeur doit être positive");
        }
        this.largeur = largeur;
    }

    /**
     * Calcule l'aire du rectangle : longueur × largeur
     */
    @Override
    public double calculerAire() {
        return longueur * largeur;
    }

    /**
     * Calcule le périmètre du rectangle : 2 × (longueur + largeur)
     */
    @Override
    public double calculerPerimetre() {
        return 2 * (longueur + largeur);
    }

    /**
     * Vérifie si le rectangle est un carré
     */
    public boolean estCarre() {
        return longueur == largeur;
    }

    /**
     * Calcule la diagonale du rectangle : √(longueur² + largeur²)
     */
    public double calculerDiagonale() {
        return Math.sqrt(longueur * longueur + largeur * largeur);
    }

    @Override
    public void afficherDetails() {
        super.afficherDetails();
        System.out.printf("  → Longueur: %.2f unités%n", longueur);
        System.out.printf("  → Largeur: %.2f unités%n", largeur);
        System.out.printf("  → Diagonale: %.2f unités%n", calculerDiagonale());
        if (estCarre()) {
            System.out.println("  → C'est un carré !");
        }
        System.out.println();
    }
}
