public class RechercheItineraire {

    public static int trouverProchainSommet(double[] distances, boolean[] visites) {
        int sommet = -1;
        for (int i = 0; i < distances.length; i++) {
            if (visites[i] == false) {
                if (sommet == -1 || distances[i] < distances[sommet])
                    sommet = i;
            }
        }
        return sommet;
    }

    public static Itineraire dijkstra(DomaineSkiable domaine, Sommet depart, Sommet arrivee,
                                      int niveau, String critere) {

        double[] couts = new double[domaine.sommets.size()];
        boolean[] visites = new boolean[domaine.sommets.size()];
        Liaison[] precedent = new Liaison[domaine.sommets.size()];

        for (int i = 0; i < domaine.sommets.size(); i++) {
            if (domaine.sommets.get(i) == depart)
                couts[i] = 0;
            else
                couts[i] = Double.MAX_VALUE;
        }

        int u = trouverProchainSommet(couts, visites);
        while (u != -1) {
            visites[u] = true;
            Sommet s = domaine.sommets.get(u);
            if (s == arrivee)
                break;

            for (int i = 0; i < s.voisins.size(); i++) {
                Liaison l = s.voisins.get(i);
                if (l.estAccessible(niveau)) {
                    int v = domaine.sommets.indexOf(l.arrivee);
                    double poids;
                    if (critere.equals("distance"))
                        poids = l.longueur;
                    else
                        poids = l.duree;
                    double cout = couts[u] + poids;
                    if (cout < couts[v]) {
                        couts[v] = cout;
                        precedent[v] = l;
                    }
                }
            }
            u = trouverProchainSommet(couts, visites);
        }

        int fin = domaine.sommets.indexOf(arrivee);
        if (couts[fin] == Double.MAX_VALUE)
            return null;

        Itineraire chemin = new Itineraire();
        Sommet s = arrivee;
        while (s != depart) {
            Liaison l = precedent[domaine.sommets.indexOf(s)];
            chemin.liaisons.add(0, l);
            s = l.depart;
        }
        return chemin;
    }


}
