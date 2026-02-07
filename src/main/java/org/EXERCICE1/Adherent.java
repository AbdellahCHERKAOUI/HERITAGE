package org.EXERCICE1;

public class Adherent extends Personne {
    // Attribut spécifique
    private String numAdherent;


    // Constructeur
    public Adherent(String nom, String prenom, String email, String tel,
                    int age, String numAdherent) {
        super(nom, prenom, email, tel, age);
        this.numAdherent = numAdherent;
    }

    // Getter et Setter
    public String getNumAdherent() { return numAdherent; }
    public void setNumAdherent(String numAdherent) { this.numAdherent = numAdherent; }

    // Redéfinition de toString()
    @Override
    public String toString() {
        return "Adhérent n°" + numAdherent + " - " + super.toString();
    }
}