public class Liaison {

    String nom;
    Sommet depart, arrivee;
    double duree;
    double longueur;
    boolean ouverte = true;

    public Liaison(String nom, Sommet depart, Sommet arrivee, double duree, double longueur) {
        this.nom = nom;
        this.depart = depart;
        this.arrivee = arrivee;
        this.duree = duree;
        this.longueur = longueur;
    }

    public boolean estAccessible(int niveau) {
        return ouverte;
    }
}
