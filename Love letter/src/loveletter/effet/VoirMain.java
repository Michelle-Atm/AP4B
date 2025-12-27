package loveletter.effet;
import loveletter.modele.*;

public class VoirMain implements EffetCarte {

    @Override
    public String executer(Etudiant joueurActif, Etudiant cible, Manche manche) {
        if (!estValide(joueurActif, cible)) {
            return "Cible protégée ou invalide!";
        }

        if (!cible.getMain().isEmpty()) {
            ActionAcademique carte = cible.getMain().get(0);
            return cible.getPseudo() + " a : " + carte.toString();
        }
        return "Main vide";
    }

    @Override
    public boolean estValide(Etudiant joueurActif, Etudiant cible) {
        return cible != null && !cible.isEstProtege()
                && !cible.isEstElimine()
                && !cible.equals(joueurActif);
    }
}
