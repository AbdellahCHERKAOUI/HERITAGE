package org.EXERCICE3;

public class Ingenieur extends Employe {
    // Attribut spécifique
    private String specialite;

    // Constructeur sans paramètres
    public Ingenieur() {

    }

    // Constructeur avec paramètres
    public Ingenieur(String nom, String prenom, String email, String telephone,
                     double salaire, String specialite) {
        super(nom, prenom, email, telephone, salaire);
        this.specialite = specialite;
    }

    // Getter et Setter
    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }

    // Redéfinition de calculerSalaire() avec augmentation de 15%
    @Override
    public double calculerSalaire() {
        return salaire * 1.15; // Salaire + 15%
    }

    // Redéfinition de afficherInformations()
    @Override
    public void afficherInformations() {
        System.out.println("=== INGÉNIEUR ===");
        super.afficherInformations();
        System.out.println("Spécialité: " + specialite);
    }
}
