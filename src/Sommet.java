import java.util.ArrayList;

public class Sommet {

    String nom;
    double altitude;
    ArrayList<Liaison> voisins = new ArrayList<>();

    public Sommet(String nom, double altitude) {
        this.nom = nom;
        this.altitude = altitude;
    }
}
