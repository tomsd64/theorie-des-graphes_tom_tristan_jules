package modele;

import java.util.ArrayList;

// le chemin trouve, c'est juste la liste des liaisons a prendre
public class Itineraire {

    public ArrayList<Liaison> liaisons = new ArrayList<>();

    // on additionne les durees
    public double calculerDuree() {
        double total = 0;
        for (int i = 0; i < liaisons.size(); i++)
            total += liaisons.get(i).duree;
        return total;
    }

    // on additionne les longueurs
    public double calculerDistance() {
        double total = 0;
        for (int i = 0; i < liaisons.size(); i++)
            total += liaisons.get(i).longueur;
        return total;
    }
}
