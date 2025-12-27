package loveletter.modele;
import java.util.*;

public class Manche {
    private int tourActuel;
    private Etudiant etudiantActif;
    private List<ActionAcademique> defausse;
    private Pioche pioche;
    private List<Etudiant> etudiants;
    private int indexJoueurActif;

    public Manche(List<Etudiant> etudiants) {
        this.etudiants = etudiants;
        this.defausse = new ArrayList<>();
        this.pioche = new Pioche();
        this.tourActuel = 1;
        this.indexJoueurActif = 0;
    }

    public void demarrerManche() {
        for (Etudiant e : etudiants) {
            e.reinitialiserPourManche();
        }
        pioche.melanger();
        distribuerCartes();
        etudiantActif = etudiants.get(0);
    }

    public void distribuerCartes() {
        for (Etudiant e : etudiants) {
            if (!e.isEstElimine()) {
                ActionAcademique carte = pioche.piocher();
                if (carte != null) {
                    e.piocherCarte(carte);
                }
            }
        }
    }

    public void distribuerCarteTourActuel() {
        if (etudiantActif != null && !etudiantActif.isEstElimine()) {
            ActionAcademique carte = pioche.piocher();
            if (carte != null) {
                etudiantActif.piocherCarte(carte);
            }
        }
    }

    public void passerAuSuivant() {
        if (etudiantActif != null) {
            etudiantActif.setEstProtege(false);
        }

        do {
            indexJoueurActif = (indexJoueurActif + 1) % etudiants.size();
            etudiantActif = etudiants.get(indexJoueurActif);
        } while (etudiantActif.isEstElimine() && getJoueursEnJeu() > 1);

        tourActuel++;
    }

    public boolean verifierFinManche() {
        return getJoueursEnJeu() <= 1 || pioche.estVide();
    }

    public Etudiant determinerGagnant() {
        List<Etudiant> candidats = new ArrayList<>();
        for (Etudiant e : etudiants) {
            if (!e.isEstElimine()) {
                candidats.add(e);
            }
        }

        if (candidats.size() == 1) return candidats.get(0);

        Etudiant gagnant = candidats.get(0);
        for (Etudiant e : candidats) {
            if (!e.getMain().isEmpty() && !gagnant.getMain().isEmpty()) {
                if (e.getMain().get(0).getValeur() > gagnant.getMain().get(0).getValeur()) {
                    gagnant = e;
                }
            }
        }
        return gagnant;
    }

    public void ajouterADefausse(ActionAcademique carte) {
        defausse.add(carte);
    }

    private int getJoueursEnJeu() {
        int count = 0;
        for (Etudiant e : etudiants) {
            if (!e.isEstElimine()) count++;
        }
        return count;
    }

    public int getTourActuel() { return tourActuel; }
    public Etudiant getEtudiantActif() { return etudiantActif; }
    public List<ActionAcademique> getDefausse() { return defausse; }
    public Pioche getPioche() { return pioche; }
    public List<Etudiant> getEtudiants() { return etudiants; }
}
