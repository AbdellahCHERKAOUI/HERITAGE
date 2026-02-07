package org.EXERCICE4;


public class Triangle extends Figure {

    // Attributs spécifiques : trois côtés
    private double coteA;
    private double coteB;
    private double coteC;

    /**
     * Constructeur
     * @param nom Nom du triangle
     * @param coteA Premier côté
     * @param coteB Deuxième côté
     * @param coteC Troisième côté
     */
    public Triangle(String nom, double coteA, double coteB, double coteC) {
        super(nom);
        // Vérification de l'inégalité triangulaire
        if (coteA <= 0 || coteB <= 0 || coteC <= 0) {
            throw new IllegalArgumentException("Les côtés doivent être positifs");
        }
        if (coteA + coteB <= coteC || coteA + coteC <= coteB || coteB + coteC <= coteA) {
            throw new IllegalArgumentException("Les côtés ne respectent pas l'inégalité triangulaire");
        }
        this.coteA = coteA;
        this.coteB = coteB;
        this.coteC = coteC;
    }

    // Getters
    public double getCoteA() { return coteA; }
    public double getCoteB() { return coteB; }
    public double getCoteC() { return coteC; }

    /**
     * Calcule le périmètre du triangle : a + b + c
     */
    @Override
    public double calculerPerimetre() {
        return coteA + coteB + coteC;
    }

    /**
     * Calcule l'aire avec la formule de Héron :
     * Aire = √[p(p-a)(p-b)(p-c)] où p = périmètre/2
     */
    @Override
    public double calculerAire() {
        double p = calculerPerimetre() / 2; // demi-périmètre
        return Math.sqrt(p * (p - coteA) * (p - coteB) * (p - coteC));
    }

    /**
     * Détermine le type de triangle
     */
    public String getTypeTriangle() {
        if (coteA == coteB && coteB == coteC) {
            return "Équilatéral";
        } else if (coteA == coteB || coteB == coteC || coteA == coteC) {
            return "Isocèle";
        } else {
            return "Scalène";
        }
    }

    @Override
    public void afficherDetails() {
        super.afficherDetails();
        System.out.printf("  → Côtés: %.2f, %.2f, %.2f unités%n", coteA, coteB, coteC);
        System.out.printf("  → Type: %s%n", getTypeTriangle());
        System.out.println();
    }
}
