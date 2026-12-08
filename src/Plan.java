package vue;

import java.io.File;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

// ouvre une fenetre avec le plan du domaine
public class Plan {

    // la fenetre ouverte, on en garde qu'une
    private static JFrame fenetre;

    public static void afficher(String dossier) {

        // on ferme l'ancien plan si on change de domaine
        if (fenetre != null)
            fenetre.dispose();

        File image = new File(dossier + "/plan.png");
        if (!image.exists())
            return;   // pas d'image pour ce domaine

        fenetre = new JFrame("Plan - " + new File(dossier).getName());
        fenetre.add(new JLabel(new ImageIcon(image.getPath())));
        fenetre.pack();
        fenetre.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        fenetre.setVisible(true);
    }
}
