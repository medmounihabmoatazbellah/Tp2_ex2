import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

void main() {
    try {
        Registry reg = LocateRegistry.getRegistry("localhost", 1099);
        DatabaseApp service = (DatabaseApp) reg.lookup("DatabaseApp");
        String choix;
        float mt;
        Scanner scan = new Scanner(System.in);
        int reponse;
        do {
            IO.println("donner votre nom : ");
            String nom = scan.next();
            IO.println("donner votre mot de passe : ");
            String mot_passe = scan.next();
            reponse = service.connect(nom, mot_passe);
        } while (reponse == 0);
        IO.println("connecte");
        do {

            IO.println("montant : " + service.getMontant(reponse));
            IO.println("1- convert a DH : ");
            IO.println("2- verser : ");
            IO.println("3- retirer : ");
            IO.println("4- deposit : ");
            IO.println("5- quitter : ");
            choix = scan.next();
            switch (choix) {
                case "1":
                    float montant = service.getMontant(reponse);
                    IO.println(montant + "en DH est : " + service.convertEurotoDH(montant));
                    break;
                case "2":
                    IO.println("verser l'argent : ");
                    IO.println("donner le nom de bénéficiaire : ");
                    String nom = scan.next();
                    IO.println("donner la somme d'argent a verse : ");
                    mt = scan.nextFloat();
                    if (service.getMontant(reponse) - mt < 0)
                    {
                        IO.println("montant insuffisant");
                    } else {
                        service.verser(reponse, nom, mt);
                    }
                    break;
                case "3":
                    IO.println("donner combien a retire : ");
                    mt = scan.nextFloat();
                    if (service.getMontant(reponse) - mt < 0)
                    {
                        IO.println("montant insuffisant");
                    } else {
                        service.retirer(reponse, mt);
                    }
                    break;
                case "4":
                    IO.println("donner combien a deposit : ");
                    mt = scan.nextFloat();
                    service.deposit(reponse, mt);
                    break;
                case "5":
                    break;
                default:
                    IO.println("operation invalide");
            }
            if (!"5".equals(choix))
            {
                IO.println("voulez vous continue (y) ? : ");
                choix = scan.next();
            }
        } while (Objects.equals(choix, "y"));
    } catch (Exception e) {
        IO.println(e);
    }
}