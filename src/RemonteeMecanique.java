package modele;

// une remontee ca monte (telesiege, telecabine ou teleski)
public class RemonteeMecanique extends Liaison {

    public String type;

    public RemonteeMecanique(String nom, Sommet depart, Sommet arrivee,
                             double duree, String type, double longueur) {
        super(nom, depart, arrivee, duree, longueur);
        this.type = type;
    }
}
