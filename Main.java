import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws FileNotFoundException {

        Scanner sc = new Scanner(System.in);
        DomaineSkiable domaine = new DomaineSkiable();

        domaine.chargerDonnees();
        Plan.afficher();

        int choix = -1;

        while (choix != 0) {
            System.out.println("\nSNOWRIDE =====");
            System.out.println("1. Rechercher un itineraire");
            System.out.println("2. Lancer les tests");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();

            if (choix == 1) {
                System.out.print("Sommets :");
                for (int i = 0; i < domaine.sommets.size(); i++)
                    System.out.print(" " + domaine.sommets.get(i).nom);
                System.out.println();

                System.out.print("Sommet de depart : ");
                Sommet depart = domaine.getSommet(sc.next());
                System.out.print("Sommet d'arrivee : ");
                Sommet arrivee = domaine.getSommet(sc.next());

                if (depart == null || arrivee == null) {
                    System.out.println("Sommet inconnu");
                    continue;
                }

                System.out.print("Niveau (1 debutant, 2 confirme) : ");
                int niveau = sc.nextInt();
                System.out.print("Critere (duree ou distance) : ");
                String critere = sc.next();
                Skieur skieur = new Skieur(niveau);
                Itineraire chemin = skieur.rechercherItineraire(domaine, depart, arrivee, critere);

                if (chemin == null) {
                    System.out.println("Aucun itineraire accessible");
                } else {
                    System.out.println("Itineraire :");
                    for (int i = 0; i < chemin.liaisons.size(); i++) {
                        Liaison l = chemin.liaisons.get(i);
                        System.out.println("  " + l.nom + " (" + l.depart.nom + " -> " + l.arrivee.nom + ")");
                    }
                    System.out.println("Duree : " + chemin.calculerDuree() + " min");
                    System.out.println("Distance : " + chemin.calculerDistance() + " m");
                }

            }

            if (choix == 2) {
                Test.lancer(domaine);
            }
        }
        sc.close();
        System.exit(0);
    }
}
