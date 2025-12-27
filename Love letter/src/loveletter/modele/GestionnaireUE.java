package loveletter.modele;
import java.util.*;

public class GestionnaireUE {
    private List<Etudiant> etudiants;
    private Manche mancheActuelle;
    private int nombreManches;
    private int manchesJouees;

    public GestionnaireUE(List<Etudiant> etudiants, int nombreManches) {
        this.etudiants = etudiants;
        this.nombreManches = nombreManches;
        this.manchesJouees = 0;
    }

    public void demarrerPartie() {
        lancerNouvelleManche();
    }

    public void lancerNouvelleManche() {
        mancheActuelle = new Manche(etudiants);
        mancheActuelle.demarrerManche();
        manchesJouees++;
    }

    public boolean verifierFinPartie() {
        return manchesJouees >= nombreManches;
    }

    public Etudiant getGagnant() {
        Etudiant gagnant = etudiants.get(0);
        for (Etudiant e : etudiants) {
            if (e.getScore() > gagnant.getScore()) {
                gagnant = e;
            }
        }
        return gagnant;
    }

    public String afficherClassement() {
        List<Etudiant> classement = new ArrayList<>(etudiants);
        classement.sort((e1, e2) -> Integer.compare(e2.getScore(), e1.getScore()));

        StringBuilder sb = new StringBuilder("=== CLASSEMENT ===\n\n");
        int position = 1;
        for (Etudiant e : classement) {
            sb.append(position++).append(". ")
              .append(e.getPseudo())
              .append(" : ")
              .append(e.getScore())
              .append(" points\n");
        }
        return sb.toString();
    }

    public List<Etudiant> getEtudiants() { return etudiants; }
    public Manche getMancheActuelle() { return mancheActuelle; }
    public int getManchesJouees() { return manchesJouees; }
    public int getNombreManches() { return nombreManches; }
}
