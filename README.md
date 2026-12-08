# SnowRide ⛷️

Projet de théorie des graphes – ECE Bordeaux.

SnowRide modélise un domaine skiable sous forme de graphe orienté et calcule le meilleur itinéraire entre deux points du domaine grâce à l'algorithme de **Dijkstra**, selon le niveau du skieur (débutant ou confirmé) et le critère choisi (durée ou distance).

**Équipe :** Tom, Tristan, Jules

## Arborescence

```
theorie-des-graphes_tom_tristan_jules/
├── README.md
├── docs/
│   ├── cahier-des-charges.pdf     # Sujet du projet
│   ├── rendu-2.pdf                # Rendu intermédiaire 2
│   ├── rendu-3.pdf                # Rendu intermédiaire 3
│   └── rendu-4.pdf                # Rendu intermédiaire 4
├── data/
│   ├── sommets.txt                # Sommets du domaine (nom;altitude)
│   ├── pistes.txt                 # Pistes (arcs du graphe)
│   └── remontees.txt              # Remontées mécaniques (arcs du graphe)
└── src/
    ├── Main.java                  # Point d'entrée et menu
    ├── DomaineSkiable.java        # Graphe du domaine, chargement des données
    ├── Sommet.java                # Sommet du graphe
    ├── Liaison.java               # Arc entre deux sommets
    ├── Piste.java                 # Liaison de type piste
    ├── RemonteeMecanique.java     # Liaison de type remontée
    ├── Itineraire.java            # Chemin calculé (durée, distance)
    ├── RechercheItineraire.java   # Algorithme de Dijkstra
    └── Test.java                  # Tests du programme
```

## Lancer le projet

1. Ouvrir le dossier dans IntelliJ IDEA.
2. Marquer `src/` comme *Sources Root* (clic droit → *Mark Directory as* → *Sources Root*).
3. Lancer `Main.java` depuis la racine du projet (les fichiers sont lus dans `data/`).

## Utilisation

Le menu propose :
- **1** – Rechercher un itinéraire : choisir un sommet de départ, un sommet d'arrivée, un niveau (1 débutant, 2 confirmé) et un critère (`duree` ou `distance`).
- **2** – Lancer les tests.
- **0** – Quitter.
