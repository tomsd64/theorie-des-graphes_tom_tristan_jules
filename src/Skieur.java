public class Skieur {

    int niveau;

    public Skieur(int niveau) {
        this.niveau = niveau;
    }

    public Itineraire rechercherItineraire(DomaineSkiable domaine, Sommet depart,
                                           Sommet arrivee, String critere) {
        return RechercheItineraire.dijkstra(domaine, depart, arrivee, niveau, critere);
    }
}
