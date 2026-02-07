package org.EXERCICE5;

import java.util.ArrayList;

/**
 * Classe représentant un utilisateur de la bibliothèque
 * Peut emprunter et retourner des objets Empruntable
 */
public class Utilisateur {

    private String nom;
    private String idUtilisateur;
    private ArrayList<Empruntable> objetsEmpruntes;
    private int limiteEmprunts;

    /**
     * Constructeur
     */
    public Utilisateur(String nom, String idUtilisateur) {
        this.nom = nom;
        this.idUtilisateur = idUtilisateur;
        this.objetsEmpruntes = new ArrayList<>();
        this.limiteEmprunts = 5; // Limite par défaut
    }

    // Getters et Setters
    public String getNom() {
        return nom;
    }

    public String getIdUtilisateur() {
        return idUtilisateur;
    }

    public ArrayList<Empruntable> getObjetsEmpruntes() {
        return new ArrayList<>(objetsEmpruntes); // Retourne une copie
    }

    public int getLimiteEmprunts() {
        return limiteEmprunts;
    }

    public void setLimiteEmprunts(int limiteEmprunts) {
        this.limiteEmprunts = limiteEmprunts;
    }

    /**
     * Emprunte un objet (polymorphisme avec l'interface)
     * @param objet L'objet à emprunter
     * @return true si l'emprunt réussit
     */
    public boolean emprunterObjet(Empruntable objet) {
        System.out.println("\n>>> " + nom + " tente d'emprunter: " + objet.getTitre());

        // Vérifier la limite d'emprunts
        if (objetsEmpruntes.size() >= limiteEmprunts) {
            System.out.println("❌ Limite d'emprunts atteinte (" + limiteEmprunts + ")");
            return false;
        }

        // Vérifier si déjà emprunté par cet utilisateur
        if (objetsEmpruntes.contains(objet)) {
            System.out.println("❌ Vous avez déjà emprunté cet objet.");
            return false;
        }

        // Tenter l'emprunt avec enregistrement du nom
        boolean success = false;
        if (objet instanceof Livre) {
            success = ((Livre) objet).emprunter(this.nom);
        } else if (objet instanceof DVD) {
            success = ((DVD) objet).emprunter(this.nom);
        } else {
            success = objet.emprunter();
        }

        if (success) {
            objetsEmpruntes.add(objet);
            System.out.println("📋 " + nom + " a maintenant " + objetsEmpruntes.size() +
                    " objet(s) emprunté(s).");
        }

        return success;
    }

    /**
     * Retourne un objet emprunté
     */
    public boolean retournerObjet(Empruntable objet) {
        System.out.println("\n>>> " + nom + " tente de retourner: " + objet.getTitre());

        if (!objetsEmpruntes.contains(objet)) {
            System.out.println("❌ Cet objet n'est pas dans vos emprunts.");
            return false;
        }

        if (objet.retourner()) {
            objetsEmpruntes.remove(objet);
            System.out.println("📋 " + nom + " a maintenant " + objetsEmpruntes.size() +
                    " objet(s) emprunté(s).");
            return true;
        }

        return false;
    }

    /**
     * Retourne tous les objets empruntés
     */
    public void retournerTous() {
        System.out.println("\n>>> " + nom + " retourne tous ses emprunts...");

        // Créer une copie pour éviter ConcurrentModificationException
        ArrayList<Empruntable> copie = new ArrayList<>(objetsEmpruntes);

        for (Empruntable objet : copie) {
            retournerObjet(objet);
        }
    }

    /**
     * Affiche les emprunts de l'utilisateur
     */
    public void afficherEmprunts() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│  EMPRUNTS DE: " + String.format("%-24s", nom.toUpperCase()) + "│");
        System.out.println("├─────────────────────────────────────────┤");

        if (objetsEmpruntes.isEmpty()) {
            System.out.println("│  Aucun emprunt en cours                 │");
        } else {
            for (int i = 0; i < objetsEmpruntes.size(); i++) {
                Empruntable e = objetsEmpruntes.get(i);
                String type = (e instanceof Livre) ? "📚" : "📀";
                System.out.println("│  " + (i+1) + ". " + type + " " +
                        String.format("%-28s", e.getTitre()) + "│");
            }
        }

        System.out.println("│  Total: " + objetsEmpruntes.size() + "/" + limiteEmprunts +
                String.format("%28s", " ") + "│");
        System.out.println("└─────────────────────────────────────────┘");
    }

    @Override
    public String toString() {
        return String.format("Utilisateur[nom=%s, id=%s, emprunts=%d/%d]",
                nom, idUtilisateur, objetsEmpruntes.size(), limiteEmprunts);
    }
}