package app;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;

import modele.Administrateur;
import modele.DomaineSkiable;
import modele.Itineraire;
import modele.Liaison;
import modele.Skieur;
import modele.Sommet;
import test.Test;
import vue.Plan;

// classe principale avec le menu en console
public class Main {

    // on affiche les dossiers de domaines et on charge celui que l'utilisateur choisit
    public static DomaineSkiable choisirDomaine(Scanner sc) throws FileNotFoundException {
        File[] dossiers = new File("domaines").listFiles(File::isDirectory);
        Arrays.sort(dossiers);   // pour avoir toujours le meme ordre

        System.out.println("\nDomaines disponibles :");
        for (int i = 0; i < dossiers.length; i++)
            System.out.println((i + 1) + ". " + dossiers[i].getName());
        System.out.print("Choix du domaine : ");
        int n = sc.nextInt();
        if (n < 1 || n > dossiers.length)
            n = 1;

        DomaineSkiable domaine = new DomaineSkiable(dossiers[n - 1].getName());
        domaine.chargerDonnees(dossiers[n - 1].getPath());
        Plan.afficher(dossiers[n - 1].getPath());
        System.out.println("Domaine " + domaine.nom + " charge : " + domaine.sommets.size()
                + " sommets, " + domaine.liaisons.size() + " liaisons");
        return domaine;
    }

    public static void main(String[] args) throws FileNotFoundException {

        Scanner sc = new Scanner(System.in);
        Administrateur admin = new Administrateur();
        DomaineSkiable domaine = choisirDomaine(sc);

        int choix = -1;

        while (choix != 0) {

            // menu principal
            System.out.println("\nSNOWRIDE - " + domaine.nom);
            System.out.println("1. Rechercher un itineraire");
            System.out.println("2. Lancer les tests");
            System.out.println("3. Mode administrateur");
            System.out.println("4. Afficher l'etat du domaine");
            System.out.println("5. Changer de domaine");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();

            // choix 1 : recherche d'itineraire
            if (choix == 1) {
                System.out.print("Sommets :");
                for (int i = 0; i < domaine.sommets.size(); i++)
                    System.out.print(" " + domaine.sommets.get(i).nom);
                System.out.println();

                // on demande le depart et l'arrivee
                System.out.print("Sommet de depart : ");
                Sommet depart = domaine.getSommet(sc.next());
                System.out.print("Sommet d'arrivee : ");
                Sommet arrivee = domaine.getSommet(sc.next());

                if (depart == null || arrivee == null) {
                    System.out.println("Sommet inconnu");
                    continue;
                }

                // on demande le niveau et le critere puis on lance la recherche
                System.out.print("Niveau (1 debutant, 2 confirme) : ");
                int niveau = sc.nextInt();
                System.out.print("Critere (duree ou distance) : ");
                String critere = sc.next();
                Skieur skieur = new Skieur(niveau);
                Itineraire chemin = skieur.rechercherItineraire(domaine, depart, arrivee, critere);

                // on affiche le resultat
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

            // choix 2 : les tests
            if (choix == 2) {
                Test.lancer();
            }

            // choix 3 : l'admin ouvre ou ferme une piste / remontee
            if (choix == 3) {
                System.out.println("\nEtat des pistes et remontees :");
                admin.afficherEtat(domaine);

                sc.nextLine();   // sinon le nextLine d'apres est vide a cause du nextInt
                System.out.print("Nom de la piste ou remontee : ");
                Liaison l = domaine.getLiaison(sc.nextLine().trim());

                if (l == null) {
                    System.out.println("Liaison inconnue");
                    continue;
                }

                System.out.print("1. Ouvrir  2. Fermer : ");
                int action = sc.nextInt();
                if (action == 1) {
                    admin.ouvrirLiaison(l);
                    System.out.println(l.nom + " est ouverte");
                } else if (action == 2) {
                    admin.fermerLiaison(l);
                    System.out.println(l.nom + " est fermee");
                }
            }

            // choix 4 : affichage de l'etat du domaine
            if (choix == 4) {
                domaine.afficherEtat();
            }

            // choix 5 : on change de domaine
            if (choix == 5) {
                domaine = choisirDomaine(sc);
            }
        }
        sc.close();
        System.exit(0);
    }
}
