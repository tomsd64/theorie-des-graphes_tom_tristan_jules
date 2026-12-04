public class Liaison {

    String nom;
    Sommet depart, arrivee;
    double duree;

    public Liaison(String nom, Sommet depart, Sommet arrivee, double duree) {
        this.nom = nom;
        this.depart = depart;
        this.arrivee = arrivee;
        this.duree = duree;
    }

    public boolean estAccessible(int niveau) {
        return true;
    }
}
