import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class DomaineSkiable {

    ArrayList<Sommet> sommets = new ArrayList<>();
    ArrayList<Liaison> liaisons = new ArrayList<>();

    public void ajouterSommet(Sommet s) {
        sommets.add(s);
    }

    public void ajouterLiaison(Liaison l) {
        liaisons.add(l);
        l.depart.voisins.add(l);
    }

    public Sommet getSommet(String nom) {
        for (int i = 0; i < sommets.size(); i++)
            if (sommets.get(i).nom.equalsIgnoreCase(nom))
                return sommets.get(i);
        return null;
    }

    public Liaison getLiaison(String nom) {
        for (int i = 0; i < liaisons.size(); i++)
            if (liaisons.get(i).nom.equalsIgnoreCase(nom))
                return liaisons.get(i);
        return null;
    }

    public void chargerDonnees() throws FileNotFoundException {

        Scanner sc = new Scanner(new File("sommets.txt"));
        while (sc.hasNextLine()) {
            String[] t = sc.nextLine().trim().split(";");
            ajouterSommet(new Sommet(t[0], Double.parseDouble(t[1])));
        }
        sc.close();

        sc = new Scanner(new File("pistes.txt"));
        while (sc.hasNextLine()) {
            String[] t = sc.nextLine().trim().split(";");
            ajouterLiaison(new Piste(t[0], getSommet(t[1]), getSommet(t[2]),
                    Double.parseDouble(t[3]), Integer.parseInt(t[4]), Double.parseDouble(t[5])));
        }
        sc.close();

        sc = new Scanner(new File("remontees.txt"));
        while (sc.hasNextLine()) {
            String[] t = sc.nextLine().trim().split(";");
            ajouterLiaison(new RemonteeMecanique(t[0], getSommet(t[1]), getSommet(t[2]),
                    Double.parseDouble(t[3]), t[4], Double.parseDouble(t[5])));
        }
        sc.close();
    }
}
