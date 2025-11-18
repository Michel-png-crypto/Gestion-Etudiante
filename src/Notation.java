public class Notation {

    private float note;
    private float coef;

    public Notation(float note, float coef) {
        this.note = note;
        this.coef = coef;
    }

    public float getNote() { return note; }
    public float getCoef() { return coef; }

    public void setNote(float note) {
        this.note = note;
    }

    public void setCoef(float coef) {
        this.coef = coef;
    }

    public void afficher() {
        System.out.println("Note : " + note + " | Coef : " + coef);
    }
}
