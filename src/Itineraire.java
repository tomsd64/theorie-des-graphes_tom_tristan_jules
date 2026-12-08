import java.util.ArrayList;

public class Itineraire {

    ArrayList<Liaison> liaisons = new ArrayList<>();

    public double calculerDuree() {
        double total = 0;
        for (int i = 0; i < liaisons.size(); i++)
            total += liaisons.get(i).duree;
        return total;
    }

    public double calculerDistance() {
        double total = 0;
        for (int i = 0; i < liaisons.size(); i++)
            total += liaisons.get(i).longueur;
        return total;
    }
}
