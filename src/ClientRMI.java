import java.rmi.Naming;
import java.util.Objects;
import java.util.Scanner;

public class ClientRMI {
    public static void main(String[] args) {
        try {
            InterfServiceDistant stub = (InterfServiceDistant) Naming.lookup("rmi://localhost:1099/SD");
            System.out.println("Date du serveur: " + stub.getServerDate());
            String choix = "y";
            double mt;
            Scanner scan = new Scanner(System.in);

            do {
                stub.afficher();
                System.out.println("1- convert a DH : ");
                System.out.println("2- verser : ");
                System.out.println("3- retirer : ");
                choix = scan.next();
                switch (choix){
                    case "1":
                        mt = scan.nextDouble();
                        System.out.println(mt + " euro vaut " + stub.convertEurotoDH(mt));
                        break;
                    case "2":
                        System.out.println("verser l'argent : ");
                        mt = scan.nextDouble();
                        System.out.println("nouveau solde : " + stub.verser(mt));
                        break;
                    case "3":
                        System.out.println("retirer l'argent : ");
                        mt = scan.nextDouble();
                        System.out.println("nouveau solde : " + stub.retirer(mt));
                        break;
                    default:
                        System.out.println("operation invalide");
                }
                System.out.println("voulez vous continue (y) ? : ");
                choix = scan.next();
            } while (Objects.equals(choix, "y"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
