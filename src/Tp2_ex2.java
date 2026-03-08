import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Tp2_ex2 {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.createRegistry(1099);
            ImplServiceDistant od = new ImplServiceDistant();
            Naming.rebind("rmi://localhost:1099/SD", od);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
