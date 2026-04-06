import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.sql.*;

public class DatabaseAppImpl extends UnicastRemoteObject implements DatabaseApp {

    private final Connection conn;

    protected DatabaseAppImpl() throws RemoteException {
        super();
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");


            String url = "jdbc:mysql://localhost:3306/javarmi";
            String user = "root";


            String password = "";
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("connextion a base de donnees avec succes");

        } catch (ClassNotFoundException e) {
            IO.println(e);
            throw new RemoteException("driver not found");
        } catch (SQLException e) {
            IO.println(e);
            throw new RemoteException("connection echec");
        }
    }

    @Override
    public String insererUser(String nom, String mot_passe, float montant) throws RemoteException {
        try {
            String sql = "INSERT INTO persone (nom, mot_passe, montant) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nom);
            stmt.setString(2, mot_passe);
            stmt.setFloat(3, montant);
            stmt.executeUpdate();
            return "ligne inserer avec succes";
        } catch (SQLException e) {
            return "Error: " + e.getMessage();
        }
    }

    @Override
    public String supprUser(int id) throws RemoteException {
        try {
            String sql = "DELETE FROM persone WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            return (rows > 0) ? "supprimer avec succes" : "ligne ne pas trouver";
        } catch (SQLException e) {
            return "Error: " + e.getMessage();
        }
    }

    @Override
    public float getMontant(int id) throws RemoteException, SQLException {
        String sql = "SELECT montant FROM persone WHERE id = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        ResultSet reponse = stmt.executeQuery();
        reponse.next();
        return Float.parseFloat(reponse.getString("montant"));
    }

    @Override
    public void verser(int id, String nom, float montant) throws RemoteException {
        try {
            String sql = "UPDATE persone SET montant = montant + ? WHERE nom = ?";
            String sql1 = "UPDATE persone SET montant = montant - ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setFloat(1, montant);
            stmt.setString(2, nom);
            stmt.executeUpdate();
            stmt = conn.prepareStatement(sql1);
            stmt.setFloat(1, montant);
            stmt.setInt(2, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int connect(String nom, String mot_passe) throws RemoteException, SQLException {
        String sql = "SELECT id FROM persone WHERE nom = ? and mot_passe = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, nom);
        stmt.setString(2, mot_passe);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            return Integer.parseInt(rs.getString("id"));
        } else {
            return 0;
        }
    }

    @Override
    public void retirer(int id, float montant) throws RemoteException, SQLException {
        String sql = "UPDATE persone SET montant = montant - ? WHERE id = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setFloat(1, montant);
        stmt.setInt(2, id);
        stmt.executeUpdate();
    }

    @Override
    public void deposit(int id, float montant) throws RemoteException, SQLException {
        String sql = "UPDATE persone SET montant = montant + ? WHERE id = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setFloat(1, montant);
        stmt.setInt(2, id);
        stmt.executeUpdate();
    }
    @Override
    public float convertEurotoDH(float montant) throws RemoteException{
        return montant * 11;
    }
}
