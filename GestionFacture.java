public class GestionFacture {
    public static void main(String[] args) {

        if (args.length != 4) {
            System.out.println("Erreur: Vous devez fournir 4 arguments (Produit, prix, Quantite, Client).");
            return;
        }

        String nomProduit = args[0];
        int prixUnitaire = Integer.parseInt(args[1]);
        int quantite = Integer.parseInt(args[2]);
        String typeClient = args[3];

        if (prixUnitaire <= 0 || quantite <= 0) {
            System.out.println("Prix et Quantite doivent etre positifs");
            return;
        }

        int tauxClient = 0;
        switch (typeClient) {
            case "Standard":
                tauxClient = 0;
                break;

            case "Fidele":
                tauxClient = 5;
                break;

            case "Premium":
                tauxClient = 10;
                break;

            default:
                System.out.println("Client introuvable");
                return;
        }

        long montantInitial = (long) prixUnitaire * quantite;

        int tauxCommercial = 0;
        if (montantInitial >= 100000) {
            tauxCommercial = 15;
        } else if (montantInitial >= 50000) {
            tauxCommercial = 10;
        } else if (montantInitial >= 25000) {
            tauxCommercial = 5;
        }

        long remiseCommerciale = montantInitial * tauxCommercial / 100;
        long remiseSupplementaire = montantInitial * tauxClient / 100;
        long totalRemises = remiseCommerciale + remiseSupplementaire;
        long montantFinal = montantInitial - totalRemises;

        System.out.println("[[FACTURE]]");
        System.out.println("Produit : " + nomProduit);
        System.out.println("Prix unitaire : " + prixUnitaire + " FCFA");
        System.out.println("Quantité : " + quantite);
        System.out.println("Type de client : " + typeClient);
        System.out.println("Montant initial : " + montantInitial + " FCFA");
        System.out.println("Remise commerciale (" + tauxCommercial + "%) : " + remiseCommerciale + " FCFA");
        System.out.println("Remise supplémentaire (" + tauxClient + "%) : " + remiseSupplementaire + " FCFA");
        System.out.println("Total des remises : " + totalRemises + " FCFA");
        System.out.println("Montant final à payer : " + montantFinal + " FCFA");
    }
}