package loveletter.modele;
import loveletter.effet.*;
import java.util.*;

public class Pioche {
    private List<ActionAcademique> cartes;

    public Pioche() {
        this.cartes = new ArrayList<>();
        initialiserCartes();
    }

    private void initialiserCartes() {
        for (int i = 0; i < 5; i++) {
            cartes.add(new ActionAcademique(1, "Rapport", "Deviner la carte d'un adversaire", new DevinerCarte()));
        }
        for (int i = 0; i < 2; i++) {
            cartes.add(new ActionAcademique(2, "Note", "Voir la main d'un adversaire", new VoirMain()));
        }
        for (int i = 0; i < 2; i++) {
        		
            cartes.add(new ActionAcademique(3, "Projet", "Comparer les cartes", new ComparerCartes()));
        }
        for (int i = 0; i < 2; i++) {
            cartes.add(new ActionAcademique(4, "Protection", "Se protéger jusqu'au prochain tour", new Proteger()));
        }
        for (int i = 0; i < 2; i++) {
            cartes.add(new ActionAcademique(5, "Rattrapage", "Forcer un adversaire à défausser", new DefausserMain()));
        }
        cartes.add(new ActionAcademique(6, "Échange", "Échanger sa main avec un adversaire", new EchangerAvecPioche()));
        cartes.add(new ActionAcademique(7, "Mémoire", "Pas d'effet spécial", new CartePrincipale()));
        cartes.add(new ActionAcademique(8, "Responsable", "Éliminé si défaussé", new CartePrincipale()));
    }

    public void melanger() {
        Collections.shuffle(cartes);
    }

    public ActionAcademique piocher() {
        if (!cartes.isEmpty()) {
            return cartes.remove(0);
        }
        return null;
    }

    public boolean estVide() {
        return cartes.isEmpty();
    }

    public int getNombreCartes() {
        return cartes.size();
    }
}
