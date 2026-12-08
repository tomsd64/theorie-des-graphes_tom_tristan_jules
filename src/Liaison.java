package modele;

// une liaison = un arc du graphe, Piste et RemonteeMecanique heritent de cette classe
public class Liaison {

    public String nom;
    public Sommet depart, arrivee;
    public double duree;      // en min
    public double longueur;   // en m
    public boolean ouverte = true;   // l'admin peut la changer

    public Liaison(String nom, Sommet depart, Sommet arrivee, double duree, double longueur) {
        this.nom = nom;
        this.depart = depart;
        this.arrivee = arrivee;
        this.duree = duree;
        this.longueur = longueur;
    }

    // une remontee c'est pour tout le monde, il faut juste qu'elle soit ouverte
    public boolean estAccessible(int niveau) {
        return ouverte;
    }
}
