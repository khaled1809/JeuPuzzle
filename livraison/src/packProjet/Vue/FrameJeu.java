package packProjet;

import javax.swing.*;
import java.awt.*;

public class FrameJeu extends JFrame {
    private FenetreJeu fenetre ;
    private ModeleTaquin modele ;
    public FrameJeu(int size, ModeleTaquin modele) {
        this.setSize(size , size + 38);
        this.setTitle("Jeu de Puzzle à Glissières ");
        this.setLayout(new BorderLayout());
        this.fenetre = new FenetreJeu(modele, size );
        this.add(fenetre, BorderLayout.CENTER);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }
}