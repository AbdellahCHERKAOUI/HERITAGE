package org.EXERCICE6;

/**
 * Application principale démontrant le polymorphisme
 * Une seule méthode processPayment() fonctionne avec différents types de paiement
 */
public class GestionPaiementApp {

    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════╗");
        System.out.println("║     SYSTÈME DE GESTION DE PAIEMENTS                  ║");
        System.out.println("║        (Démonstration du Polymorphisme)              ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝\n");

        // ============================================================
        // SCÉNARIO 1 : Paiement par Carte de Crédit
        // ============================================================
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("    SCÉNARIO 1 : PAIEMENT PAR CARTE DE CRÉDIT         ");
        System.out.println("═══════════════════════════════════════════════════════\n");

        // Création du moyen de paiement
        CarteCredit carte = new CarteCredit(
                "4532123456789012",
                "Jean Dupont",
                "12/26",
                "123",
                "VISA",
                "Achat boutique en ligne"
        );

        // Création de la commande avec ce paiement
        Commande commande1 = new Commande("Jean Dupont", carte);

        // Ajout d'articles
        commande1.ajouterArticle("Ordinateur Portable", 899.99, 1);
        commande1.ajouterArticle("Souris sans fil", 25.50, 1);
        commande1.ajouterArticle("Tapis de souris", 12.99, 2);

        // Affichage récap
        commande1.afficherRecap();

        // Traitement du paiement (polymorphisme)
        commande1.processPayment();

        // ============================================================
        // SCÉNARIO 2 : Paiement par PayPal
        // ============================================================
        System.out.println("\n\n═══════════════════════════════════════════════════════");
        System.out.println("       SCÉNARIO 2 : PAIEMENT PAR PAYPAL               ");
        System.out.println("═══════════════════════════════════════════════════════\n");

        PayPal comptePayPal = new PayPal(
                "jean.dupont@email.com",
                "Jean Dupont",
                true,  // Vérifié
                1500.00, // Solde
                "Achat marketplace"
        );

        Commande commande2 = new Commande("Jean Dupont", comptePayPal);
        commande2.ajouterArticle("Casque Audio", 199.99, 1);
        commande2.ajouterArticle("Cable USB-C", 15.99, 3);

        commande2.afficherRecap();
        commande2.processPayment();

        // ============================================================
        // SCÉNARIO 3 : Échec de paiement (solde insuffisant)
        // ============================================================
        System.out.println("\n\n═══════════════════════════════════════════════════════");
        System.out.println("    SCÉNARIO 3 : ÉCHEC (SOLDE PAYPAL INSUFFISANT)     ");
        System.out.println("═══════════════════════════════════════════════════════\n");

        PayPal comptePauvre = new PayPal(
                "pauvre@email.com",
                "Paul Pauvre",
                true,
                50.00, // Solde insuffisant
                "Achat impossible"
        );

        Commande commande3 = new Commande("Paul Pauvre", comptePauvre);
        commande3.ajouterArticle("iPhone 15 Pro", 1299.00, 1);

        commande3.afficherRecap();
        commande3.processPayment();

        // ============================================================
        // SCÉNARIO 4 : Démonstration pure du polymorphisme
        // ============================================================
        System.out.println("\n\n═══════════════════════════════════════════════════════");
        System.out.println("    SCÉNARIO 4 : POLYMORPHISME AVEC TABLEAU MIXTE      ");
        System.out.println("═══════════════════════════════════════════════════════\n");

        demonstrationPolymorphismeAvance();

        // ============================================================
        // SCÉNARIO 5 : Remboursement
        // ============================================================
        System.out.println("\n\n═══════════════════════════════════════════════════════");
        System.out.println("         SCÉNARIO 5 : REMBOURSEMENT                   ");
        System.out.println("═══════════════════════════════════════════════════════\n");

        commande1.rembourser();

        System.out.println("\n✅ Démonstration terminée !");
    }

    /**
     * Démonstration avancée du polymorphisme
     * Un seul tableau contient différents types de paiement
     */
    private static void demonstrationPolymorphismeAvance() {
        System.out.println("Création d'un tableau de paiements mixtes...\n");

        // POLYMORPHISME : Tableau de Paiement (classe abstraite)
        // Peut contenir n'importe quelle sous-classe !
        Paiement[] paiements = new Paiement[4];

        paiements[0] = new CarteCredit("5555444433332222", "Alice Martin", "09/25", "456",
                "MASTERCARD", "Abonnement mensuel");
        paiements[1] = new PayPal("alice.m@email.com", "Alice Martin", true, 500.0,
                "Service premium");
        paiements[2] = new CarteCredit("4111111111111111", "Bob Dubois", "03/27", "789",
                "VISA", "Achat urgent");
        paiements[3] = new PayPal("bob.dubois@email.com", "Bob Dubois", false, 200.0,
                "Test non vérifié");

        System.out.println("Traitement de tous les paiements (boucle polymorphe):");
        System.out.println("───────────────────────────────────────────────────────\n");

        double montantTest = 150.0;

        for (int i = 0; i < paiements.length; i++) {
            System.out.println("[" + (i+1) + "] Type réel: " + paiements[i].getClass().getSimpleName());

            // Appel polymorphique : la bonne méthode est appelée automatiquement
            boolean resultat = paiements[i].effectuerPaiement(montantTest);

            System.out.println("    Résultat: " + (resultat ? "✅ SUCCÈS" : "❌ ÉCHEC"));
            System.out.println("    Statut: " + paiements[i].getStatut());
            System.out.println();
        }

        // Affichage récapitulatif
        System.out.println("───────────────────────────────────────────────────────");
        System.out.println("RÉCAPITULATIF DES TRANSACTIONS:");
        for (Paiement p : paiements) {
            System.out.println("  • " + p.getNumeroTransaction() + " : " + p.getStatut());
        }
    }
}