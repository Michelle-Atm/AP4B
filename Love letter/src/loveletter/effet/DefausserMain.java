package loveletter.effet;
import loveletter.modele.*;

public class DefausserMain implements EffetCarte {

    @Override
    public String executer(Etudiant joueurActif, Etudiant cible, Manche manche) {
        if (!estValide(joueurActif, cible)) {
            return "Cible protégée ou invalide!";
        }

        if (!cible.getMain().isEmpty()) {
            ActionAcademique carte = cible.getMain().get(0);
            cible.defausserCarte(carte);
            manche.ajouterADefausse(carte);

            if (carte.getValeur() == 8) {
                cible.setEstElimine(true);
                return cible.getPseudo() + " a défaussé le Responsable et est éliminé!";
            }

            ActionAcademique nouvelleCarte = manche.getPioche().piocher();
            if (nouvelleCarte != null) {
                cible.piocherCarte(nouvelleCarte);
            }

            return cible.getPseudo() + " a défaussé " + carte.getNom();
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
