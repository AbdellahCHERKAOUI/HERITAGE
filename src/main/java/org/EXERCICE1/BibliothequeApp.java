package org.EXERCICE1;

public class BibliothequeApp {
    public static void main(String[] args) {

        // Création d'un adhérent
        Adherent adherent = new Adherent(
                "Dupont",
                "Marie",
                "marie.dupont@email.com",
                "06 12 34 56 78",
                28,
                "ADH-2024-001"
        );

        // Création d'un auteur
        Auteur auteur = new Auteur(
                "Hugo",
                "Victor",
                "contact@hugo.fr",
                "01 23 45 67 89",
                45,
                "AUT-001"
        );

        // Création d'un livre
        Livre livre = new Livre(123456, "Les Misérables", auteur);

        // Affichage
        System.out.println("INFORMATIONS DE L'ADHÉRENT:");
        System.out.println(adherent.toString());

        System.out.println("\n INFORMATIONS DU LIVRE:");
        System.out.println(livre.toString());
    }
}
