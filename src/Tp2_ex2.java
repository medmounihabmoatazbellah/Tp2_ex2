import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

void main() {
    try {
        DatabaseApp service = new DatabaseAppImpl();
        Registry reg = LocateRegistry.createRegistry(1099);
        reg.rebind("DatabaseApp", service);
        Scanner scan = new Scanner(System.in);
        while (true) {
            IO.println("c'est quoi votre operation:");
            IO.println("1- INSERER");
            IO.println("2- SUPPRIMER");
            IO.println("3- EXIT");
            IO.println("Entrer votre choix");

            int choix = scan.nextInt();
            scan.nextLine();

            switch (choix) {
                case 1:
                    IO.println("Entrer le nom:");
                    String nom = scan.nextLine();
                    IO.println("Entrer le mot_passe:");
                    String mot_passe = scan.nextLine();
                    IO.println("Entrer montant:");
                    float montant = scan.nextFloat();
                    String reponse = service.insererUser(nom, mot_passe, montant);
                    IO.println(reponse);
                    break;
                case 2:
                    IO.println("Entrer id:");
                    int id = scan.nextInt();
                    String supp = service.supprUser(id);
                    IO.println(supp);
                    break;
                case 3:
                    IO.println("Fermer ...");
                    scan.close();
                    return;
                default:
                    IO.println("Choix invalid");
            }
        }
    } catch (Exception e) {
        IO.println(e);
    }
}