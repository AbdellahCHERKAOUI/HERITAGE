package org.EXERCICE5;


public class DVD implements Empruntable {

    // Attributs spécifiques
    private String titre;
    private String realisateur;
    private int dureeMinutes; // Durée en minutes
    private String genre;
    private boolean estEmprunte;
    private String emprunteur;
    private int nombreEmprunts; // Statistique d'utilisation

    /**
     * Constructeur complet
     */
    public DVD(String titre, String realisateur, int dureeMinutes, String genre) {
        this.titre = titre;
        this.realisateur = realisateur;
        this.dureeMinutes = dureeMinutes;
        this.genre = genre;
        this.estEmprunte = false;
        this.emprunteur = null;
        this.nombreEmprunts = 0;
    }

    // Getters et Setters
    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getRealisateur() {
        return realisateur;
    }

    public void setRealisateur(String realisateur) {
        this.realisateur = realisateur;
    }

    public int getDureeMinutes() {
        return dureeMinutes;
    }

    public String getGenre() {
        return genre;
    }

    public int getNombreEmprunts() {
        return nombreEmprunts;
    }

    public String getEmprunteur() {
        return emprunteur;
    }

    /**
     * Formate la durée en heures et minutes
     */
    public String getDureeFormatee() {
        int heures = dureeMinutes / 60;
        int minutes = dureeMinutes % 60;
        return String.format("%dh%02d", heures, minutes);
    }

    /**
     * Emprunte le DVD
     */
    @Override
    public boolean emprunter() {
        if (estEmprunte) {
            System.out.println("❌ Le DVD \"" + titre + "\" est déjà emprunté.");
            return false;
        }
        estEmprunte = true;
        nombreEmprunts++;
        System.out.println("✅ Le DVD \"" + titre + "\" a été emprunté avec succès.");
        return true;
    }

    /**
     * Emprunte le DVD avec enregistrement de l'emprunteur
     */
    public boolean emprunter(String nomEmprunteur) {
        if (emprunter()) {
            this.emprunteur = nomEmprunteur;
            return true;
        }
        return false;
    }

    /**
     * Retourne le DVD
     */
    @Override
    public boolean retourner() {
        if (!estEmprunte) {
            System.out.println("❌ Le DVD \"" + titre + "\" n'est pas emprunté.");
            return false;
        }
        estEmprunte = false;
        emprunteur = null;
        System.out.println("✅ Le DVD \"" + titre + "\" a été retourné avec succès.");
        return true;
    }

    @Override
    public boolean estEmprunte() {
        return estEmprunte;
    }

    /**
     * Affiche les détails du DVD
     */
    public void afficherDetails() {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│  📀 DVD                                 │");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("│  Titre:       " + String.format("%-25s", titre) + "│");
        System.out.println("│  Réalisateur: " + String.format("%-25s", realisateur) + "│");
        System.out.println("│  Durée:       " + String.format("%-25s", getDureeFormatee()) + "│");
        System.out.println("│  Genre:       " + String.format("%-25s", genre) + "│");
        System.out.println("│  Emprunts:    " + String.format("%-25d", nombreEmprunts) + "│");
        System.out.println("│  Statut:      " + String.format("%-25s",
                estEmprunte ? "Emprunté par " + emprunteur : "Disponible") + "│");
        System.out.println("└─────────────────────────────────────────┘");
    }

    @Override
    public String toString() {
        return String.format("DVD[titre=%s, real=%s, %s]",
                titre, realisateur, estEmprunte ? "emprunté" : "disponible");
    }
}
