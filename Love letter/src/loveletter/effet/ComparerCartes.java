package loveletter.effet;
import loveletter.modele.*;

public class ComparerCartes implements EffetCarte {

    @Override
    public String executer(Etudiant joueurActif, Etudiant cible, Manche manche) {
        if (!estValide(joueurActif, cible)) {
            return "Cible protégée ou invalide!";
        }

        if (!joueurActif.getMain().isEmpty() && !cible.getMain().isEmpty()) {
            int valeurJoueur = joueurActif.getMain().get(0).getValeur();
            int valeurCible = cible.getMain().get(0).getValeur();

            if (valeurJoueur > valeurCible) {
                cible.setEstElimine(true);
                return cible.getPseudo() + " est éliminé!";
            } else if (valeurCible > valeurJoueur) {
                joueurActif.setEstElimine(true);
                return "Vous êtes éliminé!";
            } else {
                return "Égalité! Personne n'est éliminé.";
            }
        }
        return "Impossible de comparer";
    }

    @Override
    public boolean estValide(Etudiant joueurActif, Etudiant cible) {
        return cible != null && !cible.isEstProtege()
                && !cible.isEstElimine()
                && !cible.equals(joueurActif);
    }
}
