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
