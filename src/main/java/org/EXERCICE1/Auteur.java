package org.EXERCICE1;

public class Auteur extends Personne {
    // Attribut spécifique
    private String numAuteur;

    // Constructeur
    public Auteur(String nom, String prenom, String email, String tel,
                  int age, String numAuteur) {
        super(nom, prenom, email, tel, age);
        this.numAuteur = numAuteur;
    }

    // Getter et Setter
    public String getNumAuteur() { return numAuteur; }
    public void setNumAuteur(String numAuteur) { this.numAuteur = numAuteur; }

    // Redéfinition de toString()
    @Override
    public String toString() {
        return "Auteur n°" + numAuteur + " - " + super.toString();
    }
}