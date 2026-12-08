package modele;

import algo.RechercheItineraire;

// le skieur avec son niveau, 1 = debutant et 2 = confirme
public class Skieur {

    public int niveau;

    public Skieur(int niveau) {
        this.niveau = niveau;
    }

    // on lance dijkstra avec le niveau du skieur
    public Itineraire rechercherItineraire(DomaineSkiable domaine, Sommet depart,
                                           Sommet arrivee, String critere) {
        return RechercheItineraire.dijkstra(domaine, depart, arrivee, niveau, critere);
    }
}
