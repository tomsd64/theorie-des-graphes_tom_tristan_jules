package algo;

import modele.DomaineSkiable;
import modele.Itineraire;
import modele.Liaison;
import modele.Sommet;

// classe qui contient notre dijkstra pour trouver le meilleur chemin
public class RechercheItineraire {

    // on cherche le sommet pas encore visite avec le plus petit cout, -1 si y en a plus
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

        // nos 3 tableaux, meme indice que dans domaine.sommets
        double[] couts = new double[domaine.sommets.size()];        // cout le plus petit trouve pour l'instant
        boolean[] visites = new boolean[domaine.sommets.size()];    // true si on a deja traite le sommet
        Liaison[] precedent = new Liaison[domaine.sommets.size()];  // pour retrouver le chemin a la fin

        // au debut le depart vaut 0 et tout le reste l'infini
        for (int i = 0; i < domaine.sommets.size(); i++) {
            if (domaine.sommets.get(i) == depart)
                couts[i] = 0;
            else
                couts[i] = Double.MAX_VALUE;
        }

        // tant qu'il reste des sommets on prend le moins cher
        int u = trouverProchainSommet(couts, visites);
        while (u != -1) {
            visites[u] = true;
            Sommet s = domaine.sommets.get(u);
            if (s == arrivee)
                break;

            // on regarde les voisins, seulement si la liaison est accessible (niveau et ouverte)
            for (int i = 0; i < s.voisins.size(); i++) {
                Liaison l = s.voisins.get(i);
                if (l.estAccessible(niveau)) {
                    int v = domaine.sommets.indexOf(l.arrivee);

                    // le poids c'est la longueur ou la duree selon ce que l'utilisateur a choisi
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

        // si l'arrivee est toujours a l'infini c'est qu'on peut pas y aller
        int fin = domaine.sommets.indexOf(arrivee);
        if (couts[fin] == Double.MAX_VALUE)
            return null;

        // on part de l'arrivee et on remonte les precedents pour avoir le chemin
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
