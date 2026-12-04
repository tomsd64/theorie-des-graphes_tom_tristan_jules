public class RemonteeMecanique extends Liaison {

    String type;

    public RemonteeMecanique(String nom, Sommet depart, Sommet arrivee,
                             double duree, String type) {
        super(nom, depart, arrivee, duree);
        this.type = type;
    }
}
