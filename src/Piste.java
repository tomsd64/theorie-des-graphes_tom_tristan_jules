package modele;

// une piste ca descend, difficulte 1 = facile et 2 = difficile
public class Piste extends Liaison {

    public int difficulte;

    public Piste(String nom, Sommet depart, Sommet arrivee,
                 double duree, int difficulte, double longueur) {
        super(nom, depart, arrivee, duree, longueur);
        this.difficulte = difficulte;
    }

    // on redefinit la methode : si la piste est fermee personne peut la prendre,
    // et une piste difficile c'est que pour les confirmes
    public boolean estAccessible(int niveau) {
        if (ouverte == false)
            return false;
        if (difficulte == 1)
            return true;
        else
            return niveau == 2;
    }
}
