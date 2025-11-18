import java.sql.Connection;
import java.sql.DriverManager;

public class GestionDB {

    private static final String URL = "jdbc:mysql://localhost:4240/etudiants";
    private static final String USER = "root";
    private static final String PASS = "root";

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Connexion réussie !");
            return conn;
        } catch (Exception e) {
            System.out.println("Erreur connexion BD");
            e.printStackTrace();
            return null;
        }
    }
}
