import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Date;

public class ImplServiceDistant extends UnicastRemoteObject implements InterfServiceDistant {
    private double solde;

    public ImplServiceDistant() throws RemoteException {
    }
    public Date getServerDate() throws RemoteException {
        return new Date();
    }
    public double convertEurotoDH(double montant) throws RemoteException {
        return montant * 11.3;
    }
    public double verser(double mt) throws RemoteException
    {
        this.solde = this.solde + mt;
        return this.solde;
    }
    public double retirer(double mt) throws NegatifException, RemoteException
    {
        if (this.solde - mt < 0) {
            throw new NegatifException("vous ne pouvez pas retirer");
        } else {
            this.solde = this.solde - mt;
            return mt;
        }
    }
    public void afficher () throws RemoteException
    {
        System.out.println("solde : " + this.solde);
    }
}
