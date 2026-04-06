import java.rmi.Remote;
import java.rmi.RemoteException;
import java.sql.SQLException;

public interface DatabaseApp extends Remote{
    String insererUser(String nom,String mot_passe, float montant) throws RemoteException;
    String supprUser(int id) throws RemoteException;
    float getMontant(int id) throws RemoteException, SQLException;
    void verser(int id, String nom, float montant) throws RemoteException;
    int connect(String nom, String mot_passe) throws RemoteException, SQLException;
    void retirer(int id, float montant) throws RemoteException, SQLException;
    void deposit(int id, float montant)  throws RemoteException, SQLException;
    float convertEurotoDH(float montant) throws RemoteException;
}