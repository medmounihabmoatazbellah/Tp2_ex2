import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.Date;

public interface InterfServiceDistant extends Remote {
    public void afficher() throws RemoteException;
    public Date getServerDate() throws RemoteException;
    public double convertEurotoDH(double montant) throws RemoteException;
    public double verser(double mt) throws RemoteException;
    public double retirer(double mt) throws NegatifException, RemoteException;
}
