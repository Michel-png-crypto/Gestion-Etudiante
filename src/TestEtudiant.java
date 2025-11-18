public class TestEtudiant {

    public static void main(String[] args) {
        try {
            // 1. Créer un étudiant
            Etudiant e = new Etudiant("Michel");
            e.enregistrerDansBD(); // Insert + récupère ID

            // 2. Ajouter des notes
            e.ajouterNote(15, 2);
            e.ajouterNote(8, 1);
            e.ajouterNote(12, 3);

            // 3. Recharger les notes depuis la BD
            e.chargerNotes();

            // 4. Calculer la moyenne
            e.calculerMoyenne();

            // 5. Mettre à jour l'étudiant en BD
            e.majBD();

            // 6. Afficher
            e.afficher();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
