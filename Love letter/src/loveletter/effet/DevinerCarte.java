package loveletter.effet;
import loveletter.modele.*;

public class DevinerCarte implements EffetCarte {

    @Override
    public String executer(Etudiant joueurActif, Etudiant cible, Manche manche) {
        if (!estValide(joueurActif, cible)) {
            return "Cible protégée ou invalide!";
        }
        return "Devinez la carte de " + cible.getPseudo() + " (implémentez la logique)";
    }

    @Override
    public boolean estValide(Etudiant joueurActif, Etudiant cible) {
        return cible != null && !cible.isEstProtege()
                && !cible.isEstElimine()
                && !cible.equals(joueurActif);
    }
}
