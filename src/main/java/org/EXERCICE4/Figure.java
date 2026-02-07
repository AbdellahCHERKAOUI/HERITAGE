package org.EXERCICE4;



public abstract class Figure {

    // Attribut protégé pour le nom de la figure
    protected String nom;

    // Constructeur
    public Figure(String nom) {
        this.nom = nom;
    }

    // Getters et Setters
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Méthode abstraite pour calculer l'aire
     * Chaque sous-classe doit implémenter cette méthode
     */
    public abstract double calculerAire();

    /**
     * Méthode abstraite pour calculer le périmètre
     * Chaque sous-classe doit implémenter cette méthode
     */
    public abstract double calculerPerimetre();

    /**
     * Méthode concrète pour afficher les détails de la figure
     * Utilise le polymorphisme pour appeler les méthodes des sous-classes
     */
    public void afficherDetails() {
        System.out.println("╔═══════════════════════════════════════╗");
        System.out.println("║           " + String.format("%-26s", nom.toUpperCase()) + "║");
        System.out.println("╠═══════════════════════════════════════╣");
        System.out.printf("║  Aire:        %15.2f unités²  ║%n", calculerAire());
        System.out.printf("║  Périmètre:   %15.2f unités    ║%n", calculerPerimetre());
        System.out.println("╚═══════════════════════════════════════╝");
    }

    @Override
    public String toString() {
        return String.format("%s [Aire=%.2f, Périmètre=%.2f]",
                nom, calculerAire(), calculerPerimetre());
    }
}