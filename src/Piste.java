public class Piste extends Liaison {

    int difficulte;

    public Piste(String nom, Sommet depart, Sommet arrivee,
                 double duree, int difficulte, double longueur) {
        super(nom, depart, arrivee, duree, longueur);
        this.difficulte = difficulte;
    }

    public boolean estAccessible(int niveau) {
        if (ouverte == false)
            return false;
        if (difficulte == 1)
            return true;
        else
            return niveau == 2;
    }
}
