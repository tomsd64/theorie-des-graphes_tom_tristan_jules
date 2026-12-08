package test;

import java.io.FileNotFoundException;

import algo.RechercheItineraire;
import modele.Administrateur;
import modele.DomaineSkiable;
import modele.Itineraire;
import modele.Liaison;
import modele.Piste;
import modele.RemonteeMecanique;
import modele.Sommet;

// nos tests, on les fait sur Les_Cimes, le resultat attendu est entre parentheses
public class Test {

    // on verifie qu'on a bien tout charge
    public static void testChargement(DomaineSkiable domaine) {
        System.out.println("\nchargement");
        System.out.println("Nbsommets (8) : " + domaine.sommets.size());
        System.out.println("Nb liaisons (17) : " + domaine.liaisons.size());
    }

    // test de getSommet
    public static void testGetSommet(DomaineSkiable domaine) {
        System.out.println("\ngetSommet");
        System.out.println("Pic (Pic) : " + domaine.getSommet("Pic").nom);
        System.out.println("Altitude(2200) : " + domaine.getSommet("Pic").altitude);
        System.out.println("Paris (null) : " + domaine.getSommet("Paris"));
    }

    // on regarde les voisins du Plateau
    public static void testVoisins(DomaineSkiable domaine) {
        System.out.println("\nvoisins du Plateau");
        System.out.println("(La Station, Le Retour, Telecabine Pic)");
        Sommet plateau = domaine.getSommet("Plateau");
        for (int i = 0; i < plateau.voisins.size(); i++)
            System.out.println("  " + plateau.voisins.get(i).nom);
    }

    // test de estAccessible avec les niveaux
    public static void testAccessible() {
        System.out.println("\nestAccessible");
        Sommet a = new Sommet("A", 2000);
        Sommet b = new Sommet("B", 1000);
        Piste facile = new Piste("Facile", a, b, 5, 1, 100);
        Piste difficile = new Piste("Difficile", a, b, 3, 2, 100);
        RemonteeMecanique remontee = new RemonteeMecanique("Remontee", b, a, 6, "Telesiege", 100);
        System.out.println("Piste facile, debutant (true) : " + facile.estAccessible(1));
        System.out.println("Piste difficile, debutant (false) : " + difficile.estAccessible(1));
        System.out.println("Piste difficile, confirme (true) : " + difficile.estAccessible(2));
        System.out.println("Remontee, debutant (true) : " + remontee.estAccessible(1));
    }

    // test du calcul de la duree
    public static void testDuree(DomaineSkiable domaine) {
        System.out.println("\ncalculerDuree");
        Itineraire it = new Itineraire();
        System.out.println("Itineraire vide (0.0) : " + it.calculerDuree());
        it.liaisons.add(domaine.liaisons.get(0));
        it.liaisons.add(domaine.liaisons.get(1));
        System.out.println("Les Aigles + Le Col (12.0) : " + it.calculerDuree());
    }

    // test de trouverProchainSommet
    public static void testProchainSommet() {
        System.out.println("\ntrouverProchainSommet");
        double[] couts = {5, 2, 8};
        boolean[] visites = {false, false, false};
        System.out.println("Couts {5, 2, 8} (1) : " + RechercheItineraire.trouverProchainSommet(couts, visites));
        visites[1] = true;
        System.out.println("Le 1 est visite (0) : " + RechercheItineraire.trouverProchainSommet(couts, visites));
        visites[0] = true;
        visites[2] = true;
        System.out.println("Tout est visite (-1) : " + RechercheItineraire.trouverProchainSommet(couts, visites));
    }

    // tests de dijkstra sur des trajets qu'on a calcule a la main
    public static void testDijkstra(DomaineSkiable domaine) {
        System.out.println("\nTest de Dijkstra");
        Sommet village = domaine.getSommet("Village");
        Sommet pic = domaine.getSommet("Pic");
        Sommet sommet = domaine.getSommet("Sommet");
        Sommet station = domaine.getSommet("Station");

        Itineraire c1 = RechercheItineraire.dijkstra(domaine, village, pic, 1, "duree");
        System.out.println("Village -> Pic, debutant (19.0) : " + c1.calculerDuree());

        Itineraire c2 = RechercheItineraire.dijkstra(domaine, sommet, station, 1, "duree");
        System.out.println("Sommet -> Station, debutant (28.0) : " + c2.calculerDuree());

        Itineraire c3 = RechercheItineraire.dijkstra(domaine, sommet, station, 2, "duree");
        System.out.println("Sommet -> Station, confirme (26.0) : " + c3.calculerDuree());

        Itineraire c4 = RechercheItineraire.dijkstra(domaine, pic, pic, 1, "duree");
        System.out.println("Pic -> Pic (0 liaison) : " + c4.liaisons.size() + " liaison");
    }

    // on ferme la telecabine et on verifie que dijkstra la prend plus
    public static void testAdministrateur(DomaineSkiable domaine) {
        System.out.println("\nAdministrateur");
        Administrateur admin = new Administrateur();
        Sommet village = domaine.getSommet("Village");
        Sommet pic = domaine.getSommet("Pic");
        Liaison telecabine = domaine.getLiaison("Telecabine Pic");

        admin.fermerLiaison(telecabine);
        System.out.println("Telecabine fermee, debutant (false) : " + telecabine.estAccessible(1));
        Itineraire c = RechercheItineraire.dijkstra(domaine, village, pic, 1, "duree");
        if (c == null)
            System.out.println("Village -> Pic sans telecabine (aucun) : aucun itineraire");
        else
            System.out.println("Village -> Pic sans telecabine (aucun) : " + c.calculerDuree());

        admin.ouvrirLiaison(telecabine);
        System.out.println("Telecabine rouverte (true) : " + telecabine.estAccessible(1));
        Piste aigles = (Piste) domaine.getLiaison("Les Aigles");
        admin.fermerLiaison(aigles);
        System.out.println("Piste fermee, confirme (false) : " + aigles.estAccessible(2));
        admin.ouvrirLiaison(aigles);
    }

    // on charge Les_Cimes et on lance tous les tests
    public static void lancer() throws FileNotFoundException {
        DomaineSkiable domaine = new DomaineSkiable("Les_Cimes");
        domaine.chargerDonnees("domaines/Les_Cimes");

        System.out.println("\nTESTS (domaine Les_Cimes)");
        testChargement(domaine);
        testGetSommet(domaine);
        testVoisins(domaine);
        testAccessible();
        testDuree(domaine);
        testProchainSommet();
        testDijkstra(domaine);
        testAdministrateur(domaine);
    }
}
