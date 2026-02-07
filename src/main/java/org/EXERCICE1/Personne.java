package org.EXERCICE1;

public class Personne {
    // Attributs privés
    private String nom;
    private String prenom;
    private String email;
    private String tel;
    private int age;

    // Constructeur avec paramètres
    public Personne(String nom, String prenom, String email, String tel, int age) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.tel = tel;
        this.age = age;
    }

    // Getters
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getEmail() { return email; }
    public String getTel() { return tel; }
    public int getAge() { return age; }

    // Setters
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setEmail(String email) { this.email = email; }
    public void setTel(String tel) { this.tel = tel; }
    public void setAge(int age) { this.age = age; }

    // Méthode toString()
    @Override
    public String toString() {
        return "Nom: " + nom + ", Prénom: " + prenom +
                ", Email: " + email + ", Tél: " + tel + ", Age: " + age;
    }
}