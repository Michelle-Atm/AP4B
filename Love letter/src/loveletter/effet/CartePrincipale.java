package loveletter.effet;
import loveletter.modele.*;

public class CartePrincipale implements EffetCarte {

    @Override
    public String executer(Etudiant joueurActif, Etudiant cible, Manche manche) {
        return "Aucun effet spécial";
    }

    @Override
    public boolean estValide(Etudiant joueurActif, Etudiant cible) {
        return true;
    }
}
