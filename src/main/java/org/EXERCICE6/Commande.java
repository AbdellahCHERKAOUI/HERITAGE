package org.EXERCICE6;




import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 * Classe représentant une commande d'achat
 * Utilise le polymorphisme pour accepter n'importe quel type de Paiement
 */
public class Commande {

    // Attributs
    private String numeroCommande;
    private String client;
    private ArrayList<Article> articles;
    private double montantTotal;
    private Paiement moyenPaiement;  // POLYMORPHISME : peut être CarteCredit OU PayPal
    private String statutCommande;
    private LocalDateTime dateCommande;

    private static int compteurCommande = 100;

    /**
     * Constructeur
     * @param client Nom du client
     * @param moyenPaiement Le moyen de paiement (polymorphisme)
     */
    public Commande(String client, Paiement moyenPaiement) {
        this.numeroCommande = "CMD-" + (++compteurCommande) + "-" +
                LocalDateTime.now().getYear();
        this.client = client;
        this.moyenPaiement = moyenPaiement;  // Injection du polymorphisme
        this.articles = new ArrayList<>();
        this.montantTotal = 0.0;
        this.statutCommande = "PANIER";
        this.dateCommande = LocalDateTime.now();
    }

    /**
     * Classe interne pour les articles
     */
    public static class Article {
        String nom;
        double prix;
        int quantite;

        public Article(String nom, double prix, int quantite) {
            this.nom = nom;
            this.prix = prix;
            this.quantite = quantite;
        }

        public double getTotal() {
            return prix * quantite;
        }
    }

    // Méthodes de gestion du panier
    public void ajouterArticle(String nom, double prix, int quantite) {
        articles.add(new Article(nom, prix, quantite));
        calculerTotal();
        System.out.println("🛒 Ajouté: " + quantite + "x " + nom + " (" + prix + "€)");
    }

    private void calculerTotal() {
        montantTotal = 0;
        for (Article a : articles) {
            montantTotal += a.getTotal();
        }
    }

    public double getMontantTotal() {
        return montantTotal;
    }

    /**
     * MÉTHODE CLÉ : Utilise le polymorphisme
     * Ne sait pas si c'est CarteCredit ou PayPal, mais appelle la bonne méthode !
     */
    public boolean processPayment() {
        System.out.println("\n╔═══════════════════════════════════════════════════════╗");
        System.out.println("║           TRAITEMENT DU PAIEMENT                      ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝");

        System.out.println("Commande: " + numeroCommande);
        System.out.println("Client: " + client);
        System.out.println("Montant: " + String.format("%.2f", montantTotal) + "€");
        System.out.println("Moyen: " + moyenPaiement.getClass().getSimpleName());

        if (articles.isEmpty()) {
            System.out.println("❌ Panier vide !");
            return false;
        }

        // POLYMORPHISME EN ACTION !
        // Appelle effectuerPaiement() sans savoir quel type concret c'est
        boolean success = moyenPaiement.effectuerPaiement(montantTotal);

        if (success) {
            statutCommande = "PAYEE";
            System.out.println("\n✅ Commande payée avec succès !");
            genererRecu();
        } else {
            statutCommande = "PAIEMENT_REFUSE";
            System.out.println("\n❌ Échec du paiement");
        }

        return success;
    }

    /**
     * Rembourse la commande (utilise aussi le polymorphisme)
     */
    public boolean rembourser() {
        System.out.println("\n>>> Demande de remboursement pour commande " + numeroCommande);

        if (!"PAYEE".equals(statutCommande)) {
            System.out.println("❌ Commande non payée, remboursement impossible");
            return false;
        }

        // POLYMORPHISME : appelle rembourser() du bon type
        boolean success = moyenPaiement.rembourser();

        if (success) {
            statutCommande = "REMBOURSEE";
        }

        return success;
    }

    /**
     * Affiche le récapitulatif
     */
    public void afficherRecap() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│  🛍️  RÉCAPITULATIF COMMANDE            │");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("│  N°:    " + String.format("%-29s", numeroCommande) + "│");
        System.out.println("│  Date:  " + String.format("%-29s",
                dateCommande.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))) + "│");
        System.out.println("│  Client: " + String.format("%-28s", client) + "│");
        System.out.println("│  Statut: " + String.format("%-28s", statutCommande) + "│");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("│  ARTICLES:                              │");

        for (Article a : articles) {
            String ligne = String.format("%d× %-15s %6.2f€", a.quantite, a.nom, a.getTotal());
            System.out.println("│  " + String.format("%-35s", ligne) + "│");
        }

        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("│  TOTAL: " + String.format("%-28.2f", montantTotal) + "€ │");
        System.out.println("└─────────────────────────────────────────┘");

        // Affiche aussi les détails du paiement
        moyenPaiement.afficherDetails();
    }

    private void genererRecu() {
        System.out.println("\n╔═══════════════════════════════════════════════════════╗");
        System.out.println("║  🧾 REÇU #" + String.format("%-40s", numeroCommande) + "║");
        System.out.println("║  Merci pour votre achat, " + String.format("%-24s", client) + " !  ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝");
    }

    // Getters
    public String getNumeroCommande() {
        return numeroCommande;
    }

    public String getStatut() {
        return statutCommande;
    }
}
