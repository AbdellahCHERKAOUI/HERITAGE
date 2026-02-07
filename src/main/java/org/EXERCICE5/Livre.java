package org.EXERCICE5;


public class Livre implements Empruntable {

    // Attributs spécifiques
    private String titre;
    private String auteur;
    private String isbn;
    private int nombrePages;
    private boolean estEmprunte;
    private String emprunteur; // Nom de l'emprunteur actuel

    /**
     * Constructeur complet
     */
    public Livre(String titre, String auteur, String isbn, int nombrePages) {
        this.titre = titre;
        this.auteur = auteur;
        this.isbn = isbn;
        this.nombrePages = nombrePages;
        this.estEmprunte = false;
        this.emprunteur = null;
    }

    // Getters et Setters
    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getNombrePages() {
        return nombrePages;
    }

    public String getEmprunteur() {
        return emprunteur;
    }

    /**
     * Emprunte le livre
     */
    @Override
    public boolean emprunter() {
        if (estEmprunte) {
            System.out.println("❌ Le livre \"" + titre + "\" est déjà emprunté.");
            return false;
        }
        estEmprunte = true;
        System.out.println("✅ Le livre \"" + titre + "\" a été emprunté avec succès.");
        return true;
    }

    /**
     * Emprunte le livre avec enregistrement de l'emprunteur
     */
    public boolean emprunter(String nomEmprunteur) {
        if (emprunter()) {
            this.emprunteur = nomEmprunteur;
            return true;
        }
        return false;
    }

    /**
     * Retourne le livre
     */
    @Override
    public boolean retourner() {
        if (!estEmprunte) {
            System.out.println("❌ Le livre \"" + titre + "\" n'est pas emprunté.");
            return false;
        }
        estEmprunte = false;
        emprunteur = null;
        System.out.println("✅ Le livre \"" + titre + "\" a été retourné avec succès.");
        return true;
    }

    @Override
    public boolean estEmprunte() {
        return estEmprunte;
    }

    /**
     * Affiche les détails du livre
     */
    public void afficherDetails() {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│  📚 LIVRE                               │");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("│  Titre:    " + String.format("%-28s", titre) + "│");
        System.out.println("│  Auteur:   " + String.format("%-28s", auteur) + "│");
        System.out.println("│  ISBN:     " + String.format("%-28s", isbn) + "│");
        System.out.println("│  Pages:    " + String.format("%-28d", nombrePages) + "│");
        System.out.println("│  Statut:   " + String.format("%-28s",
                estEmprunte ? "Emprunté par " + emprunteur : "Disponible") + "│");
        System.out.println("└─────────────────────────────────────────┘");
    }

    @Override
    public String toString() {
        return String.format("Livre[titre=%s, auteur=%s, %s]",
                titre, auteur, estEmprunte ? "emprunté" : "disponible");
    }
}