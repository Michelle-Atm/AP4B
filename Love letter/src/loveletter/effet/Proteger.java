package loveletter.effet;
import loveletter.modele.*;

public class Proteger implements EffetCarte {

    @Override
    public String executer(Etudiant joueurActif, Etudiant cible, Manche manche) {
        joueurActif.setEstProtege(true);
        return "Vous êtes protégé jusqu'au prochain tour!";
    }

    @Override
    public boolean estValide(Etudiant joueurActif, Etudiant cible) {
        return true;
    }
}
