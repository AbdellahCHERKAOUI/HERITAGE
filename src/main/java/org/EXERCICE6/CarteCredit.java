package org.EXERCICE6;



import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

/**
 * Paiement par carte de crédit
 * Hérite de Paiement et implémente la logique spécifique
 */
public class CarteCredit extends Paiement {

    // Attributs spécifiques
    private String numeroCarte;
    private String titulaire;
    private String dateExpiration;
    private String cryptogramme;
    private String typeCarte; // VISA, MASTERCARD, AMEX

    /**
     * Constructeur
     */
    public CarteCredit(String numeroCarte, String titulaire, String dateExpiration,
                       String cryptogramme, String typeCarte, String description) {
        super(description);
        this.numeroCarte = masquerNumero(numeroCarte);
        this.titulaire = titulaire;
        this.dateExpiration = dateExpiration;
        this.cryptogramme = cryptogramme;
        this.typeCarte = typeCarte;
    }

    /**
     * Masque le numéro de carte pour la sécurité (ex: ****-****-****-1234)
     */
    private String masquerNumero(String numero) {
        if (numero == null || numero.length() < 4) return "****";
        return "****-****-****-" + numero.substring(numero.length() - 4);
    }

    // Getters spécifiques
    public String getNumeroCarte() {
        return numeroCarte;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public String getTypeCarte() {
        return typeCarte;
    }

    /**
     * Vérifie si la carte est valide (date non expirée)
     */
    private boolean verifierValidite() {
        try {
            YearMonth dateExp = YearMonth.parse(dateExpiration, DateTimeFormatter.ofPattern("MM/yy"));
            return dateExp.isAfter(YearMonth.now());
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Implémentation spécifique du paiement par carte
     */
    @Override
    public boolean effectuerPaiement(double montant) {
        System.out.println("\n>>> Traitement paiement par Carte de Crédit...");
        System.out.println("    Carte: " + typeCarte + " " + numeroCarte);

        // Simulation de vérifications
        if (!verifierValidite()) {
            System.out.println("    ❌ Carte expirée !");
            setStatut("REFUSE");
            return false;
        }

        if (montant <= 0) {
            System.out.println("    ❌ Montant invalide !");
            setStatut("REFUSE");
            return false;
        }

        // Simulation de communication avec la banque
        System.out.println("    💳 Contact de la banque émettrice...");
        System.out.println("    ✅ Autorisation obtenue");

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

        System.out.println("\n>>> Remboursement sur carte " + numeroCarte);
        System.out.println("    Montant remboursé: " + montant + "€");
        System.out.println("    Délai: 3-5 jours ouvrés");

        setStatut("REMBOURSE");
        return true;
    }

    @Override
    protected void afficherDetailsSpecifiques() {
        System.out.println("│  Type Carte: " + String.format("%-25s", typeCarte) + "│");
        System.out.println("│  N° Carte:   " + String.format("%-25s", numeroCarte) + "│");
        System.out.println("│  Titulaire:  " + String.format("%-25s", titulaire) + "│");
    }
}