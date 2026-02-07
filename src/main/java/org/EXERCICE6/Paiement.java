package org.EXERCICE6;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


/**
 * Classe abstraite représentant un moyen de paiement générique
 * Définit la structure commune à tous les types de paiement
 */
public abstract class Paiement {

    // Attributs communs protégés (accessibles aux classes enfants)
    protected double montant;
    protected String numeroTransaction;
    protected LocalDateTime dateTransaction;
    protected String statut; // "EN_ATTENTE", "VALIDE", "REFUSE", "REMBOURSE"
    protected String description;

    // Compteur pour générer des numéros uniques
    private static int compteurTransaction = 1000;

    /**
     * Constructeur de base
     */
    public Paiement(String description) {
        this.description = description;
        this.dateTransaction = LocalDateTime.now();
        this.numeroTransaction = genererNumeroTransaction();
        this.statut = "EN_ATTENTE";
        this.montant = 0.0;
    }

    /**
     * Génère un numéro de transaction unique
     */
    private String genererNumeroTransaction() {
        compteurTransaction++;
        String prefixe = this.getClass().getSimpleName().toUpperCase().substring(0, 3);
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        return prefixe + "-" + timestamp + "-" + compteurTransaction;
    }

    // Getters et Setters
    public double getMontant() {
        return montant;
    }

    public String getNumeroTransaction() {
        return numeroTransaction;
    }

    public LocalDateTime getDateTransaction() {
        return dateTransaction;
    }

    public String getStatut() {
        return statut;
    }

    protected void setStatut(String statut) {
        this.statut = statut;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Méthode abstraite : chaque type de paiement implémente sa logique spécifique
     * @param montant Le montant à payer
     * @return true si le paiement réussit, false sinon
     */
    public abstract boolean effectuerPaiement(double montant);

    /**
     * Méthode abstraite pour rembourser un paiement
     */
    public abstract boolean rembourser();

    /**
     * Méthode concrète : affiche les détails du paiement
     */
    public void afficherDetails() {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│  📋 DÉTAILS DU PAIEMENT                 │");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("│  Type:     " + String.format("%-28s", getClass().getSimpleName()) + "│");
        System.out.println("│  N° Trans: " + String.format("%-28s", numeroTransaction) + "│");
        System.out.println("│  Date:     " + String.format("%-28s",
                dateTransaction.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"))) + "│");
        System.out.println("│  Montant:  " + String.format("%-28.2f", montant) + "│");
        System.out.println("│  Statut:   " + String.format("%-28s", statut) + "│");
        System.out.println("│  Desc:     " + String.format("%-28s", description) + "│");
        afficherDetailsSpecifiques();
        System.out.println("└─────────────────────────────────────────┘");
    }

    /**
     * Méthode à redéfinir pour afficher les détails spécifiques
     */
    protected abstract void afficherDetailsSpecifiques();

    @Override
    public String toString() {
        return String.format("%s[%s, %.2f€, %s]",
                getClass().getSimpleName(), numeroTransaction, montant, statut);
    }
}
