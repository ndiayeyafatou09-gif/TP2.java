public class GestionFacture {

    public static void main(String[] args) {

        // 1. Vérifier le nombre d'arguments (avant toute récupération)
        if (args.length != 4) {
            System.out.println("Erreur: Vous devez fournir 4 arguments (Produit, prix, Quantite, Client).");
            return;
        }

        // 2. Récupérer et convertir les données
        // 3. Nettoyer les chaînes de caractères
        String nomProduit = normaliserNomProduit(args[0]);
        double prixUnitaire = Double.parseDouble(args[1]);
        int quantite = Integer.parseInt(args[2]);
        String typeClient = normaliserTypeClient(args[3]);

        // Taux client (-1 si le type de client est inconnu)
        double tauxClient = determinerTauxRemiseClient(typeClient);

        // 4. Vérifier la validité des informations
        if (!verifierDonnees(nomProduit, prixUnitaire, quantite, tauxClient)) {
            return;
        }

        // 5. Produire la facture
        afficherFacture(nomProduit, prixUnitaire, quantite, typeClient);
    }

    // Supprime les espaces au début et à la fin du nom du produit
    public static String normaliserNomProduit(String nom) {
        return nom.trim();
    }

    // Supprime les espaces inutiles et ramène le type de client à sa forme officielle,
    // quelle que soit la casse saisie (premium, PREMIUM -> Premium).
    // Si le type est inconnu, il est renvoyé nettoyé mais inchangé.
    public static String normaliserTypeClient(String typeClient) {
        String type = typeClient.trim();

        if (type.equalsIgnoreCase("Premium")) {
            return "Premium";
        } else if (type.equalsIgnoreCase("Fidele")) {
            return "Fidele";
        } else if (type.equalsIgnoreCase("Standard")) {
            return "Standard";
        }
        return type;
    }

    // Vérifie les données ; affiche un message et renvoie false si l'une est invalide
    public static boolean verifierDonnees(String nom, double prix, int quantite, double tauxRemiseClient) {
        if (nom.length() == 0) {
            System.out.println("Nom de produit vide.");
            return false;
        }

        if (prix <= 0) {
            System.out.println("Le prix unitaire doit etre strictement positif.");
            return false;
        }

        if (quantite <= 0) {
            System.out.println("La quantite doit etre strictement positive.");
            return false;
        }

        // determinerTauxRemiseClient() renvoie -1 pour un type de client inconnu
        if (tauxRemiseClient < 0) {
            System.out.println("Client introuvable");
            return false;
        }

        return true;
    }

    public static double calculerMontantInitial(double prix, int quantite) {
        return prix * quantite;
    }

    public static double determinerTauxRemiseCommerciale(double montant) {
        if (montant >= 100000) {
            return 15;
        } else if (montant >= 50000) {
            return 10;
        } else if (montant >= 25000) {
            return 5;
        }
        return 0;
    }

    // Renvoie -1 si le type de client est inconnu
    public static double determinerTauxRemiseClient(String typeClient) {
        switch (typeClient) {
            case "Standard":
                return 0;

            case "Fidele":
                return 5;

            case "Premium":
                return 10;

            default:
                return -1;
        }
    }

    public static double calculerRemise(double montant, double taux) {
        return montant * taux / 100;
    }

    public static void afficherFacture(String nom, double prix, int quantite, String typeClient) {
        // Réutilisation des autres méthodes
        double montantInitial = calculerMontantInitial(prix, quantite);

        double tauxCommercial = determinerTauxRemiseCommerciale(montantInitial);
        double tauxClient = determinerTauxRemiseClient(typeClient);

        // Les deux remises sont calculées à partir du montant initial
        double remiseCommerciale = calculerRemise(montantInitial, tauxCommercial);
        double remiseClient = calculerRemise(montantInitial, tauxClient);

        double totalRemises = remiseCommerciale + remiseClient;
        double montantFinal = montantInitial - totalRemises;

        System.out.println("[[FACTURE]]");
        System.out.println("Produit : " + nom);
        System.out.printf("Prix unitaire : %.2f FCFA%n", prix);
        System.out.println("Quantité : " + quantite);
        System.out.println("Type de client : " + typeClient);
        System.out.printf("Montant initial : %.2f FCFA%n", montantInitial);
        System.out.printf("Remise commerciale (%.0f%%) : %.2f FCFA%n", tauxCommercial, remiseCommerciale);
        System.out.printf("Remise client (%.0f%%) : %.2f FCFA%n", tauxClient, remiseClient);
        System.out.printf("Total des remises : %.2f FCFA%n", totalRemises);
        System.out.printf("Montant final à payer : %.2f FCFA%n", montantFinal);
    }
}
