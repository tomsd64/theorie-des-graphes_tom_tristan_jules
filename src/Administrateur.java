package modele;

// l'admin de la station, il peut ouvrir et fermer les pistes et les remontees
public class Administrateur {

    public void ouvrirLiaison(Liaison l) {
        l.ouverte = true;
    }

    public void fermerLiaison(Liaison l) {
        l.ouverte = false;
    }

    // affiche toutes les liaisons avec ouverte ou fermee
    public void afficherEtat(DomaineSkiable domaine) {
        for (int i = 0; i < domaine.liaisons.size(); i++) {
            Liaison l = domaine.liaisons.get(i);
            String etat;
            if (l.ouverte)
                etat = "ouverte";
            else
                etat = "FERMEE";
            System.out.println("  " + l.nom + " : " + etat);
        }
    }
}
