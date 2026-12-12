public class Produit {

    // Attributs privés
    private String nom;
    private double prixUnitaire;
    private int quantite;

    // Constructeur : initialise les trois attributs
    public Produit(String nom, double prixUnitaire, int quantite) {
        this.nom = nom;
        this.prixUnitaire = prixUnitaire;
        this.quantite = quantite;
    }

    // Méthodes pour récupérer les valeurs (getters)
    public String getNom() {
        return nom;
    }

    public double getPrixUnitaire() {
        return prixUnitaire;
    }

    public int getQuantite() {
        return quantite;
    }

    // Méthode d'instance : utilise directement les attributs
    // Montant = Prix unitaire × Quantité
    public double calculerMontant() {
        return prixUnitaire * quantite;
    }
}
public class chaines {

    public static void main(String[] args) {

        String texte = args[0];

        // Code de départ du TP
        System.out.println(texte);
        System.out.println(texte.length());
        System.out.println(texte.toUpperCase());

        // Supprimer les espaces au début et à la fin
        String texteNettoye = texte.trim();

        // Afficher le texte nettoyé
        System.out.println(texteNettoye);

        // Afficher sa longueur
        System.out.println(texteNettoye.length());

        // Afficher le texte en minuscules
        System.out.println(texteNettoye.toLowerCase());

        // Afficher son premier et son dernier caractère
        System.out.println(texteNettoye.charAt(0));
        System.out.println(texteNettoye.charAt(texteNettoye.length() - 1));

        // Extraire et afficher ses quatre premiers caractères
        System.out.println(texteNettoye.substring(0, 4));

        // Vérifier si le texte contient le mot Java
        System.out.println(texteNettoye.contains("Java"));

        System.out.println("Partie 2.2");

        String typeclient1 = "Premium";
        String typeclient2 = "premium";

        boolean Comparaison = typeclient1.equals(typeclient2);
        System.out.println(Comparaison);

        Comparaison = typeclient1.equalsIgnoreCase(typeclient2);
        System.out.println(Comparaison);


    }
}

public class Methodes {
    public static void main(String[] args) {

        double montant = calculerMontant(1500, 4);
        System.out.println(montant);

        montant = calculerMontant(200, 150);
        System.out.println(montant);
    }
    
    public static double calculerMontant(
        double prix, int quantite) {
        return prix * quantite;
    }

    public static double calculerRemise(
        double montant, int taux) {
        return (montant * taux / 100);
    }
}
