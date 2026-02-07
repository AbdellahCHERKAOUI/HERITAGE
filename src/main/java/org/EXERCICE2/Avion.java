package org.EXERCICE2;

public class Avion extends Vehicule {
    // Attributs spécifiques
    private String compagnie;
    private double vitesseMax; // en km/h

    // Constructeur
    public Avion(String nom, double prix, String compagnie, double vitesseMax) {
        super(nom, prix);
        this.compagnie = compagnie;
        this.vitesseMax = vitesseMax;
    }

    // Getters et Setters
    public String getCompagnie() { return compagnie; }
    public void setCompagnie(String compagnie) { this.compagnie = compagnie; }

    public double getVitesseMax() { return vitesseMax; }
    public void setVitesseMax(double vitesseMax) { this.vitesseMax = vitesseMax; }

    // Redéfinition de emettreSon()
    @Override
    public void emettreSon() {
        System.out.println("L'avion fait un bruit de moteur puissant.");
    }

    // Redéfinition de afficherInformations()
    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Type: Avion");
        System.out.println("Compagnie: " + compagnie);
        System.out.println("Vitesse Max: " + vitesseMax + " km/h");
    }
}
