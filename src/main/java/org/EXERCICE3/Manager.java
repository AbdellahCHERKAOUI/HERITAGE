package org.EXERCICE3;

public class Manager extends Employe {
    // Attribut spécifique
    private String service;

    // Constructeur sans paramètres
    public Manager() {

    }

    // Constructeur avec paramètres
    public Manager(String nom, String prenom, String email, String telephone,
                   double salaire, String service) {
        super(nom, prenom, email, telephone, salaire);
        this.service = service;
    }

    // Getter et Setter
    public String getService() { return service; }
    public void setService(String service) { this.service = service; }

    // Redéfinition de calculerSalaire() avec augmentation de 20%
    @Override
    public double calculerSalaire() {
        return salaire * 1.20; // Salaire + 20%
    }

    // Redéfinition de afficherInformations()
    @Override
    public void afficherInformations() {
        System.out.println("=== MANAGER ===");
        super.afficherInformations();
        System.out.println("Service: " + service);
    }
}