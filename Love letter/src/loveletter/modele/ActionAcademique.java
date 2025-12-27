package loveletter.modele;
import loveletter.effet.EffetCarte;

public class ActionAcademique {
    private int valeur;
    private String nom;
    private String description;
    private EffetCarte effet;

    public ActionAcademique(int valeur, String nom, String description, EffetCarte effet) {
        this.valeur = valeur;
        this.nom = nom;
        this.description = description;
        this.effet = effet;
    }

    public String appliquerEffet(Etudiant joueurActif, Etudiant cible, Manche manche) {
        return effet.executer(joueurActif, cible, manche);
    }

    public int getValeur() { return valeur; }
    public String getNom() { return nom; }
    public String getDescription() { return description; }
    public EffetCarte getEffet() { return effet; }

    @Override
    public String toString() {
        return nom + " (" + valeur + ")";
    }
}
