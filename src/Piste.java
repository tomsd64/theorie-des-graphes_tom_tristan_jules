public class Piste extends Liaison {

    int difficulte;

    public Piste(String nom, Sommet depart, Sommet arrivee,
                 double duree, int difficulte) {
        super(nom, depart, arrivee, duree);
        this.difficulte = difficulte;
    }

    public boolean estAccessible(int niveau) {
        if (difficulte == 1)
            return true;
        else
            return niveau == 2;
    }
}
