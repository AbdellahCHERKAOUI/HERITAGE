package org.EXERCICE2;

public class VehiculeApp {
    public static void main(String[] args) {

        // Création d'une Voiture
        Voiture voiture = new Voiture(
                "Toyota Supra",
                65000.00,
                "GR Supra",
                2024
        );

        // Création d'une Moto
        Moto moto = new Moto(
                "Ducati Panigale",
                25000.00,
                "Ducati",
                215
        );

        // Création d'un Avion
        Avion avion = new Avion(
                "Boeing 747",
                350000000.00,
                "Air France",
                988.0
        );

        // Tests sur la Voiture
        System.out.println("🚗 TEST DE LA VOITURE");
        System.out.println("────────────────────────────────────────────────────────");
        voiture.emettreSon();
        voiture.afficherInformations();
        System.out.println();

        // Tests sur la Moto
        System.out.println("🏍️ TEST DE LA MOTO");
        System.out.println("────────────────────────────────────────────────────────");
        moto.emettreSon();
        moto.afficherInformations();
        System.out.println();

        // Tests sur l'Avion
        System.out.println("✈️ TEST DE L'AVION");
        System.out.println("────────────────────────────────────────────────────────");
        avion.emettreSon();
        avion.afficherInformations();
        System.out.println();


    }
}