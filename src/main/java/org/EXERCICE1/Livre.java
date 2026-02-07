package org.EXERCICE1;

public class Livre {
    // Attributs
    private int ISBN;
    private String titre;
    private Auteur auteur;

    // Constructeur
    public Livre(int ISBN, String titre, Auteur auteur) {
        this.ISBN = ISBN;
        this.titre = titre;
        this.auteur = auteur;
    }

    // Getters et Setters
    public int getISBN() { return ISBN; }
    public void setISBN(int ISBN) { this.ISBN = ISBN; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public Auteur getAuteur() { return auteur; }
    public void setAuteur(Auteur auteur) { this.auteur = auteur; }

    // Méthode toString()
    @Override
    public String toString() {
        return "Livre [ISBN: " + ISBN + ", Titre: \"" + titre + "\"]\n" +
                "   → Auteur: " + auteur.toString();
    }
}
