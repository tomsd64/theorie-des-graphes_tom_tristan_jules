package modele;

import java.util.ArrayList;

// un sommet = un point de la station (haut ou bas d'une piste, d'une remontee...)
public class Sommet {

    public String nom;
    public double altitude;

    // les liaisons qui partent de ce sommet (notre liste d'adjacence)
    public ArrayList<Liaison> voisins = new ArrayList<>();

    public Sommet(String nom, double altitude) {
        this.nom = nom;
        this.altitude = altitude;
    }
}
