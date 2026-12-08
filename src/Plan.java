import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Plan {

    public static void afficher() {
        JFrame fenetre = new JFrame("Plan de la station");
        fenetre.add(new JLabel(new ImageIcon("plan.png")));
        fenetre.pack();
        fenetre.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        fenetre.setVisible(true);
    }
}
