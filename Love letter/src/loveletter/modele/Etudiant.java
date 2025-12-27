package loveletter.modele;
import java.util.ArrayList;
import java.util.List;

public class Etudiant {
    private String pseudo;
    private List<ActionAcademique> main;
    private boolean estElimine;
    private boolean estProtege;
    private int score;

    public Etudiant(String pseudo) {
        this.pseudo = pseudo;
        this.main = new ArrayList<>();
        this.estElimine = false;
        this.estProtege = false;
        this.score = 0;
    }

    public void piocherCarte(ActionAcademique carte) {
        if (main.size() < 2) {
            main.add(carte);
        }
    }

    public void jouerCarte(ActionAcademique carte) {
        main.remove(carte);
    }

    public void defausserCarte(ActionAcademique carte) {
        main.remove(carte);
    }

    public void ajouterPoints(int points) {
        this.score += points;
    }

    public void reinitialiserPourManche() {
        this.main.clear();
        this.estElimine = false;
        this.estProtege = false;
    }

    public String getPseudo() { return pseudo; }
    public List<ActionAcademique> getMain() { return main; }
    public boolean isEstElimine() { return estElimine; }
    public void setEstElimine(boolean estElimine) { this.estElimine = estElimine; }
    public boolean isEstProtege() { return estProtege; }
    public void setEstProtege(boolean estProtege) { this.estProtege = estProtege; }
    public int getScore() { return score; }
}
