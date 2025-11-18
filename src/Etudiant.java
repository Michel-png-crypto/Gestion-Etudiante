import java.sql.*;
import java.util.ArrayList;

public class Etudiant {

    private int id;
    private String nom;
    private float moyenne;
    private String avis;
    private ArrayList<Notation> notes;

    public Etudiant(String nom) {
        this.nom = nom;
        this.notes = new ArrayList<>();
    }

    public Etudiant(int id, String nom, float moyenne, String avis) {
        this.id = id;
        this.nom = nom;
        this.moyenne = moyenne;
        this.avis = avis;
        this.notes = new ArrayList<>();
    }

    // Ajouter une note en BD
    public void ajouterNote(float note, float coef) throws Exception {
        Connection conn = GestionDB.getConnection();
        var stmt = conn.prepareStatement(
                "INSERT INTO notations(etudiant_id, note, coef) VALUES (?, ?, ?)"
        );
        stmt.setInt(1, id);
        stmt.setFloat(2, note);
        stmt.setFloat(3, coef);
        stmt.executeUpdate();

        notes.add(new Notation(note, coef));
    }

    // Charger les notes depuis la BD
    public void chargerNotes() throws Exception {
        Connection conn = GestionDB.getConnection();
        var stmt = conn.prepareStatement(
                "SELECT note, coef FROM notations WHERE etudiant_id = ?"
        );
        stmt.setInt(1, id);
        var rs = stmt.executeQuery();

        notes.clear();
        while (rs.next()) {
            notes.add(new Notation(rs.getFloat("note"), rs.getFloat("coef")));
        }
    }

    // Calcul moyenne
    public void calculerMoyenne() {
        float total = 0, coefTotal = 0;

        for (Notation n : notes) {
            total += n.getNote() * n.getCoef();
            coefTotal += n.getCoef();
        }

        if (coefTotal > 0)
            moyenne = total / coefTotal;
        else
            moyenne = 0;

        avis = (moyenne >= 10) ? "Admis" : "Échec";
    }

    // Mise à jour en BD
    public void majBD() throws Exception {
        Connection conn = GestionDB.getConnection();
        var stmt = conn.prepareStatement(
                "UPDATE etudiants SET moyenne = ?, avis = ? WHERE id = ?"
        );
        stmt.setFloat(1, moyenne);
        stmt.setString(2, avis);
        stmt.setInt(3, id);
        stmt.executeUpdate();
    }

    // Affichage
    public void afficher() {
        System.out.println("\n=== Étudiant ===");
        System.out.println("Nom : " + nom);
        System.out.println("Moyenne : " + moyenne);
        System.out.println("Avis : " + avis);

        System.out.println("\nNotes :");
        for (Notation n : notes) n.afficher();
    }

    public int getId() { return id; }

    // Insérer un étudiant en BD et récupérer son ID
    public void enregistrerDansBD() throws Exception {
        Connection conn = GestionDB.getConnection();
        var stmt = conn.prepareStatement(
                "INSERT INTO etudiants(name, moyenne, avis) VALUES (?, ?, ?)",
                Statement.RETURN_GENERATED_KEYS
        );
        stmt.setString(1, nom);
        stmt.setFloat(2, 0);
        stmt.setString(3, "En attente");
        stmt.executeUpdate();

        var keys = stmt.getGeneratedKeys();
        if (keys.next()) id = keys.getInt(1);
    }
}
