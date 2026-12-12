public class TestProduit {

    public static void main(String[] args) {

        // Création de deux objets de type Produit
        Produit cahier = new Produit("Cahier", 1500, 4);
        Produit stylo = new Produit("Stylo", 500, 10);

        // Premier objet
        System.out.println("Nom : " + cahier.getNom());
        System.out.println("Prix unitaire : " + cahier.getPrixUnitaire());
        System.out.println("Quantité : " + cahier.getQuantite());
        System.out.println("Montant : " + cahier.calculerMontant());

        System.out.println();

        // Deuxième objet
        System.out.println("Nom : " + stylo.getNom());
        System.out.println("Prix unitaire : " + stylo.getPrixUnitaire());
        System.out.println("Quantité : " + stylo.getQuantite());
        System.out.println("Montant : " + stylo.calculerMontant());
    }
}
