package org.EXERCICE6;


/**
 * Paiement via PayPal
 * Hérite de Paiement et implémente la logique spécifique
 */
public class PayPal extends Paiement {

    // Attributs spécifiques
    private String email;
    private boolean estVerifie;
    private double soldePayPal;
    private String nomCompte;

    /**
     * Constructeur
     */
    public PayPal(String email, String nomCompte, boolean estVerifie,
                  double soldePayPal, String description) {
        super(description);
        this.email = email;
        this.nomCompte = nomCompte;
        this.estVerifie = estVerifie;
        this.soldePayPal = soldePayPal;
    }

    // Getters spécifiques
    public String getEmail() {
        return email;
    }

    public String getNomCompte() {
        return nomCompte;
    }

    public boolean isEstVerifie() {
        return estVerifie;
    }

    public double getSoldePayPal() {
        return soldePayPal;
    }

    /**
     * Implémentation spécifique du paiement PayPal
     */
    @Override
    public boolean effectuerPaiement(double montant) {
        System.out.println("\n>>> Traitement paiement via PayPal...");
        System.out.println("    Compte: " + email);

        if (!estVerifie) {
            System.out.println("    ❌ Compte non vérifié !");
            setStatut("REFUSE");
            return false;
        }

        if (montant <= 0) {
            System.out.println("    ❌ Montant invalide !");
            setStatut("REFUSE");
            return false;
        }

        if (soldePayPal < montant) {
            System.out.println("    ❌ Solde PayPal insuffisant !");
            System.out.println("    Solde: " + soldePayPal + "€, Requis: " + montant + "€");
            setStatut("REFUSE");
            return false;
        }

        // Débiter le compte
        soldePayPal -= montant;

        System.out.println("    🔐 Authentification sécurisée...");
        System.out.println("    ✅ Paiement accepté");
        System.out.println("    💰 Nouveau solde PayPal: " + soldePayPal + "€");

        this.montant = montant;
        setStatut("VALIDE");

        System.out.println("    📝 Transaction enregistrée: " + numeroTransaction);
        return true;
    }

    /**
     * Implémentation du remboursement
     */
    @Override
    public boolean rembourser() {
        if (!"VALIDE".equals(getStatut())) {
            System.out.println("Impossible de rembourser: transaction non valide");
            return false;
        }

        System.out.println("\n>>> Remboursement sur compte PayPal " + email);
        soldePayPal += montant;
        System.out.println("    Montant crédité: " + montant + "€");
        System.out.println("    Nouveau solde: " + soldePayPal + "€");
        System.out.println("    Instantané");

        setStatut("REMBOURSE");
        return true;
    }

    /**
     * Méthode spécifique à PayPal : alimenter le compte
     */
    public void alimenterCompte(double montant) {
        if (montant > 0) {
            soldePayPal += montant;
            System.out.println("Compte alimenté de " + montant + "€. Nouveau solde: " + soldePayPal + "€");
        }
    }

    @Override
    protected void afficherDetailsSpecifiques() {
        System.out.println("│  Email:      " + String.format("%-25s", email) + "│");
        System.out.println("│  Nom:        " + String.format("%-25s", nomCompte) + "│");
        System.out.println("│  Vérifié:    " + String.format("%-25s", estVerifie ? "Oui" : "Non") + "│");
        System.out.println("│  Solde Rest: " + String.format("%-25.2f", soldePayPal) + "│");
    }
}