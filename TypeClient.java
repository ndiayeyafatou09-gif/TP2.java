public class TypeClient {
    public static void main(String[] args) {
    
    
      String typeClient = args[0];

      switch (typeClient) {


        case "Standart":
            System.out.println("Type de client : Stendart");
            System.out.println("Taux de remise : 0%");
            break;


        case "Fidele" :
            System.out.println("Type de client :");
            System.out.println("Taux de remise : 5%");
            break;


        case "Premium" :
            System.out.println("Type de client :");
            System.out.println("Taux de remise : 10%");
            break;

        default: 
            System.out.println("Type de client inconnu.");
            break;

    



            }
      }
}