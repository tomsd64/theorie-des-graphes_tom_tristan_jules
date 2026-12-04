import java.util.ArrayList;

public class Itineraire {

    ArrayList<Liaison> liaisons = new ArrayList<>();

    public double calculerDuree() {
        double total = 0;
        for (Liaison l : liaisons)
            total += l.duree;
        return total;
    }
}
