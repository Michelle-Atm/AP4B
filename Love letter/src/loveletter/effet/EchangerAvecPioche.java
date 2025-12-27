package loveletter.effet;
import loveletter.modele.*;

public class EchangerAvecPioche implements EffetCarte {

    @Override
    public String executer(Etudiant joueurActif, Etudiant cible, Manche manche) {
        if (!estValide(joueurActif, cible)) {
            return "Cible protégée ou invalide!";
        }

        if (!joueurActif.getMain().isEmpty() && !cible.getMain().isEmpty()) {
            ActionAcademique carteJoueur = joueurActif.getMain().get(0);
            ActionAcademique carteCible = cible.getMain().get(0);

            joueurActif.defausserCarte(carteJoueur);
            cible.defausserCarte(carteCible);

            joueurActif.piocherCarte(carteCible);
            cible.piocherCarte(carteJoueur);

            return "Mains échangées avec " + cible.getPseudo();
        }
        return "Impossible d'échanger";
    }

    @Override
    public boolean estValide(Etudiant joueurActif, Etudiant cible) {
        return cible != null && !cible.isEstProtege()
                && !cible.isEstElimine()
                && !cible.equals(joueurActif);
    }
}
