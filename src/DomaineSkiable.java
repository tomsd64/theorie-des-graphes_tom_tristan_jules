package modele;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

// notre graphe : la liste des sommets et la liste des liaisons de la station
public class DomaineSkiable {

    public String nom;
    public ArrayList<Sommet> sommets = new ArrayList<>();
    public ArrayList<Liaison> liaisons = new ArrayList<>();

    public DomaineSkiable(String nom) {
        this.nom = nom;
    }

    // ajout des sommets et des liaisons

    public void ajouterSommet(Sommet s) {
        sommets.add(s);
    }

    // on met la liaison dans la liste et aussi dans les voisins de son sommet de depart
    public void ajouterLiaison(Liaison l) {
        liaisons.add(l);
        l.depart.voisins.add(l);
    }

    // pour retrouver un sommet ou une liaison avec son nom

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

    // affiche tout le domaine (pour le choix 4 du menu)

    public void afficherEtat() {
        int ouvertes = 0;

        System.out.println("\n===== ETAT DU DOMAINE : " + nom + " =====");

        // les sommets et leur altitude
        System.out.println("\nSommets (" + sommets.size() + ") :");
        for (int i = 0; i < sommets.size(); i++) {
            Sommet s = sommets.get(i);
            System.out.println("  " + s.nom + " - " + s.altitude + " m");
        }

        // les pistes, on les trouve avec instanceof
        System.out.println("\nPistes :");
        for (int i = 0; i < liaisons.size(); i++) {
            Liaison l = liaisons.get(i);
            if (l instanceof Piste) {
                Piste p = (Piste) l;
                String niveau;
                if (p.difficulte == 1)
                    niveau = "facile";
                else
                    niveau = "difficile";
                System.out.println("  " + etat(l) + " " + p.nom + " (" + p.depart.nom + " -> " + p.arrivee.nom
                        + ", " + niveau + ", " + p.duree + " min, " + p.longueur + " m)");
            }
        }

        // pareil pour les remontees
        System.out.println("\nRemontees :");
        for (int i = 0; i < liaisons.size(); i++) {
            Liaison l = liaisons.get(i);
            if (l instanceof RemonteeMecanique) {
                RemonteeMecanique r = (RemonteeMecanique) l;
                System.out.println("  " + etat(l) + " " + r.nom + " (" + r.type + ", " + r.depart.nom + " -> "
                        + r.arrivee.nom + ", " + r.duree + " min, " + r.longueur + " m)");
            }
        }

        // on compte combien sont ouvertes
        for (int i = 0; i < liaisons.size(); i++)
            if (liaisons.get(i).ouverte)
                ouvertes++;
        System.out.println("\nBilan : " + ouvertes + " ouvertes, " + (liaisons.size() - ouvertes)
                + " fermees sur " + liaisons.size() + " liaisons");
    }

    public String etat(Liaison l) {
        if (l.ouverte)
            return "[OUVERTE]";
        else
            return "[FERMEE] ";
    }

    // on lit les 3 fichiers du dossier du domaine
    // une ligne = un element, les infos sont separees par des ;
    // on saute les lignes vides et celles avec # (c'est nos commentaires)

    public void chargerDonnees(String dossier) throws FileNotFoundException {

        // les sommets : nom;altitude
        Scanner sc = new Scanner(new File(dossier + "/sommets.txt"));
        while (sc.hasNextLine()) {
            String ligne = sc.nextLine().trim();
            if (ligne.isEmpty() || ligne.startsWith("#"))
                continue;
            String[] t = ligne.split(";");
            ajouterSommet(new Sommet(t[0], Double.parseDouble(t[1])));
        }
        sc.close();

        // les pistes : nom;depart;arrivee;duree;difficulte;longueur
        sc = new Scanner(new File(dossier + "/pistes.txt"));
        while (sc.hasNextLine()) {
            String ligne = sc.nextLine().trim();
            if (ligne.isEmpty() || ligne.startsWith("#"))
                continue;
            String[] t = ligne.split(";");
            ajouterLiaison(new Piste(t[0], getSommet(t[1]), getSommet(t[2]),
                    Double.parseDouble(t[3]), Integer.parseInt(t[4]), Double.parseDouble(t[5])));
        }
        sc.close();

        // les remontees : nom;depart;arrivee;duree;type;longueur
        sc = new Scanner(new File(dossier + "/remontees.txt"));
        while (sc.hasNextLine()) {
            String ligne = sc.nextLine().trim();
            if (ligne.isEmpty() || ligne.startsWith("#"))
                continue;
            String[] t = ligne.split(";");
            ajouterLiaison(new RemonteeMecanique(t[0], getSommet(t[1]), getSommet(t[2]),
                    Double.parseDouble(t[3]), t[4], Double.parseDouble(t[5])));
        }
        sc.close();
    }
}
