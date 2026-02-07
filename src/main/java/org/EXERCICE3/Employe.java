package org.EXERCICE3;

public abstract class Employe {
    // Attributs protégés pour l'accès des sous-classes
    protected String nom;
    protected String prenom;
    protected String email;
    protected String telephone;
    protected double salaire;

    // Constructeur sans paramètres
    public Employe() {

    }

    // Constructeur avec paramètres
    public Employe(String nom, String prenom, String email, String telephone, double salaire) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.salaire = salaire;
    }

    // Getters
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getEmail() { return email; }
    public String getTelephone() { return telephone; }
    public double getSalaire() { return salaire; }

    // Setters
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setEmail(String email) { this.email = email; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public void setSalaire(double salaire) { this.salaire = salaire; }

    // Méthode abstraite pour calculer le salaire (à redéfinir)
    public abstract double calculerSalaire();

    // Méthode pour afficher les informations de base
    public void afficherInformations() {
        System.out.println("Nom: " + nom + " " + prenom);
        System.out.println("Email: " + email);
        System.out.println("Téléphone: " + telephone);
        System.out.println("Salaire de base: " + salaire + " €");
        System.out.println("Salaire calculé: " + calculerSalaire() + " €");
    }
}