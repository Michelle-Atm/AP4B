package loveletter.effet;
import loveletter.modele.*;

public interface EffetCarte {
    String executer(Etudiant joueurActif, Etudiant cible, Manche manche);
    boolean estValide(Etudiant joueurActif, Etudiant cible);
}
