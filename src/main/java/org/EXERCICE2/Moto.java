package org.EXERCICE2;

public class Moto extends Vehicule {
    // Attributs spécifiques
    private String marque;
    private int puissance; // en chevaux

    // Constructeur
    public Moto(String nom, double prix, String marque, int puissance) {
        super(nom, prix);
        this.marque = marque;
        this.puissance = puissance;
    }

    // Getters et Setters
    public String getMarque() { return marque; }
    public void setMarque(String marque) { this.marque = marque; }

    public int getPuissance() { return puissance; }
    public void setPuissance(int puissance) { this.puissance = puissance; }

    // Redéfinition de emettreSon()
    @Override
    public void emettreSon() {
        System.out.println("La moto rugit.");
    }

    // Redéfinition de afficherInformations()
    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Type: Moto");
        System.out.println("Marque: " + marque);
        System.out.println("Puissance: " + puissance + " ch");
    }
}
